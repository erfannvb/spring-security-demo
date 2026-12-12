package nvb.dev.springsecuritydemo.service.impl;

import lombok.RequiredArgsConstructor;
import nvb.dev.springsecuritydemo.model.AccountTransactionsEntity;
import nvb.dev.springsecuritydemo.model.UserEntity;
import nvb.dev.springsecuritydemo.repository.AccountTransactionsRepository;
import nvb.dev.springsecuritydemo.repository.UserRepository;
import nvb.dev.springsecuritydemo.service.BalanceService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BalanceServiceImpl implements BalanceService {

    private final UserRepository userRepository;
    private final AccountTransactionsRepository accountTransactionsRepository;

    @Override
    public List<AccountTransactionsEntity> getBalanceByUsername(String username) {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
        return optionalUser
                .map(user -> accountTransactionsRepository.findByCustomerIdOrderByTransactionDtDesc(user.getId()))
                .orElse(Collections.emptyList());
    }
}
