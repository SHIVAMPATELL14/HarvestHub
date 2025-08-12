package com.example.harvesthub;


import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Update extends Activity {

    Spinner spGroceryUpd;
    EditText etStockupd;
    EditText etPriceupd;
    EditText etUnitupd;
    Button btUpd;
    Button btcan;
    ArrayList<String> namelist = new ArrayList<String>();
    ArrayList<Grocery> gList = new ArrayList<Grocery>();
    DatabaseReference dbRef = null;
    DatabaseReference dbupdate = null;
    Grocery gupd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spGroceryUpd = findViewById(R.id.spGroceryUpd);
        etStockupd = findViewById(R.id.etStockupd);
        etPriceupd = findViewById(R.id.etPriceupd);
        etUnitupd = findViewById(R.id.etUnitupd);
        btUpd = findViewById(R.id.btUpd);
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
                spGroceryUpd.setAdapter(ad);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        spGroceryUpd.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                gupd = gList.get(position);
                etStockupd.setText(""+gupd.getStock());
                etPriceupd.setText(""+gupd.getPrice());
                etUnitupd.setText(""+gupd.getUnit());


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        btUpd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbRef = FirebaseDatabase.getInstance().getReference("grocery");

                String name = gupd.getName();
                int stock=Integer.parseInt(etStockupd.getText().toString());
                int price = Integer.parseInt(etPriceupd.getText().toString());
                String unit = etUnitupd.getText().toString();
                String gid = gupd.getGid();
                String imgurl = gupd.getImage();

                Grocery newGr = new Grocery(gid,name,unit,price,stock,imgurl);

                dbRef = dbRef.child(gid);
                dbRef.setValue(newGr);


                etPriceupd.setText("");
                etUnitupd.setText("");
                etStockupd.setText("");

            }
        });
    }
}