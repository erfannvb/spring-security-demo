package nvb.dev.springsecuritydemo.service.impl;

import lombok.RequiredArgsConstructor;
import nvb.dev.springsecuritydemo.model.CardsEntity;
import nvb.dev.springsecuritydemo.model.UserEntity;
import nvb.dev.springsecuritydemo.repository.CardsRepository;
import nvb.dev.springsecuritydemo.repository.UserRepository;
import nvb.dev.springsecuritydemo.service.CardService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final UserRepository userRepository;
    private final CardsRepository cardsRepository;

    @Override
    public List<CardsEntity> getCardsByUsername(String username) {
        Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
        return optionalUser
                .map(user -> cardsRepository.findByCustomerId(user.getId()))
                .orElse(Collections.emptyList());
    }
}
