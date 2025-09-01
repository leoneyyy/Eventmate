/**
 * ViewModel für die Verwaltung von Benutzerdaten und Profilaktualisierungen.
 * Verantwortliche Person: Lisa Addai
 */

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


    /**
     * Konstruktor
     *
     * @param application
     */
    public UserViewModel(Application application) {
        super((Closeable) application);
    }


    /**
     * Lädt die Benutzerdaten basierend auf der Benutzer-ID.
     *
     * @param UserId
     */
    void loadUser(String UserId) {
    }

    ;

    /**
     * Aktualisiert das Benutzerprofil mit den angegebenen Informationen.
     *
     * @param userId
     * @param username
     * @param email
     * @param profilePictureUrl
     */

    void updateUserProfile(int userId, String username, String email, String profilePictureUrl) {

        User user = new User.Builder(username, email)
                .profilePictureUrl(profilePictureUrl)
                .build();


        UserRepository.updateUser(user);
    }


}