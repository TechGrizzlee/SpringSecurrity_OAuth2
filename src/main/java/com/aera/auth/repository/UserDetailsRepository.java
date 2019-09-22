package com.aera.auth.repository;


import com.aera.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDetailsRepository extends JpaRepository<User, String> {
    User findByLoginIdAndProjectId(String loginId, String projectId);
}

