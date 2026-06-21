package com.tumbuh.pintar.user;

import com.tumbuh.pintar.user.internal.data.UserEmailInfo;
import com.tumbuh.pintar.user.internal.data.UserInfo;
import com.tumbuh.pintar.user.internal.mappers.UserEmailMapper;
import com.tumbuh.pintar.user.internal.mappers.UserInfoMapper;
import com.tumbuh.pintar.user.internal.repository.UserRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserRepositoryImplTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private UserRepositoryImpl userRepositoryImpl;

    @Test
    void saveUser() {
        String email = "email@example.com";
        String password = "password";

        String sql = "INSERT INTO users (email, password) VALUES (?, ?)";
        userRepositoryImpl.saveUser(email, password);

        Mockito.verify(jdbcTemplate).update(sql, email, password);
    }

    @Test
    void getAllUser() {
    }

    @Test
    void getUsersById() {

        Long id = 1L;

        String sql = "SELECT u.id, u.email FROM users u WHERE u.id = ?";
        Mockito.when(jdbcTemplate.queryForObject(Mockito.eq(sql), Mockito.any(UserInfoMapper.class), Mockito.eq(id)))
                .thenReturn(new UserInfo());

        var userInfo = userRepositoryImpl.getUsersById(id);

        Assertions.assertNotNull(userInfo);

        Mockito.verify(jdbcTemplate, Mockito.times(1))
                .queryForObject(Mockito.eq(sql), Mockito.any(UserInfoMapper.class), Mockito.eq(id));

    }

    @Test
    void getUserByEmail() {
        String email = "cat@email.com";

        String sql = "SELECT u.email FROM users u WHERE u.email = ?";
        Mockito.when(jdbcTemplate.queryForObject(Mockito.eq(sql), Mockito.any(UserEmailMapper.class), Mockito.eq(email)))
                .thenReturn(new UserEmailInfo());

        var userEmail = userRepositoryImpl.getUserByEmail(email);

        Assertions.assertNotNull(userEmail);
        Assertions.assertTrue(userEmail.isPresent());

        Mockito.verify(jdbcTemplate, Mockito.times(1))
                .queryForObject(Mockito.eq(sql), Mockito.any(UserEmailMapper.class), Mockito.eq(email));
    }


    //TODO: TEST THE EXCEPTION OR CATCH
}