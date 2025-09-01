package de.hsos.eventmate.model;


import androidx.room.Entity;
import androidx.room.TypeConverters;

import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "events")
// Speicherung von Listen ermöglichen
@TypeConverters({TaskConverter.class, UserConverter.class})

public class Event {

    @androidx.room.PrimaryKey(autoGenerate = true)
    public Integer eventId;

    String title;

    public String dateTime;

    String location;

    String assignmentType;

    int creatorId;

    List<User> participants;
    List<Integer> participantIds;

    List<Task> tasks;

    String description;

    int progress;

    List<String> tags;

    String colorCode;


    public Event() {

    }


    public static class Builder {
        private String title;
        private String dateTime;
        private String location;
        private String assignmentType;
        private int creatorId;


        private List<Integer> participantIds;
        private List<User> participants;
        private String description;
        private List<String> tags;
        private String colorCode;
        private List<Task> tasks;

        public Builder(String title, String dateTime, String location, String assignmentType, int creatorId) {
            this.title = title;
            this.dateTime = dateTime;
            this.location = location;
            this.assignmentType = assignmentType;
            this.creatorId = creatorId;
        }

        public Builder participantIds(List<User> participants) {
            this.participants = participants;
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

        public Builder participants(List<User> participants) {
            this.participants = participants;
            return this;
        }

        public Builder colorCode(String colorCode) {
            this.colorCode = colorCode;
            return this;
        }

        public Builder tasks(List<Task> tasks) {
            this.tasks = tasks;
            return this;
        }

        public Event build() {
            return new Event(this);
        }


    }

    private Event(Builder builder) {
        this.title = builder.title;
        this.dateTime = builder.dateTime;
        this.location = builder.location;
        this.assignmentType = builder.assignmentType;
        this.creatorId = builder.creatorId;
        this.participants = builder.participants;
        this.description = builder.description;
        this.tags = builder.tags;
        this.colorCode = builder.colorCode;
        this.tasks = builder.tasks;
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

    public List<User> getParticipants() {
        return participants;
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

    public void setParticipants(List<User> participants) {
        this.participants = participants;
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

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }


    public List<String> getMemberAvatarUrls() {
        return new ArrayList<>();
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int aLong) {
        this.progress = aLong;
    }
}
