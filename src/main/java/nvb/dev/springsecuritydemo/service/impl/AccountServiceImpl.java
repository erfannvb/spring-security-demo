package nvb.dev.springsecuritydemo.service.impl;

import lombok.RequiredArgsConstructor;
import nvb.dev.springsecuritydemo.model.AccountsEntity;
import nvb.dev.springsecuritydemo.model.UserEntity;
import nvb.dev.springsecuritydemo.repository.AccountsRepository;
import nvb.dev.springsecuritydemo.repository.UserRepository;
import nvb.dev.springsecuritydemo.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;
    private final AccountsRepository accountsRepository;

    @Override
    public AccountsEntity getAccountsByUsername(String username) {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
        return optionalUser
                .map(user -> accountsRepository.findByCustomerId(user.getId()))
                .orElse(null);
    }
}
