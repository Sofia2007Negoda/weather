package com.example.weather2;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Click1(View view) {
        Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
        startActivity(intent);
        finish();
    }

    public void Click2(View view) {
        Intent intent = new Intent(MainActivity2.this, MainActivity4.class);
        startActivity(intent);
        finish();
    }

    public void Click3(View view) {
        Intent intent = new Intent(MainActivity2.this, MainActivity5.class);
        startActivity(intent);
        finish();
    }
    public void Click4(View view) {
        Intent intent = new Intent(MainActivity2.this, MainActivity6.class);
        startActivity(intent);
        finish();
    }
    public void Click5(View view) {
        Intent intent = new Intent(MainActivity2.this, MainActivity7.class);
        startActivity(intent);
        finish();
    }
    public void Click6(View view) {
        Intent intent = new Intent(MainActivity2.this, MainActivity8.class);
        startActivity(intent);
        finish();
    }
}
