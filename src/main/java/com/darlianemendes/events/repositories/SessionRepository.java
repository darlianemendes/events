package com.darlianemendes.events.repositories;

import com.darlianemendes.events.model.Conference;
import com.darlianemendes.events.model.Session;
import com.darlianemendes.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface SessionRepository extends ListCrudRepository<Session, Integer> {

    List<Session> findByUser(User user);
    List<Session> findByConference(Conference conference);

}
