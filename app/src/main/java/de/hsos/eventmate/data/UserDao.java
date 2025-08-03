package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.User;

public interface UserDao {

    LiveData<User> getUserById(String userId);
    void insertUser(User user);
    void updateUser(User user);
    void deleteUser(User user);
}
