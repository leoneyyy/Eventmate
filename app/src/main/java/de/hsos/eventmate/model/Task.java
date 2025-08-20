package de.hsos.eventmate.model;


import androidx.room.Entity;
import androidx.room.Ignore;

@Entity(tableName = "tasks")
public class Task {

    @androidx.room.PrimaryKey(autoGenerate = true)
   public int taskId;
    public Integer eventId;
    String description;

    Integer assignedToUserId;
    boolean isCompleted;


 @Ignore
public Task(){}

/* Die taskId wird von Room automatisch generiert.*/

   public Task(Integer eventId, String description) {
        this.eventId = eventId;
        this.description = description;
        this.assignedToUserId = null;
        this.isCompleted = false;
    }
@Ignore
    public Task(String description) {
        this.description = description;
        this.assignedToUserId = null;
        this.isCompleted = false;
    }

    public int getTaskId() {
        return taskId;
    }
    public Integer getEventId() {
        return eventId;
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

    public Integer assignToUser(Integer userId) {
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
