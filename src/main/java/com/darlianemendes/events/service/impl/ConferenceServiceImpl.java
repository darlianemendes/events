package com.darlianemendes.events.service.impl;

import com.darlianemendes.events.exceptions.NotFoundException;
import com.darlianemendes.events.model.Conference;
import com.darlianemendes.events.repositories.ConferenceRepository;
import com.darlianemendes.events.service.IConferenceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements IConferenceService {

    private ConferenceRepository repository;

    public ConferenceServiceImpl(ConferenceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Conference addConference(Conference conference) {
        return repository.save(conference);
    }

    @Override
    public Conference getConferenceById(Integer id) {
        return repository.findById(id).orElseThrow( () -> new NotFoundException("Conference: " + id + ", not found"));
    }

    @Override
    public List<Conference> getAllConferences() {
        return repository.findAll();
    }
}
