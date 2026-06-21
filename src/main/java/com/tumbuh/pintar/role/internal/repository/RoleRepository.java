package com.tumbuh.pintar.role.internal.repository;

import com.tumbuh.pintar.role.internal.data.Authorities;

import java.util.Optional;

public interface RoleRepository {

    Optional<Authorities> findRoleByRoleName(String roleName);
}
