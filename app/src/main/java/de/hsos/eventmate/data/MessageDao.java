package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;

import java.util.List;

import de.hsos.eventmate.model.Message;

@Dao

public interface MessageDao {


    @androidx.room.Query("SELECT * FROM messages WHERE eventId = :eventId")
    LiveData<List<Message>> getMessagesForEvent(String eventId);

    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    void insertMessage(Message message);

}
