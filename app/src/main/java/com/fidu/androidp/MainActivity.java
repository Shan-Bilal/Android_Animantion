package com.fidu.androidp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String ALTERNATE_GREETING = "alternateGreeting";
    private static final long ANIMATION_DURATION_MS = 350;
    private TextView greeting;
    private boolean alternateGreeting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        greeting = findViewById(R.id.greeting);
        alternateGreeting = savedInstanceState != null
                && savedInstanceState.getBoolean(ALTERNATE_GREETING);
        updateGreeting();

        Button replay = findViewById(R.id.replay);
        replay.setOnClickListener(view -> animateGreeting(24));

        Button change = findViewById(R.id.change_greeting);
        change.setOnClickListener(view -> {
            alternateGreeting = !alternateGreeting;
            updateGreeting();
            animateGreeting(0);
        });
    }

    private void updateGreeting() {
        greeting.setText(alternateGreeting
                ? R.string.alternate_greeting : R.string.initial_greeting);
    }

    private void animateGreeting(int offsetDp) {
        greeting.animate().cancel();
        greeting.setAlpha(0f);
        greeting.setTranslationY(offsetDp * getResources().getDisplayMetrics().density);
        greeting.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(ANIMATION_DURATION_MS)
                .start();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putBoolean(ALTERNATE_GREETING, alternateGreeting);
        super.onSaveInstanceState(outState);
    }
}
