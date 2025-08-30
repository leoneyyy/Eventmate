package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.io.Closeable;
import java.util.List;

import de.hsos.eventmate.data.IUserRepository;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.User;

public class UserViewModel extends ViewModel {

    private IUserRepository UserRepository;

    private MutableLiveData<List<User>> currentUser;

    public UserViewModel (Application application){
        super((Closeable) application);
    }

    void loadUser(String UserId){};

    void updateUserProfile(int userId,String username, String email, String profilePictureUrl) {
        // Update user profile logic
        User user= new User.Builder(username,email)
                .profilePictureUrl(profilePictureUrl)
                .build();


        UserRepository.updateUser(user);
    }



}