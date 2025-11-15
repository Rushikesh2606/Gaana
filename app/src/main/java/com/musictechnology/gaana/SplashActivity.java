package com.musictechnology.gaana;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {

    ImageView ivlogo;
    TextView tvtitle,tvSubTitle;
    Animation fadeInAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ivlogo=findViewById(R.id.ivMainlogo);
        tvtitle=findViewById(R.id.tvMaintitle);
        tvSubTitle=findViewById(R.id.tvMainsubtitle1);

        fadeInAnimation= AnimationUtils.loadAnimation(SplashActivity.this,R.anim.fadein);

        ivlogo.setAnimation(fadeInAnimation);
        tvtitle.setAnimation(fadeInAnimation);
        tvSubTitle.setAnimation(fadeInAnimation);

        Handler h=new Handler();
        h.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i=new Intent(SplashActivity.this, HomeActivity.class);
                startActivity(i);
            }
        },3000);
    }
}