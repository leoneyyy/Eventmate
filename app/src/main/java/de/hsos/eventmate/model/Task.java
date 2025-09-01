package de.hsos.eventmate.model;

import androidx.room.Entity;
import androidx.room.Ignore;

@Entity(tableName = "tasks")
public class Task {

    @androidx.room.PrimaryKey(autoGenerate = true)
    public Integer taskId;

    public Integer eventId;
    String description;

    Integer assignedToUserId;
    boolean isCompleted;
    String dateTime;

    @Ignore
    public Task() {
    }

    public Task(Integer eventId, String description) {
        this.eventId = eventId;
        this.description = description;
        this.assignedToUserId = null;
        this.isCompleted = false;
        this.dateTime = "kein Datum ausgewählt";

    }

    @Ignore
    public Task(String description) {
        this.description = description;
        this.assignedToUserId = null;
        this.isCompleted = false;

    }


    public static class Builder {
        private Integer eventId;
        private String description;
        private Integer assignedToUserId;
        private boolean isCompleted;
        private String dateTime;

        public Builder(String description) {
            this.description = description;
        }

        public Builder eventId(Integer eventId) {
            this.eventId = eventId;
            return this;
        }

        public Builder assignedToUserId(Integer assignedToUserId) {
            this.assignedToUserId = assignedToUserId;
            return this;
        }

        public Builder completed(boolean isCompleted) {
            this.isCompleted = isCompleted;
            return this;
        }

        public Builder dateTime(String dateTimeString) {
            this.dateTime = dateTimeString;
            return this;
        }

        public Task build() {
            Task task = new Task();
            task.eventId = this.eventId;
            task.description = this.description;
            task.assignedToUserId = this.assignedToUserId;
            task.isCompleted = this.isCompleted;
            return task;
        }

    }


    public Integer getTaskId() {
        return taskId;
    }

    public Integer getEventId() {
        return eventId;
    }

    public void setEventId(Integer eventId) {
        this.eventId = eventId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getAssignedToUserId() {
        return assignedToUserId;
    }

    public void setAssignedToUserId(Integer assignedToUserId) {
        this.assignedToUserId = assignedToUserId;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}
