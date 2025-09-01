package de.hsos.eventmate.view;

import de.hsos.eventmate.model.User;

public interface UserClickListener {
    void onAssignTaskToUser(User user);
    void onRemoveUserFromEvent(User user);
}
