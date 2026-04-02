package com.darlianemendes.events.service;

import com.darlianemendes.events.model.Conference;
import java.util.List;

public interface IConferenceService {

    Conference addConference(Conference session);
    Conference getConferenceById(Integer id);
    List<Conference> getAllConferences();
}
