package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ImageView image = findViewById(R.id.fly_image);
        Button button=findViewById(R.id.toggleDevCredsVisibilityButton);
        RelativeLayout devCreds=findViewById(R.id.dev_creds);

        findViewById(R.id.toggleImageVisibilityButton).setOnClickListener((view)->{
            if (image.getVisibility() == View.VISIBLE) {
                image.setVisibility(View.GONE);
            } else {
                image.setVisibility(View.VISIBLE);
            }
        });

        findViewById(R.id.toggleDevCredsVisibilityButton).setOnClickListener((view)->{
            if (devCreds.getVisibility() == View.VISIBLE) {
                devCreds.setVisibility(View.GONE);
                button.setText("Скрыть создателя");
            } else {
                devCreds.setVisibility(View.VISIBLE);
                button.setText("Показать создателя");
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}