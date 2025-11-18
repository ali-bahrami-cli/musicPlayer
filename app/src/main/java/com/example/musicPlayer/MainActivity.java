package com.example.musicPlayer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.musicPlayer.tasks.broadcast.ConnectionStatusActivity;
import com.example.musicPlayer.tasks.dialog.DialogActivity;
import com.example.musicPlayer.tasks.musicplayer.PlayListActivity;
import com.example.musicPlayer.tasks.userinfo.UserInfoActivity;

public class MainActivity extends AppCompatActivity {
    Button btnTaskOne, btnTaskTwo, btnTaskThree, btnTaskFour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnTaskOne = findViewById(R.id.btnTaskOne);
        btnTaskTwo = findViewById(R.id.btnTaskTwo);
        btnTaskThree = findViewById(R.id.btnTaskThree);
        btnTaskFour = findViewById(R.id.btnTaskFour);
        btnTaskOne.setOnClickListener(v ->
                startActivity(new Intent(this, UserInfoActivity.class))
        );
        btnTaskTwo.setOnClickListener(v ->
            startActivity(new Intent(this, DialogActivity.class))
        );

        btnTaskThree.setOnClickListener(v ->
                startActivity(new Intent(this, ConnectionStatusActivity.class))
        );

        btnTaskFour.setOnClickListener(v ->
                startActivity(new Intent(this, PlayListActivity.class))
        );


    }
}