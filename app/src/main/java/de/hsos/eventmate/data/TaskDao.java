package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import de.hsos.eventmate.model.Task;


@Dao
public interface TaskDao {
    @Query("SELECT * FROM tasks WHERE taskId = :taskId")
    LiveData<Task> getTaskById(Integer taskId);

    LiveData<List<Task>> getTasksForEvent(Integer eventId);


    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    void insertTask(Task task); //einfügen oder updaten

    @Update
    void updateTask(Task task);

    @Delete
    void deleteTask(Task task);

    LiveData<List<Task>> getTasksForUser(int userId);
}
