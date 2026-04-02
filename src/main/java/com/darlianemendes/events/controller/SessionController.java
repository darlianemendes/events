package com.darlianemendes.events.controller;

import com.darlianemendes.events.model.Conference;
import com.darlianemendes.events.model.Session;
import com.darlianemendes.events.model.User;
import com.darlianemendes.events.service.ISessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SessionController {

    private ISessionService service;

    public SessionController(ISessionService service) {
        this.service = service;
    }

    @PostMapping("/session")
    public ResponseEntity<Session> addSession(@RequestBody Session session) {
        return ResponseEntity.status(201)
                .body(service.addSession(session));
    }

    @GetMapping("/session/{id}")
    public ResponseEntity<Session> getSessionById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getSessionById(id));
    }

    @GetMapping("/sessions")
    public ResponseEntity<List<Session>> getAllSessions() {
        return ResponseEntity.ok(service.getAllSessions());
    }

    @GetMapping("/sessions/user/{id}")
    public ResponseEntity<List<Session>> getAllSessionsByUser(@PathVariable Integer id) {
        User user = new User();
        user.setUserId(id);

        return ResponseEntity.ok(service.getAllByUser(user));
    }

    @GetMapping("/sessions/conference/{id}")
    public ResponseEntity<List<Session>> getAllSessionByConference(@PathVariable Integer id) {
        Conference conference = new Conference();
        conference.setIdConference(id);

        return ResponseEntity.ok(service.getAllByConference(conference));
    }

}
