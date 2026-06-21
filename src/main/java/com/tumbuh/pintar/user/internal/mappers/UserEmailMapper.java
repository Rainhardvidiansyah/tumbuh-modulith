package com.tumbuh.pintar.user.internal.mappers;

import com.tumbuh.pintar.user.internal.data.UserEmailInfo;
import org.springframework.jdbc.core.RowMapper;


import java.sql.ResultSet;
import java.sql.SQLException;


public class UserEmailMapper implements RowMapper<UserEmailInfo> {

    @Override
    public UserEmailInfo mapRow(ResultSet rs, int rowNum) throws SQLException {
        UserEmailInfo emailMapper = new UserEmailInfo();
        emailMapper.setEmail(rs.getString("email"));
        return emailMapper;
    }
}
