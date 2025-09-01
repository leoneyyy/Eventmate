package de.hsos.eventmate.view;

/**
 * SplashActivity zeigt einen Startbildschirm für eine kurze Dauer an, bevor zur MainActivity gewechselt wird.
 * Dies wird durch einen Handler mit einer Verzögerung von 2 Sekunden realisiert.
 * Nach Ablauf der Zeit wird die MainActivity gestartet und die SplashActivity beendet.
 * * Verantwortliche Person: Lisa Addai
 */

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;


import androidx.appcompat.app.AppCompatActivity;

import de.hsos.eventmate.R;

public class SplashActivity extends AppCompatActivity {

    /** onCreate
     * Setzt das Layout der SplashActivity und startet einen Handler, der nach 2 Sekunden die MainActivity öffnet.
     * @param savedInstanceState Gespeicherter Zustand
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.splash_screen_activity);


        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {

                Intent intent = new Intent(SplashActivity.this, MainActivity.class);

                startActivity(intent);

                SplashActivity.this.finish();

            }
        }, 2000);

    }
}