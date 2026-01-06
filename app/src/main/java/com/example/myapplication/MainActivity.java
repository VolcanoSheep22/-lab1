package com.example.myapplication;

import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }


    public void onButtonClick(View view) {
        String toastText = "";

        switch (view.getId()) {
            case R.id.btnFacilities:
                toastText = "Facilities clicked";
                break;
            case R.id.btnEvents:
                toastText = "Events clicked";
                break;
            case R.id.btnClubs:
                toastText = "Clubs clicked";
                break;
            case R.id.btnSupport:
                toastText = "Support clicked";
                break;
        }

        Toast.makeText(this, toastText, Toast.LENGTH_SHORT).show();
    }
}