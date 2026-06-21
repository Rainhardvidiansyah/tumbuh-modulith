package com.tumbuh.pintar.role.internal.mapper;

import com.tumbuh.pintar.role.internal.data.Authorities;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthoritiesMapper implements RowMapper<Authorities> {
    @Override
    public Authorities mapRow(ResultSet rs, int rowNum) throws SQLException {
        Authorities authorities = new Authorities();
        authorities.setId(rs.getLong("id"));
        authorities.setAuthoritiesName(rs.getString("authorities_name"));
        return authorities;
    }
}
