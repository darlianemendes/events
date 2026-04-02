package com.darlianemendes.events.repositories;

import com.darlianemendes.events.model.Session;
import com.darlianemendes.events.model.Subscription;
import com.darlianemendes.events.model.SubscriptionID;
import com.darlianemendes.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface SubscriptionRepository extends ListCrudRepository<Subscription, SubscriptionID> {

    List<Subscription> findByIdUser(User user);
    List<Subscription> findByIdSession(Session session);

}
