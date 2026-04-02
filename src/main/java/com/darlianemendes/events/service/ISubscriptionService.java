package com.darlianemendes.events.service;

import com.darlianemendes.events.model.Session;
import com.darlianemendes.events.model.Subscription;
import com.darlianemendes.events.model.SubscriptionID;
import com.darlianemendes.events.model.User;

import java.util.List;

public interface ISubscriptionService {

    Subscription addSubscription(Subscription subscription);
    List<Subscription> getAllSubscriptions();
    List<Subscription> getAllByUser(User user);
    List<Subscription> getAllBySession(Session session);

}
