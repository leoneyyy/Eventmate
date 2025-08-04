package de.hsos.eventmate.data;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.lifecycle.LiveData;
import java.util.List;



import de.hsos.eventmate.model.User;

@Dao
public interface UserDao {

    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    LiveData<User> getUserById(String userId);

    @Insert
    void insertUser(User user);
    @Insert
    void updateUser(User user);
    @Delete
    void deleteUser(User user);
}
