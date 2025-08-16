package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Group;
import de.hsos.eventmate.model.Message;

public class GroupViewModel extends AndroidViewModel {

    Repository repository;

    MutableLiveData<List<Group>> userGroups;

    public GroupViewModel(Application application) {
        super(application);
    }
/*
   public void loadGroupsForUser(String userId) {
        // Load groups for the given user ID
        userGroups = (MutableLiveData<List<Group>>) repository.getGroupsForUser(userId);
    }

    public void createGroup(Group group) {
        // Create a new group
        repository.insertGroup(group);
    }

    public void updateGroup(Group group) {
        // Update an existing group
        repository.updateGroup(group);
    }

    public void deleteGroup(Group group) {
        // Delete a group
        repository.deleteGroup(group);
    }

    public void addMemberToGroup(String groupId, String userId) {
        // Add a member to the group
        repository.addMemberToGroup(groupId, userId);
    }
    public void removeMemberFromGroup(String groupId, String userId) {
        // Remove a member from the group
        repository.removeMemberFromGroup(groupId, userId);
    }*/

}
