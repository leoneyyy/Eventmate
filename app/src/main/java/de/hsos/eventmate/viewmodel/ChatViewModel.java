/**
 * Chat ViewModel für die Verwaltung von Chat-Nachrichten in einer Event-Chat-Schnittstelle.
 * Verantwortliche Person: Leon Schlender und Lisa Addai
 */

package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Message;

public class ChatViewModel extends AndroidViewModel {

    public ChatViewModel(Application application) {
        super(application);
    }

    Repository repository;

    MutableLiveData<List<Message>> chatMessages;

    public void loadChatMessages(Integer eventId) {

        chatMessages = (MutableLiveData<List<Message>>) repository.getMessagesForEvent(eventId);
    }

    public void sendMessage(Message message) {

        repository.insertMessage(message);
    }







}
