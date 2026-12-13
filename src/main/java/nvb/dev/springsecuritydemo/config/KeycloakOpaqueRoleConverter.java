package nvb.dev.springsecuritydemo.config;

import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenAuthenticationConverter;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class KeycloakOpaqueRoleConverter implements OpaqueTokenAuthenticationConverter {

    @SuppressWarnings(value = "unchecked")
    @Override
    public @NonNull Authentication convert(@NonNull String introspectedToken, OAuth2AuthenticatedPrincipal authenticatedPrincipal) {
        String username = Objects.requireNonNull(authenticatedPrincipal.getAttribute("preferred_username"));
        Map<String, Object> realmAccess = Objects.requireNonNull(authenticatedPrincipal.getAttribute("realm_access"));

        Collection<GrantedAuthority> roles = ((List<String>) realmAccess.get("roles"))
                .stream()
                .map(roleName -> "ROLE_" + roleName)
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());

        return new UsernamePasswordAuthenticationToken(username, null, roles);
    }
}
