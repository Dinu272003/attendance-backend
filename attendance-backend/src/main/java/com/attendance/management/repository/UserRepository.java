package com.attendance.management.repository;

import com.attendance.management.entity.User;
import com.attendance.management.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findByUserRole(UserRole userRole);
    List<User> findByManagerId(Long managerId);

    Optional<Object> findFirstByUserRole(UserRole userRole);
}
