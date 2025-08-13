package de.hsos.eventmate.data;

import de.hsos.eventmate.model.Group;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface GroupDao {


   @Query("SELECT * FROM `groups` WHERE groupId = :groupId")
    LiveData<Group> getGroupById(String groupId);


 @Query("SELECT * FROM `groups` WHERE memberIds LIKE '%' || :userId || '%'")
    LiveData<List<Group>> getGroupsForUser(String userId);


    @Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    void insertGroup(Group group);

    @Update
    void updateGroup(Group group);


    @Delete
    void deleteGroup(Group group);


}
