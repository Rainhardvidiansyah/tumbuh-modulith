package com.tumbuh.pintar.user.internal.repository;


import com.tumbuh.pintar.user.internal.data.UserEmailInfo;
import com.tumbuh.pintar.user.internal.data.UserInfo;
import com.tumbuh.pintar.user.internal.mappers.UserEmailMapper;
import com.tumbuh.pintar.user.internal.mappers.UserInfoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserRepositoryImpl.class);

    private final JdbcTemplate jdbcTemplate;


    public UserRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void saveUser(String email, String password) {
        try{
            String sql = "INSERT INTO users (email, password) VALUES (?, ?)";

            jdbcTemplate.update(sql, email, password);
        }catch (DataAccessException e){
            throw new RuntimeException(e);
        }
    }


    @Override
    public List<UserInfo> getAllUser() {
        String sql = "SELECT * FROM users";
        //return this.jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(UserInfo.class));
        return List.of();
    }


    @Override
    public UserInfo getUsersById(Long id) {
        try {
            String sql = "SELECT u.id, u.email FROM users u WHERE u.id = ?";
            return jdbcTemplate.queryForObject(sql, new UserInfoMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<UserEmailInfo> getUserByEmail(String email) {
        try{
            String sql = "SELECT u.email FROM users u WHERE u.email = ?";
            UserEmailInfo emailData = this.jdbcTemplate.queryForObject(sql, new UserEmailMapper(), email);
            return Optional.of(emailData);
        } catch (EmptyResultDataAccessException e) {
            LOGGER.info("No user found with email: {}", email);
            return Optional.empty();
        }
    }

    @Override
    public Optional<UserInfo> getUserByEmailAndIsEnabled(String email) {
        String sql = """
        SELECT id, email, password, enabled FROM users WHERE users.enabled = TRUE and users.email = ?
        """;
        try{
            UserInfo userInfo =
                    jdbcTemplate.queryForObject(sql, new UserInfoMapper(), email);
            return Optional.of(userInfo);
        } catch (EmptyResultDataAccessException e){
            return Optional.empty();
        }
    }


}
