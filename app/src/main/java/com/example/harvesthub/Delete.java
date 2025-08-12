package com.example.harvesthub;
import android.os.Bundle;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Delete extends Activity {
    Spinner spGrocerydel;
    EditText etStockdel;
    EditText etPricedel;
    Button btdel;
    Button btcan;
    ArrayList<String> namelist = new ArrayList<String>();
    ArrayList<Grocery> gList = new ArrayList<Grocery>();
    DatabaseReference dbRef = null;
    DatabaseReference dbDel = null;
    Grocery gDel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spGrocerydel = findViewById(R.id.spGrocerydel);
        etStockdel = findViewById(R.id.etStockdel);
        etPricedel = findViewById(R.id.etPricedel);
        btdel = findViewById(R.id.btdel);
        btcan = findViewById(R.id.btcan);


        dbRef = FirebaseDatabase.getInstance().getReference("grocery");

        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                namelist.clear();
                gList.clear();

                for(DataSnapshot snap : snapshot.getChildren())
                {
                    Grocery gr = snap.getValue(Grocery.class);
                    gList.add(gr);
                    namelist.add(gr.getName());
                }

                ArrayAdapter<String> ad = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1,namelist);
                spGrocerydel.setAdapter(ad);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        spGrocerydel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                gDel = gList.get(position);
                etStockdel.setText(""+gDel.getStock());
                etPricedel.setText(""+gDel.getPrice());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        btdel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dbRef = FirebaseDatabase.getInstance().getReference("grocery");

                dbRef.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        for(DataSnapshot snap : snapshot.getChildren())
                        {
                           Grocery g = snap.getValue(Grocery.class);
                            if(g.getName().equals(gDel.getName()))
                            {
                                snap.getRef().removeValue();
                            }

                        }

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });



            }
        });


    }
}