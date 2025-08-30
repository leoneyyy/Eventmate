package de.hsos.eventmate.view.event;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.GroupViewModel;

/**
 *To use a RecyclerView, you need to create an adapter and define the ViewHolder.
 * VErantwortlich dafür, dass Event Objekte aus dem View Model in die einzelnen Listeneinträge umzuwandeln
 */
/*Lisa*/

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> events;

    private EventClickListener eventClickListener;
    private GroupViewModel eventDetailViewModel;




    public EventAdapter(List<Event> events, EventClickListener eventClickListener) {
if(events != null) {
    this.events = events;
}else{
    this.events= Collections.emptyList();
}
this.eventClickListener=eventClickListener;

    }

    public EventViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        //Layout für einzelnen Listeneintrag Laden

    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.event_item, parent, false);
    return new EventViewHolder(view);
    }

//innere klasse, da sie nur vom Adapter benötigt wird
    //Speichert referenzen auf die einzelnen Views aus dem Layout
    class EventViewHolder extends RecyclerView.ViewHolder {

        public TextView eventTitelTextView;
        public TextView subtitelTextView;
        public TextView progressTextView;
        public ProgressBar progressBar;

       public  LinearLayout  membersLayout;
        public TextView moreMembersTextView;
     public Button viewDetailsButton;




        public EventViewHolder(View itemView)   {
            super(itemView);

           initializeEvent();


        }

        public void initializeEvent(){
            eventTitelTextView = itemView.findViewById(R.id.card_title);
            subtitelTextView = itemView.findViewById(R.id.card_subtitle);
            progressTextView = itemView.findViewById(R.id.progressInPercent);
            progressBar = itemView.findViewById(R.id.card_progressBar);
            membersLayout = itemView.findViewById(R.id.card_members);
            moreMembersTextView = itemView.findViewById(R.id.more_members);
            viewDetailsButton = itemView.findViewById(R.id.view_details_button);

        }

    }
    //Daten des Events werden mit dem Views im Viewholder verbunden
    @Override
    public void onBindViewHolder(EventViewHolder holder, int position) {

bindData(holder,position);




    }

    private int dpToPx(Context context, int dp) {
        float density = context.getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public void setEvents(List<Event> events) {
        this.events = events;
        notifyDataSetChanged();
    }

    private void setUpClickListeners(){

    }
    private void bindData( EventViewHolder holder, int position){

        if(events!=null&&position<events.size()) {
            Event event = events.get(position);
            holder.eventTitelTextView.setText(event.getTitle());
            holder.subtitelTextView.setText(event.getDateTime().toString());

            // int progress = event.getProgress();
            // int progress = eventDetailViewModel.getProgressPercentage().getValue();
            //holder.progressTextView.setText(progress+"%");

            //holder.progressBar.setProgress(event.getProgress());
            //holder.progressBar.setProgress(progress);

            /*holder.membersLayout.removeAllViews();
            List<String> avatarUrls = event.getMemberAvatarUrls();
            int maxAvatars = Math.min(avatarUrls.size(), 3);

            for (int i = 0; i < maxAvatars; i++) {
                String avatarUrl = avatarUrls.get(i);
                CircleImageView avatarImageView = new CircleImageView(holder.itemView.getContext());

                //
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                        dpToPx(holder.itemView.getContext(), 32),
                        dpToPx(holder.itemView.getContext(), 32)
                );

                if (i == 0) {
                    layoutParams.setMarginStart(dpToPx(holder.itemView.getContext(), 8));
                } else {
                    layoutParams.setMarginStart(dpToPx(holder.itemView.getContext(), -8));
                }

                avatarImageView.setLayoutParams(layoutParams);


                //Bild laden
                Glide.with(holder.itemView.getContext()).load(avatarUrl).placeholder(R.drawable.icon_profile_placeholder2).into(avatarImageView);
                holder.membersLayout.addView(avatarImageView);
            }

            if (event.getParticipantIds().size() > 3) {
                holder.moreMembersTextView.setText("+" + (event.getParticipantIds().size() - 3) + " weitere");
                holder.moreMembersTextView.setVisibility(View.VISIBLE);
            } else {
                holder.moreMembersTextView.setVisibility(View.GONE);
            }*/


            holder.viewDetailsButton.setOnClickListener(v -> {
                if (eventClickListener != null) {
                    eventClickListener.onDetailsButtonClick(event);

                }

            });

        }

    }

}
