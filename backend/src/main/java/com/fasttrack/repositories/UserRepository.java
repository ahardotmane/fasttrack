package com.fasttrack.repositories;

import com.fasttrack.entities.auth.User;
import com.fasttrack.models.jpadto.MapWrapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    @Query(" SELECT u FROM User u WHERE u.email=:email ")
    User findByEmail(@Param("email") String email);

    @Query(" SELECT u.id FROM User u WHERE u.email=:email ")
    Integer findIdByEmail(@Param("email") String email);

    Long countByEmail(String email);

    @Query("SELECT new com.fasttrack.models.jpadto.MapWrapper(u.active, COUNT(u.id)) " +
            "FROM User u " +
            "GROUP BY u.active")
    List<MapWrapper<Boolean, Long>> countByStatus();
}
