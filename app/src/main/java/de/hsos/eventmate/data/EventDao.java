package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.Date;
import java.util.List;

import de.hsos.eventmate.model.Event;


import androidx.room.Dao;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.User;


@Dao
public interface EventDao {



@Query("Select * From events where eventId = :eventId Limit 1")
LiveData<Event> getEventById(Integer eventId);
@Query("SELECT * FROM events WHERE creatorId = :userId")
LiveData<List<Event>> getEventsForUser(Integer userId);


@Insert(onConflict = OnConflictStrategy.REPLACE)
void insertEvent(Event event);
@Update

void updateEvent(Event event);

@Delete
void deleteEvent(Event event);


@Query("DELETE FROM events WHERE eventId = :eventId")
void deleteEvent(Integer eventId);

    @Query("SELECT * FROM events WHERE dateTime LIKE :selectedDate || '%'")
    List<Event> getEventsForDate(String selectedDate);

@Query("Select * From events where eventId = :eventID Limit 1")
Event getEventByIdBlocking(Integer eventID);

    @Query("SELECT * FROM events WHERE eventId = :eventId LIMIT 1")
    Event getEventByIdSync(Integer eventId);


    @Transaction
    default void removeUserFromEvent(int eventId, int userId) {
        Event event = getEventByIdSync(eventId);
        if (event != null && event.getParticipantIds() != null) {
            List<Integer> participants = event.getParticipantIds();
            participants.remove(Integer.valueOf(userId));
            event.setParticipantIds(participants);
            updateEvent(event);
        }}



}
