package com.darlianemendes.events.controller;

import com.darlianemendes.events.model.Conference;
import com.darlianemendes.events.service.IConferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ConferenceController {

    private IConferenceService service;

    public ConferenceController(IConferenceService service) {
        this.service = service;
    }

    @PostMapping("/conference")
    public ResponseEntity<Conference> addConferece(@RequestBody Conference conference) {
        return ResponseEntity.status(201)
                .body(service.addConference(conference));
    }

    @GetMapping("/conferences")
    public ResponseEntity<List<Conference>> getAllConferences() {
        return ResponseEntity.ok(service.getAllConferences());
    }

    @GetMapping("/conference/{id}")
    public ResponseEntity<Conference> getConferenceById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getConferenceById(id));
    }
}
