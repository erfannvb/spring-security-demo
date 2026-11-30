package nvb.dev.springsecuritydemo.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import nvb.dev.springsecuritydemo.constant.AppConstants;
import nvb.dev.springsecuritydemo.dto.*;
import nvb.dev.springsecuritydemo.service.UserService;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final Environment environment;

    @PostMapping(path = "/register")
    public ResponseEntity<CreateUserResponse> registerUser(@RequestBody CreateUserRequest createUserRequest) {
        CreateUserResponse userResponse = userService.registerUser(createUserRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userResponse);
    }

    @GetMapping(path = "/info")
    public ResponseEntity<UserinfoDto> getUserInfo(Authentication authentication) {
        return ResponseEntity
                .ok(userService.getUserInfo(authentication));
    }

    @PostMapping(path = "/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        String jwt = "";

        UsernamePasswordAuthenticationToken unauthenticated =
                UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.username(), loginRequest.password());

        Authentication authenticatedResponse = authenticationManager.authenticate(unauthenticated);
        if (authenticatedResponse.isAuthenticated()) {
            if (environment != null) {
                String key = environment.getProperty(AppConstants.JWT_SECRET_KEY, AppConstants.JWT_SECRET_DEFAULT_VALUE);
                SecretKey secretKey = Keys.hmacShaKeyFor(key.getBytes(StandardCharsets.UTF_8));

                jwt = Jwts.builder()
                        .issuer("SpringSecurityDemo")
                        .subject("JWT Token")
                        .claim("username", authenticatedResponse.getName())
                        .claim("authorities", authenticatedResponse.getAuthorities()
                                .stream()
                                .map(GrantedAuthority::getAuthority)
                                .collect(Collectors.joining(","))
                        ).issuedAt(new Date(System.currentTimeMillis()))
                        .expiration(new Date(System.currentTimeMillis() + 30000000))
                        .signWith(secretKey)
                        .compact();
            }
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.AUTHORIZATION, jwt)
                .body(new LoginResponse(HttpStatus.OK.getReasonPhrase(), jwt));
    }

}
