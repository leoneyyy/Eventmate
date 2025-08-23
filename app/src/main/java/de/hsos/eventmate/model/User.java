package de.hsos.eventmate.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.ArrayList;
import java.util.List;


@Entity(tableName = "users")
// The @Entity annotation is used to define a table in the database.
// The table name is specified as "users".
// This class represents a user in the EventMate application.
public class User {
// The @PrimaryKey annotation is used to define the primary key of the table.
    @PrimaryKey(autoGenerate = true)
    // The userId field is the primary key of the User table.

    int userId;
    String username;
    String email;
    String profilePictureUrl;



    List<Integer> friendIds;
    List<Integer> groupIds;

    boolean darkModeEnabled;
    boolean notificationsEnabled;
    boolean calendarSyncEnabled;

    public User() {

    }



/*
    public User(int userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.profilePictureUrl = "";
        this.friendIds = new ArrayList<>(); // Initialize as empty list if needed
        this.groupIds = new ArrayList<>(); // Initialize as empty list if needed
        this.darkModeEnabled = false; // Default value
        this.notificationsEnabled = true; // Default value
        this.calendarSyncEnabled = false; // Default value
    }*/

    public User(String trim) {
    }
    private User(Builder builder){
        this.username = builder.username;
        this.email = builder.email;
        this.profilePictureUrl = builder.profilePictureUrl;
        this.friendIds = builder.friendIds;
        this.groupIds = builder.groupIds;
        this.darkModeEnabled = builder.darkModeEnabled;
        this.notificationsEnabled = builder.notificationsEnabled;
        this.calendarSyncEnabled = builder.calendarSyncEnabled;

    }

    public static class Builder{

        private String username;
        private String email;

        //Optional
        private String profilePictureUrl;
        private List<Integer> friendIds;
        private List<Integer> groupIds;
        private boolean darkModeEnabled;
        private boolean notificationsEnabled;
        private boolean calendarSyncEnabled;
        private int userId;

        public Builder(String username, String email) {
            this.username = username;
            this.email = email;
        }
        public Builder userId(int id) {
            this.userId = id;
            return this;
        }
        public Builder profilePictureUrl(String profilePictureUrl) {
            this.profilePictureUrl = profilePictureUrl;
            return this;
        }
        public Builder friendIds(List<Integer> friendIds) {
            this.friendIds = friendIds;
            return this;
        }
        public Builder groupIds(List<Integer> groupIds) {
            this.groupIds = groupIds;
            return this;
        }
        public Builder darkModeEnabled(boolean darkModeEnabled) {
            this.darkModeEnabled = darkModeEnabled;
            return this;
        }
        public Builder notificationsEnabled(boolean notificationsEnabled) {
            this.notificationsEnabled = notificationsEnabled;
            return this;
        }
        public Builder calendarSyncEnabled(boolean calendarSyncEnabled) {
            this.calendarSyncEnabled = calendarSyncEnabled;
            return this;
        }
        public User build() {
            return new User(this);
        }



    }

    // Getter
    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }

    public List<Integer> getFriendIds() {
        return friendIds;
    }

    public List<Integer> getGroupIds() {
        return groupIds;
    }

    public boolean isDarkModeEnabled() {
        return darkModeEnabled;
    }

    public boolean isNotificationsEnabled() {
        return notificationsEnabled;
    }

    public boolean isCalendarSyncEnabled() {
        return calendarSyncEnabled;
    }

    // Setter
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setProfilePictureUrl(String profilePictureUrl) {
        this.profilePictureUrl = profilePictureUrl;
    }

    public void setFriendIds(List<Integer> friendIds) {
        this.friendIds = friendIds;
    }

    public void setGroupIds(List<Integer> groupIds) {
        this.groupIds = groupIds;
    }

    public void setDarkModeEnabled(boolean darkModeEnabled) {
        this.darkModeEnabled = darkModeEnabled;
    }

    public void setNotificationsEnabled(boolean notificationsEnabled) {
        this.notificationsEnabled = notificationsEnabled;
    }

    public void setCalendarSyncEnabled(boolean calendarSyncEnabled) {
        this.calendarSyncEnabled = calendarSyncEnabled;
    }

    // Business Methods
    public void updateProfile(String username, String email, String profilePictureUrl) {
        this.username = username;
        this.email = email;
        this.profilePictureUrl = profilePictureUrl;
    }


    public void toggleDarkMode() { this.darkModeEnabled = !this.darkModeEnabled; }
    public void toggleNotifications() { this.notificationsEnabled = !this.notificationsEnabled; }
    public void toggleCalendarSync() { this.calendarSyncEnabled = !this.calendarSyncEnabled; }
    public void addFriend(Integer friendId) { if(friendIds != null) friendIds.add(friendId); }
    public void removeFriend(Integer friendId) { if(friendIds != null) friendIds.remove(friendId); }
    public void addGroup(Integer groupId) { if(groupIds != null) groupIds.add(groupId); }
    public void removeGroup(Integer groupId) { if(groupIds != null) groupIds.remove(groupId); }

}



