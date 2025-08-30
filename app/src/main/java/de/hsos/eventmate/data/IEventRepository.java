package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.Date;
import java.util.List;

import de.hsos.eventmate.model.Event;

public interface IEventRepository {

        LiveData<Event> getEventById(Integer eventId);
        void saveEvent(Event event);
        void deleteEvent(Integer eventId);
        LiveData<List<Event>> getAllEvents(Integer userId);
        List<Event> getEventsForDate(Date date);

}
