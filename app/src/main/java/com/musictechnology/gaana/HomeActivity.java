package com.musictechnology.gaana;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements
        BottomNavigationView.OnNavigationItemSelectedListener {

    BottomNavigationView bottomNavigationView;
    FrameLayout frameLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setTitle("Gaana");

        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.pink)));

        bottomNavigationView=findViewById(R.id.menuHomeBottom);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.menuHomebottomnavMusic);
        frameLayout=findViewById(R.id.flmenuHome);
    }

    MusicFragment musicFragment=new MusicFragment();
    SearchFragment searchFragment=new SearchFragment();
    LikeFragment likeFragment=new LikeFragment();
    DownloadFragment downloadFragment=new DownloadFragment();

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.menuHomebottomnavMusic){

            getSupportFragmentManager().beginTransaction().replace(R.id.flmenuHome,musicFragment).commit();
        } else if (item.getItemId() == R.id.menuHomebottomnavSearch) {
            getSupportFragmentManager().beginTransaction().replace(R.id.flmenuHome,searchFragment).commit();

        } else if (item.getItemId() == R.id.menuHomebottomnavFavorite) {
            getSupportFragmentManager().beginTransaction().replace(R.id.flmenuHome,likeFragment).commit();
        } else if (item.getItemId() == R.id.menuHomebottomnavDownload) {
            getSupportFragmentManager().beginTransaction().replace(R.id.flmenuHome,downloadFragment).commit();
        }
        return true;
    }
}