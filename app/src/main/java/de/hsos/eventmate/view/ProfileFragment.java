package de.hsos.eventmate.view;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatDelegate;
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

    private SharedPreferences prefs;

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

        SharedPreferences prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE);

        boolean darkModeEnabled = prefs.getBoolean("dark_mode", false);
        darkModeSwitch.setOnCheckedChangeListener(null);
        darkModeSwitch.setChecked(darkModeEnabled);
        handleDarkModeToggle(darkModeEnabled);

        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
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

    }

    private void setupEventStatistics() {
        // Set the total events count
        totalEventsCount.setText("24");
    }

    private void handleDarkModeToggle(boolean isEnabled) {
        if (isEnabled) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        requireContext()
                .getSharedPreferences("settings", Context.MODE_PRIVATE)
                .edit()
                .putBoolean("dark_mode", isEnabled)
                .apply();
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