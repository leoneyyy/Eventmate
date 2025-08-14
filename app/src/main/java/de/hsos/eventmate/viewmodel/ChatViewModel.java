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
        // Load chat messages for the given event ID
        chatMessages = (MutableLiveData<List<Message>>) repository.getMessagesForEvent(eventId);
    }

    public void sendMessage(Message message) {
        // Send a new message in the chat
        repository.insertMessage(message);
    }






    // Additional methods specific to chat functionality can be added here
    // For example, methods to send or receive messages, manage chat history, etc.
}
