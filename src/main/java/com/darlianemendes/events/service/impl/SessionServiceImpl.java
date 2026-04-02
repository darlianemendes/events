package com.darlianemendes.events.service.impl;

import com.darlianemendes.events.exceptions.NotFoundException;
import com.darlianemendes.events.model.Conference;
import com.darlianemendes.events.model.Session;
import com.darlianemendes.events.model.User;
import com.darlianemendes.events.repositories.SessionRepository;
import com.darlianemendes.events.service.ISessionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionServiceImpl implements ISessionService {

    private SessionRepository repository;

    public SessionServiceImpl(SessionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Session addSession(Session session) {
        return repository.save(session);
    }

    @Override
    public Session getSessionById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sessão: " + id + ", não encontrada."));
    }

    @Override
    public List<Session> getAllSessions() {
        return repository.findAll();
    }

    @Override
    public List<Session> getAllByUser(User user) {
        return repository.findByUser(user);
    }

    @Override
    public List<Session> getAllByConference(Conference conference) {
        return repository.findByConference(conference);
    }
}
