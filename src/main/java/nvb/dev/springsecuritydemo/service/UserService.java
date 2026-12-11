package nvb.dev.springsecuritydemo.service;

import nvb.dev.springsecuritydemo.dto.UserinfoDto;
import org.springframework.security.core.Authentication;

public interface UserService {

    UserinfoDto getUserInfo(Authentication authentication);

}
