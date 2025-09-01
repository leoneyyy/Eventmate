/**
 * UserAdapter ist ein RecyclerView.Adapter, der eine Liste von User-Objekten anzeigt.
 * Jeder Eintrag zeigt den Benutzernamen, Avatar und Statusinformationen an.
 * Verantwortliche Person: Lisa Addai und Leon Schlender
 */


package de.hsos.eventmate.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.User;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> users;
    private UserClickListener userClickListener;

    public UserAdapter(List<User> users) {
        this.users = users;
    }

    public void setOnUserClickListener(UserClickListener listener){
        this.userClickListener = listener;
    }
    public void setUsers(List<User> users) {
        this.users = users;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.participant_item, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = users.get(position);
        holder.username.setText(user.getUsername());
        //  Avatar setzen, falls URL vorhanden


        //holder.status.setText(user.getCompletedTasks() + "/" + user.getTotalTasks() + " Aufgaben erledigt");
        holder.more.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(holder.itemView.getContext(), holder.more);
            popup.inflate(R.menu.user_options);

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_assign_task) {
                    if (userClickListener != null) {
                        userClickListener.onAssignTaskToUser(user); // eigene Methode im Listener
                    }
                    return true;
                } else if (id == R.id.action_remove_user) {
                    if (userClickListener != null) {
                        userClickListener.onRemoveUserFromEvent(user);
                    }
                    return true;

                } else {
                    return false;
                }
            });
            popup.show();
        });


    }

    @Override
    public int getItemCount() {
        return users != null ? users.size() : 0;
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView username;
        ImageView avatar;
        TextView status;
        ImageView more;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            username = itemView.findViewById(R.id.user_name);
            avatar = itemView.findViewById(R.id.avatar);
            status = itemView.findViewById(R.id.status);
            more = itemView.findViewById(R.id.more);
        }
    }
}
