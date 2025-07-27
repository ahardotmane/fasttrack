package com.fasttrack.repositories;

import com.fasttrack.entities.auth.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface RoleRepository extends JpaRepository<Role,Integer> {
    @Query(" SELECT r FROM Role r WHERE r.code IN (:codes) ")
    Set<Role> findRolesByCodes(@Param("codes") List<String> codes);

    @Query(" SELECT r FROM Role r WHERE r.active=true ")
    List<Role> findAllActive();
}
