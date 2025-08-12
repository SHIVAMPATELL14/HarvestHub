package com.example.harvesthub;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class Address extends Activity {

     EditText etAddress,etCity,etState,etCon;

    Button btconn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_customer_address);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        etAddress = findViewById(R.id.etAddress);
        etState = findViewById(R.id.etState);
        etCity = findViewById(R.id.etCity);
        etCon = findViewById(R.id.etCon);
        btconn = findViewById(R.id.btconn);

    btconn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {

            Intent ii = new Intent(getApplicationContext(), Payment.class);
            startActivity(ii);
        }
    });

    }
}