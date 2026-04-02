package com.darlianemendes.events.repositories;

import com.darlianemendes.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

public interface UserRepository extends ListCrudRepository<User, Integer> {
}
