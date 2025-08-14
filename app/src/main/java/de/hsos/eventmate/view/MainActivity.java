package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import de.hsos.eventmate.R;
import de.hsos.eventmate.viewmodel.ChatViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GroupViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity {
 UserViewModel userViewModel;
 EventViewModel eventViewModel;

 TaskViewModel taskViewModel;

 ChatViewModel chatViewModel;

 GroupViewModel groupViewModel;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_icons, menu);
        return true;

    }
   @Override
   public void onOptionsItemselect(MenuItem item) {

    }
    public void setUpNavigation(){

    }
}