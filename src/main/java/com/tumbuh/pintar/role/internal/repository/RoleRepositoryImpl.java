package com.tumbuh.pintar.role.internal.repository;

import com.tumbuh.pintar.role.internal.data.Authorities;
import com.tumbuh.pintar.role.internal.mapper.AuthoritiesMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public class RoleRepositoryImpl implements RoleRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(RoleRepositoryImpl.class);


    private final JdbcTemplate jdbcTemplate;

    public RoleRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<Authorities> findRoleByRoleName(String authoritiesName) {
        LOGGER.info("Find role by role name is hit");
        try {
            String sql = "SELECT a.id, a.authorities_name FROM authorities a WHERE a.authorities_name = ?";
            Authorities authorities = jdbcTemplate.queryForObject(sql, new AuthoritiesMapper(), authoritiesName);
            assert authorities != null;
            return Optional.of(authorities);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }


}
