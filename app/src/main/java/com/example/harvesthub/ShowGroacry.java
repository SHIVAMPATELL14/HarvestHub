package com.example.harvesthub;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;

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

public class ShowGroacry extends AppCompatActivity {

    ListView lv;
    DatabaseReference dbRef=null;
    List<Grocery> list = new ArrayList<Grocery>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_groacry);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lv=findViewById(R.id.lv);

        //  list.add(new Vegetable(R.drawable.onion,"onion",2300000));

        //CustomAdapter ca = new CustomAdapter(getApplicationContext(),R.layout.mydesign,list);
        //lv.setAdapter(ca);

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
                CustomAdapter ca= new CustomAdapter((Context) ShowGroacry.this,R.layout.mydesign,list);
                lv.setAdapter(ca);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}