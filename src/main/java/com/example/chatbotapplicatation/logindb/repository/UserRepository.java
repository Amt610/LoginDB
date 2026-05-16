package com.example.chatbotapplicatation.logindb.repository;

import com.example.chatbotapplicatation.logindb.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
