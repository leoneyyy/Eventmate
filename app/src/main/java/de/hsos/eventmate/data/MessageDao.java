package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Message;

public interface MessageDao {

    LiveData<Message> getMessageById(String messageId);

    LiveData<List<Message>> getMessagesForEvent(String eventId);
}
