package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.ChatViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;

public class EventDetailFragment extends Fragment {
   private EventViewModel eventViewModel;
   private TaskViewModel taskViewModel;

   private ChatViewModel chatViewModel;

   private TextView eventTitle;
   private TextView eventDescription; //Date, time, tasks, location etc
   private TextView taskTitle;
   private TextView taskDescription;

   private Button distributeTasks;

   private RecyclerView participantList;
    private RecyclerView taskList;

   // private RecyclerView chatMessages;




    //Leerer Konstruktor für Fragmentmanager

    public EventDetailFragment(){

    }

   public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
       View view = inflater.inflate(R.layout.event_details_fragment, container, false);



       taskList = view.findViewById(R.id.task_list);
       //chatMessages = view.findViewById(R.id.chat_messages);

    return view;
   }

    public EventDetailFragment(Event event){

    }

   public void loadEventData(){

   }

    public void loadTaskdata(){

    }






}
