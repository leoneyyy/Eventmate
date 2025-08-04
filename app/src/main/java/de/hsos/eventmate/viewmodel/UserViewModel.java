package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.io.Closeable;
import java.util.List;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.User;

public class UserViewModel extends ViewModel {

    private Repository repository;

    private MutableLiveData<List<User>> currentUser;

    public UserViewModel (Application application){
        super((Closeable) application);
    }

    void loadUser(String UserId){};

    void updateUserProfile(String username, String email, String profilePictureUrl) {
        // Update user profile logic
        User user = new User(username,email,profilePictureUrl);
        user.setUsername(username);
        user.setEmail(email);
        user.setProfilePictureUrl(profilePictureUrl);

        repository.updateUser(user);
    }



}