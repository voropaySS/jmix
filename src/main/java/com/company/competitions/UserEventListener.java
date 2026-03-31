package com.company.competitions;

import com.company.competitions.entity.User;
import io.jmix.core.DataManager;
import io.jmix.core.event.EntityChangedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component("comp_UserEventListener")
public class UserEventListener {
    private final DataManager dataManager;

    public UserEventListener(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    @EventListener
    public void onUserChangedBeforeCommit(final EntityChangedEvent<User> event) {
        if (event.getType().equals(EntityChangedEvent.Type.CREATED)) {
            User newUser = dataManager.load(event.getEntityId()).one();
            newUser.setPassword(null);
            System.out.println("123");
        }
    }




}