package com.tumbuh.pintar.user.internal.repository;

import com.tumbuh.pintar.user.internal.data.UserEmailInfo;
import com.tumbuh.pintar.user.internal.data.UserInfo;


import java.util.List;
import java.util.Optional;

public interface UserRepository {

    void saveUser(String email, String password);

    List<UserInfo> getAllUser();

    UserInfo getUsersById(Long id);

    Optional<UserEmailInfo> getUserByEmail(String email);

    Optional<UserInfo> getUserByEmailAndIsEnabled(String email);
}
