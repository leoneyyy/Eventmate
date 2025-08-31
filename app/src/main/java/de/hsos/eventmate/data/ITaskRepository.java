package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;

public interface ITaskRepository {

    LiveData<List<Task>> getAllTasks(Integer eventId);

    void saveTask(Task task);

    void deleteTask(Task task);
     LiveData<List<Task>> getTasksForUser(int userId);




}