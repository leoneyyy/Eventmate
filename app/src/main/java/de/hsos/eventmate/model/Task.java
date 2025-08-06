package de.hsos.eventmate.model;


import androidx.room.Entity;

@Entity(tableName = "tasks")
public class Task {

    @androidx.room.PrimaryKey(autoGenerate = true)
    int taskId;
    String eventId;
    String description;

    String assignedToUserId;
    boolean isCompleted;

    public Task(int taskId, String eventId, String description) {
        this.taskId = taskId;
        this.eventId = eventId;
        this.description = description;
        this.assignedToUserId = null;
        this.isCompleted = false;
    }

    public int getTaskId() {
        return taskId;
    }
    public String getEventId() {
        return eventId;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getAssignedToUserId() {
        return assignedToUserId;
    }
    public void setAssignedToUserId(String assignedToUserId) {
        this.assignedToUserId = assignedToUserId;
    }
    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public String assignToUser(String userId) {
        this.assignedToUserId = userId;
        return this.assignedToUserId;
    }
    public boolean markAsCompleted() {
        this.isCompleted = true;
        return true;
    }
    public String updateDescription(String newDescription) {
        this.description = newDescription;
        return this.description;
    }

}
