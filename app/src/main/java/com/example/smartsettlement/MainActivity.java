package com.example.smartsettlement;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Redirect to HomeActivity immediately for now
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }
}
