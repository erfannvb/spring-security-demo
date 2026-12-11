package nvb.dev.springsecuritydemo.service.impl;

import lombok.RequiredArgsConstructor;
import nvb.dev.springsecuritydemo.dto.UserinfoDto;
import nvb.dev.springsecuritydemo.model.UserEntity;
import nvb.dev.springsecuritydemo.repository.UserRepository;
import nvb.dev.springsecuritydemo.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserinfoDto getUserInfo(Authentication authentication) {
        return userRepository.findByUsername(authentication.getName())
                .map(this::mapToUserInfo)
                .orElse(null);
    }

    private UserinfoDto mapToUserInfo(UserEntity user) {
        return new UserinfoDto(
                user.getId(),
                user.getUsername(),
                user.getRole()
        );
    }
}
