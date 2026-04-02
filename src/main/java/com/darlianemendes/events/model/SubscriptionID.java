package com.darlianemendes.events.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class SubscriptionID {

    @ManyToOne
    @JoinColumn(name = "subscrible_user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Session session;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }
}
