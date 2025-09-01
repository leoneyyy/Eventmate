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


    /**
     * LiveData ist reaktiv, es beobachtet die Datenbank, wenn etwas geändert wird bekommt, das Viewmodel UI sofort die neuen
     * Werte, also perfekt für Listen, Detailansichten Kalender usw.
     * kein eigener Threat nötig, asynchroner Zugriff, UI-Layer(Viewmodel,View)
     */
    @Query("SELECT * FROM tasks WHERE eventId = :eventId")
    LiveData<List<Task>> getTasksForEvent(Integer eventId);


    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    void insertTask(Task task); //einfügen oder updaten

    @Update
    void updateTask(Task task);

    @Delete
    void deleteTask(Task task);

    @Query("SELECT * FROM tasks WHERE assignedToUserId = :userId")
    LiveData<List<Task>> getTasksForUser(int userId);

    /**
     * Blockierende Version, innerhalb von Hintergrund Threats, wenn der Wert sofort benötigt wird, ohne auf LiveData updates zu warten
     * sondern sofort den akktuellen Wert zurückliefern
     * geeignet für Berechnungen und entscheidungen, Synchron, im Repository
     */

    @Query("SELECT * FROM tasks WHERE eventId = :eventId")
    List<Task> getTasksForEventBlocking(Integer eventId);
}
