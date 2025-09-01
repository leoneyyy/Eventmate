package de.hsos.eventmate.model;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "messages")
public class Message {


    @PrimaryKey(autoGenerate = true)
    int messageId;
    String eventId;
    String senderId;

    String content;

    Date timestamp;

    public Message(int messageId, String eventId, String senderId, String content, Date timestamp) {
        this.messageId = messageId;
        this.eventId = eventId;
        this.senderId = senderId;
        this.content = content;
        this.timestamp = timestamp;
    }

    public int getMessageId() {
        return messageId;
    }

    public String getEventId() {
        return eventId;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String getContent() {
        return content;
    }


}
