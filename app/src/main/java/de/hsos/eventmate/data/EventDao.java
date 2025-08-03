package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Event;

public interface EventDao {

LiveData<Event> getEventById(String eventId);

LiveData<List<Event>> getEventsForUser(String userId);

void insertEvent(Event event);
void updateEvent(Event event);
void deleteEvent(Event event);
}
