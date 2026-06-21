package com.tumbuh.pintar.user.internal.mappers;

import com.tumbuh.pintar.user.internal.data.UserInfo;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserInfoMapper implements RowMapper<UserInfo> {

    @Override
    public UserInfo mapRow(ResultSet rs, int rowNum) throws SQLException {
        UserInfo userInfo = new UserInfo();

        userInfo.setId(rs.getLong("id"));
        userInfo.setEmail(rs.getString("email"));
        userInfo.setEnabled(rs.getBoolean("enabled"));
        return userInfo;
    }



}
