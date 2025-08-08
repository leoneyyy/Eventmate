package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Event;


import androidx.room.Dao;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import de.hsos.eventmate.model.Event;


@Dao
public interface EventDao {



@Query("Select * From events where eventId = :eventId Limit 1")
LiveData<Event> getEventById(Integer eventId);


LiveData<List<Event>> getEventsForUser(Integer userId);


@Insert(onConflict = OnConflictStrategy.REPLACE)
void insertEvent(Event event);
@Update

void updateEvent(Event event);

@Delete
void deleteEvent(Event event);




@Query("Select * From events where eventId = :eventID Limit 1")
Event getEventByIdBlocking(Integer eventID);
}
