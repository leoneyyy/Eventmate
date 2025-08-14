package de.hsos.eventmate.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;


import androidx.appcompat.app.AppCompatActivity;

import de.hsos.eventmate.R;

public class SplashActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Layout setzen
        setContentView(R.layout.splash_screen_activity);

    //Handler, um Verzögerung zu erzeugen
  new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
      @Override
      public void run() {
          //um von splash zur mainactivity zu wechseln
          Intent intent = new Intent(SplashActivity.this, MainActivity.class);
          //mainactivity starten
          startActivity(intent);
//Beenden der splashactivity
          SplashActivity.this.finish();

      }
        },2000);

    }
}