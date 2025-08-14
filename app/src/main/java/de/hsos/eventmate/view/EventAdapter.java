package de.hsos.eventmate.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event;

/**
 *To use a RecyclerView, you need to create an adapter and define the ViewHolder.
 * VErantwortlich dafür, dass Event Objekte aus dem View Model in die einzelnen Listeneinträge umzuwandeln
 */


public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> events= Collections.emptyList(); /*ToDo: kurzfistige lösung*/


    public EventViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        //Layout für einzelnen Listeneintrag Laden

    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.event_item, parent, false);
    return new EventViewHolder(view);
    }

//innere klasse, da sie nur vom Adapter benötigt wird
    class EventViewHolder extends RecyclerView.ViewHolder {
       // private final TextView eventTitelTextView;
        //private final TextView eventDateTextView;

        public EventViewHolder(View itemView) {
            super(itemView);
            /*
            eventTitelTextView = itemView.findViewById(R.id.event_Titel_Text_View);
            eventDateTextView = itemView.findViewById(R.id.event_Date_Text_View);*/

        }

    }

    @Override
    public void onBindViewHolder(EventViewHolder holder, int position) {
        Event event = events.get(position);
      //  holder.eventTitelTextView.setText(event.getTitle());
        //holder.eventDateTextView.setText(event.getDateTime().toString());
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public void setEvents(List<Event> events) {
        this.events = events;
        notifyDataSetChanged();
    }
}
