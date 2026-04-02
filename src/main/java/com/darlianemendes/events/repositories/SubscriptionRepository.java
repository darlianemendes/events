package com.darlianemendes.events.repositories;

import com.darlianemendes.events.model.Subscription;
import com.darlianemendes.events.model.SubscriptionID;
import org.springframework.data.repository.ListCrudRepository;

public interface SubscriptionRepository extends ListCrudRepository<Subscription, SubscriptionID> {
}
