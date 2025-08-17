package com.Mars.Mars.Repositories;

import com.Mars.Mars.Models.Users;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

@Component
public interface UsersRepository extends CrudRepository<Users, Long> {
}
