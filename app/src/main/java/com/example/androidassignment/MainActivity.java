package com.example.androidassignment;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidassignment.Adapters.GunAdapter;
import com.example.androidassignment.Models.GunModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.reView);

        ArrayList<GunModel> gunList = new ArrayList<>();

        gunList.add(new GunModel(R.raw.awm, "AWM"));
        gunList.add(new GunModel(R.raw.mp5, "MP5"));
        gunList.add(new GunModel(R.raw.p90, "P90"));
        gunList.add(new GunModel(R.raw.cg15, "CG15"));
        gunList.add(new GunModel(R.raw.scar, "SCAR"));
        gunList.add(new GunModel(R.raw.trogon, "Trogon"));

        GunAdapter adapter = new GunAdapter(gunList, this);
        recyclerView.setAdapter(adapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
    }
}
