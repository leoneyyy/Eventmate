package de.hsos.eventmate.view;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Switch;
import androidx.fragment.app.Fragment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import de.hsos.eventmate.R;

public class ProfileFragment extends Fragment {

    private ImageView profileImage;
    private TextView userName;
    private TextView userEmail;
    private Switch darkModeSwitch;
    private Switch notificationSwitch;
    private Switch calendarSyncSwitch;
    private TextView totalEventsCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        initializeViews(view);
        setupProfile();
        setupEventStatistics();

        return view;
    }

    private void initializeViews(View view) {
        profileImage = view.findViewById(R.id.profile_image);
        userName = view.findViewById(R.id.user_name);
        userEmail = view.findViewById(R.id.user_email);
        darkModeSwitch = view.findViewById(R.id.switch_dark_mode);
        notificationSwitch = view.findViewById(R.id.switch_notifications);
        calendarSyncSwitch = view.findViewById(R.id.switch_calendar_sync);
        totalEventsCount = view.findViewById(R.id.total_events_count);
    }

    private void setupProfile() {
        // Set profile data
        userName.setText("Max Mustermann");
        userEmail.setText("Examplemail@gmail.com");

        // You can set a profile image here
        // profileImage.setImageResource(R.drawable.profile_avatar);

        // Setup switch listeners
        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Handle dark mode toggle
            handleDarkModeToggle(isChecked);
        });

        notificationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Handle notification toggle
            handleNotificationToggle(isChecked);
        });

        calendarSyncSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Handle calendar sync toggle
            handleCalendarSyncToggle(isChecked);
        });

        // Set initial switch states
        darkModeSwitch.setChecked(false); // Darkmode: AUS
        notificationSwitch.setChecked(true); // Benachrichtigungen: Aktiv
        calendarSyncSwitch.setChecked(true); // Kalender-SYNC: Aktiv
    }

    private void setupEventStatistics() {
        // Set the total events count
        totalEventsCount.setText("24");
    }

    private void handleDarkModeToggle(boolean isEnabled) {
        // Implement dark mode functionality
        // This could involve changing the app theme or storing preference
        if (isEnabled) {
            // Enable dark mode
        } else {
            // Disable dark mode
        }
    }

    private void handleNotificationToggle(boolean isEnabled) {
        // Implement notification settings
        if (isEnabled) {
            // Enable notifications
        } else {
            // Disable notifications
        }
    }

    private void handleCalendarSyncToggle(boolean isEnabled) {
        // Implement calendar sync functionality
        if (isEnabled) {
            // Enable calendar sync
        } else {
            // Disable calendar sync
        }
    }

    // Method to update event statistics
    public void updateEventCount(int count) {
        if (totalEventsCount != null) {
            totalEventsCount.setText(String.valueOf(count));
        }
    }

    // Method to update user profile data
    public void updateProfile(String name, String email) {
        if (userName != null) {
            userName.setText(name);
        }
        if (userEmail != null) {
            userEmail.setText(email);
        }
    }
}