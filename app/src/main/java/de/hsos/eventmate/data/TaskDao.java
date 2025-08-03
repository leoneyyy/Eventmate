package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Task;

public interface TaskDao {

    LiveData<Task> getTaskById(String taskId);

    LiveData<List<Task>> getTasksForEvent(String eventId);

    void insertTask(Task task);
    void updateTask(Task task);
    void deleteTask(Task task);
}
