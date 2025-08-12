package com.example.harvesthub;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Payment extends AppCompatActivity {


    TextView tvpaytol,tvhhpay;

    RadioButton radioUpi,radioNetBanking,radioCOD;
    Button bypayy,btcanl;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });


        tvpaytol = findViewById(R.id.tvpaytol);
        tvhhpay = findViewById(R.id.tvhhpay);
        radioUpi = findViewById(R.id.radioUpi);
        radioCOD = findViewById(R.id.radioCOD);
        radioNetBanking = findViewById(R.id.radioNetBanking);
        bypayy = findViewById(R.id.bypayy);
        btcanl = findViewById(R.id.btcanl);


    }


}