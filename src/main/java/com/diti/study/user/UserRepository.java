package com.diti.study.user;
import com.example.todo.dto.SignupRequest;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {

	Optional<User> findByEmail(String email);

}

