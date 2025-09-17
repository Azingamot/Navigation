package com.example.navigationpractice;

import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    ImageView image;
    TextView text;
    BottomNavigationView menu;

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
        image = findViewById(R.id.imageView);
        text = findViewById(R.id.textView);
        menu = findViewById(R.id.menu);

        menu.getMenu().setGroupCheckable(0, true, false);
        for (int i = 0; i < menu.getMenu().size(); i++) {
            menu.getMenu().getItem(i).setChecked(false);
        }
        menu.getMenu().setGroupCheckable(0, true, true);

        menu.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                text.setText(String.valueOf(item.getTitle()));
                image.setImageDrawable(item.getIcon());
                return true;
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();

    }
}