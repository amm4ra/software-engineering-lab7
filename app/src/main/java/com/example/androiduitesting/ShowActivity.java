package com.example.androiduitesting;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        TextView cityNameText = findViewById(R.id.city_name_text);
        Button backButton = findViewById(R.id.back_button);

        // Get the city name from the intent
        String cityName = getIntent().getStringExtra("CITY_NAME");
        if (cityName != null) {
            cityNameText.setText(cityName);
        }

        // Back button to return to MainActivity
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // This will take the user back to the previous activity
            }
        });
    }
}
