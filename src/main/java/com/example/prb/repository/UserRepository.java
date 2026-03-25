package com.example.prb.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.prb.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByEmail(String email);
}