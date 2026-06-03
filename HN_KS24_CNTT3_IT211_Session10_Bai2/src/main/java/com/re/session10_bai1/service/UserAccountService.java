package com.re.session10_bai1.service;

import com.re.session10_bai1.model.entity.User;
import com.re.session10_bai1.model.entity.UserAccount;

public interface UserAccountService {
    UserAccount createUserAccount(User user, Double balance);
}
