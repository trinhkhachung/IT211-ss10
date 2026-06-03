package com.re.session10_bai1.service.impl;

import com.re.session10_bai1.model.entity.User;
import com.re.session10_bai1.model.entity.UserAccount;
import com.re.session10_bai1.repository.UserAccountRepository;
import com.re.session10_bai1.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService {
    private final UserAccountRepository userAccountRepository;

    @Override
    public UserAccount createUserAccount(User user, Double balance) {

        UserAccount userAccount = new UserAccount();
        userAccount.setBalance(balance);
        userAccount.setUser(user);
        return userAccountRepository.save(userAccount);
    }
}
