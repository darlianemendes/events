package com.darlianemendes.events.repositories;

import com.darlianemendes.events.model.Conference;
import org.springframework.data.repository.ListCrudRepository;

public interface ConferenceRepository extends ListCrudRepository<Conference, Integer> {
}
