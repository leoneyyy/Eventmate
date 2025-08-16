package de.hsos.eventmate.model;


import androidx.room.Entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity(tableName = "events")
public class Event {

    @androidx.room.PrimaryKey(autoGenerate = true)
    public Integer eventId;

    String title;

    public String dateTime;

    String location;

    String assignmentType;

    int creatorId;

    List<Integer> participantIds;

    String description;

    int progress;

    List<String> tags;

    String colorCode;

    public Event(int eventId, String title, String dateTime, String location, String assignmentType) {
        this.eventId = eventId;
        this.title = title;
        this.dateTime = dateTime;
        this.location = location;
        this.assignmentType = assignmentType;
        this.creatorId = -1; // Default value, should be set later
        this.participantIds =new ArrayList<>(); // Initialize with null or an empty list if preferred
        this.description = ""; // Default empty description
        this.tags = new ArrayList<>(); // Initialize with null or an empty list if preferred
        this.colorCode = "#FFFFFF"; // Default color code, can be changed later
    }

   public Integer getEventId() {
        return eventId;
    }

    public String getTitle() {
        return title;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getLocation() {
        return location;
    }

    public String getAssignmentType() {
        return assignmentType;
    }

    public int getCreatorId() {
        return creatorId;
    }

    public List<Integer> getParticipantIds() {
        return participantIds;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTags() {
        return tags;
    }


    public String getColorCode() {
        return colorCode;
    }

    void setTitle(String title) {
        this.title = title;
    }

    void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    void setLocation(String location) {
        this.location = location;
    }

    void setAssignmentType(String assignmentType) {
        this.assignmentType = assignmentType;
    }

    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }


    public void setParticipantIds(List<Integer> participantIds) {
        this.participantIds = participantIds;
    }


    public void setDescription(String description) {
        this.description = description;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    void addParticipantId(Integer participantId) {
        if (this.participantIds == null) {
            this.participantIds = new ArrayList<>();
        }
        this.participantIds.add(participantId);
    }

     Event updateEvent(String newTitle, String newDateTime, String newLocation, String newAssignmentType) {
         this.title = newTitle;
         this.dateTime = newDateTime;
         this.location = newLocation;
         this.assignmentType = newAssignmentType;
         return this;

     }

     void addParticipant(Integer participantId) {
         if (this.participantIds == null) {
             this.participantIds = new ArrayList<>();
         }
         this.participantIds.add(participantId);
     }

     void removeParticipant(Integer participantId) {
         if (this.participantIds != null) {
             this.participantIds.remove(participantId);
         }
     }

     void deleteEvent() {
         // Logic to delete the event, e.g., remove from database or notify observers
         // This method can be implemented in the DAO or repository layer
     }

    public List<String> getMemberAvatarUrls() {
        return new ArrayList<>();
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int aLong) {
    }
}
