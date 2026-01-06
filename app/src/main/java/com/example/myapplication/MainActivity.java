package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    
    private int getButtonIndex(View view) {
        switch (view.getId()) {
            case R.id.btnFacilities:
                return 0;
            case R.id.btnEvents:
                return 1;
            case R.id.btnClubs:
                return 2;
            case R.id.btnSupport:
                return 3;
            default:
                return -1;
        }
    }


    public void onButtonClick(View view) {

        int buttonIndex = getButtonIndex(view);
        if (buttonIndex == -1) {
            return;
        }


        String[] toastTexts = {
                "Facilities clicked",
                "Events clicked",
                "Clubs clicked",
                "Support clicked"
        };
        String toastText = toastTexts[buttonIndex];
        Toast.makeText(this, toastText, Toast.LENGTH_SHORT).show();


        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra("selected_index", buttonIndex);
        startActivity(intent);
    }
}


