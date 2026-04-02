package com.darlianemendes.events.service;

import com.darlianemendes.events.model.Conference;
import com.darlianemendes.events.model.Session;
import com.darlianemendes.events.model.User;

import java.util.List;

public interface ISessionService {

    Session addSession(Session session);
    Session getSessionById(Integer id);
    List<Session> getAllSessions();

    List<Session> getAllByUser(User user);
    List<Session> getAllByConference(Conference conference);
}
