package com.Mars.Mars.Repositories;

import com.Mars.Mars.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface UsersRepository extends JpaRepository<Users, Long> {
}
