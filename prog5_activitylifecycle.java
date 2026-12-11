package com.example.programs;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class prog5_activitylifecycle extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d("Mytag","oncreatecall");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Mytag","onstartcall");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Mytag","onpausecall");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Mytag","onresumecall");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Mytag","onstopcall");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Mytag","ondestroycall");
    }
}
