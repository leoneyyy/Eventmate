package de.hsos.eventmate.data;

import de.hsos.eventmate.model.Group;
import androidx.lifecycle.LiveData;

import java.util.List;

public interface GroupDao {

    LiveData<Group> getGroupById(String groupId);

    LiveData<List<Group>> getGroupsForUser(String userId);

    void insertGroup(Group group);
    void updateGroup(Group group);
    void deleteGroup(Group group);


}
