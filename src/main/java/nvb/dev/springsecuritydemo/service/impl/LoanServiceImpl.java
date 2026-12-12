package nvb.dev.springsecuritydemo.service.impl;

import lombok.RequiredArgsConstructor;
import nvb.dev.springsecuritydemo.model.LoansEntity;
import nvb.dev.springsecuritydemo.model.UserEntity;
import nvb.dev.springsecuritydemo.repository.LoansRepository;
import nvb.dev.springsecuritydemo.repository.UserRepository;
import nvb.dev.springsecuritydemo.service.LoanService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final UserRepository userRepository;
    private final LoansRepository loansRepository;

    @Override
    public List<LoansEntity> getLoansByUsername(String username) {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
        return optionalUser
                .map(user -> loansRepository.findByCustomerIdOrderByStartDtDesc(user.getId()))
                .orElse(Collections.emptyList());
    }
}
