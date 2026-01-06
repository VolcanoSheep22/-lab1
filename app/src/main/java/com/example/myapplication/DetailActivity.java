package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    @Overrides
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);


        int index = getIntent().getIntExtra("index", 0);

        String[] titles = getResources().getStringArray(R.array.topic_titles);
        String[] details = getResources().getStringArray(R.array.topic_details);
        String[] imageNames = getResources().getStringArray(R.array.topic_images);


        String title = titles[index];
        String detail = details[index];
        String imageName = imageNames[index];


        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvContent = findViewById(R.id.tvDetailContent);
        ImageView ivImage = findViewById(R.id.ivDetailImage);


        tvTitle.setText(title);
        tvContent.setText(detail);

        int imageResId = getResources().getIdentifier(
                imageName,
                "drawable",
                getPackageName()  
        );
        ivImage.setImageResource(imageResId);
    }
}