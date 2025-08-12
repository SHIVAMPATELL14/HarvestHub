package com.example.harvesthub;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class Shopnow extends Activity {

    ListView lv;
    TextView tvTotal;
    Button btOrder;
    DatabaseReference dbRef=null;
    List<Grocery> list = new ArrayList<Grocery>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shopnow);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lv = findViewById(R.id.lv);
        tvTotal = findViewById(R.id.tvTotal);
        btOrder = findViewById(R.id.btOrder);
        dbRef = FirebaseDatabase.getInstance().getReference("grocery");

        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();

                for(DataSnapshot snap : snapshot.getChildren())
                {
                    Grocery gr = snap.getValue(Grocery.class);
                    list.add(gr);
                }
                Customadapter2 ca = new Customadapter2 (Shopnow.this,R.layout.mydesign2,list,tvTotal,btOrder);
                lv.setAdapter(ca);
            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


    }

}