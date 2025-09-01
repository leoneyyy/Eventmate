package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;

public interface IUserRepository {
    LiveData<List<User>> getAllUsers();

    void insertUser(User user);

    public void updateUser(User user);

    void deleteUser(User user);

    public LiveData<User> getUserById(Integer userId);

    public LiveData<List<Task>> getTasksForUser(int userId);


}
