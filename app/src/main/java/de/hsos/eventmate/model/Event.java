package de.hsos.eventmate.model;


import androidx.room.Entity;

import java.util.ArrayList;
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


    public Event() {
        // Default constructor required for Room
    }

    //static damnit sie ohne Objekt der Umgebenden class aufgerufen werden kann
    public static class Builder{
        private String title;
        private String dateTime;
        private String location;
        private String assignmentType;
        private int creatorId;

        //Optional

        private List<Integer> participantIds;
        private String description;
        private List<String> tags;
        private String colorCode;

        public Builder(String title, String dateTime, String location, String assignmentType, int creatorId) {
            this.title = title;
            this.dateTime = dateTime;
            this.location = location;
            this.assignmentType = assignmentType;
            this.creatorId = creatorId;
        }
        public Builder participantIds(List<Integer> participantIds) {
            this.participantIds = participantIds;
            return this;
        }
        public Builder description(String description) {
            this.description = description;
            return this;
        }
        public Builder tags(List<String> tags) {
            this.tags = tags;
            return this;
        }
        public Builder colorCode(String colorCode) {
            this.colorCode = colorCode;
            return this;
        }
        public Event build() {
            return new Event(this);
        }

    }

    private Event(Builder builder){
        this.title = builder.title;
        this.dateTime = builder.dateTime;
        this.location = builder.location;
        this.assignmentType = builder.assignmentType;
        this.creatorId = builder.creatorId;
        this.participantIds = builder.participantIds;
        this.description = builder.description;
        this.tags = builder.tags;
        this.colorCode = builder.colorCode;
    }
        /*
    public Event( String title, String dateTime, String location, String assignmentType, int creatorId) {
        this.title = title;
        this.dateTime = dateTime;
        this.location = location;
        this.assignmentType = assignmentType;
        this.creatorId = creatorId; // Default value, should be set later
        this.participantIds =new ArrayList<>(); // Initialize with null or an empty list if preferred
        this.description = ""; // Default empty description
        this.tags = new ArrayList<>(); // Initialize with null or an empty list if preferred
        this.colorCode = "#FFFFFF"; // Default color code, can be changed later
    }*/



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

    public void setTitle(String title) {
        this.title = title;
    }

   public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

   public void setLocation(String location) {
        this.location = location;
    }

   public void setAssignmentType(String assignmentType) {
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
