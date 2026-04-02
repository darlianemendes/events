package com.darlianemendes.events.service;

import com.darlianemendes.events.model.Subscription;

import java.util.List;

public interface ISubscriptionService {

    Subscription addSubscription(Subscription subscription);
    List<Subscription> getAllSubscriptions();
}
