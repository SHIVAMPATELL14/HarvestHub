package com.example.harvesthub;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Bill extends Activity {

    ArrayList<String> nameList = new ArrayList<String>();
    ArrayList<String> unitList = new ArrayList<String>();
    ArrayList<String> priceList = new ArrayList<String>();
    ArrayList<String> totalList = new ArrayList<String>();
    int grandSum=0;

    ListView lvbill;
    TextView tvbill;
    Button btpay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bill);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Intent ii = getIntent();
        grandSum=Integer.parseInt(ii.getStringExtra("grandSum"));
        nameList = ii.getStringArrayListExtra("buyname");
        unitList = ii.getStringArrayListExtra("buyunit");
        priceList = ii.getStringArrayListExtra("buyprice");
        totalList= ii.getStringArrayListExtra("buytotal");


        lvbill= findViewById(R.id.lvbill);
        tvbill= findViewById(R.id.tvbill);
        btpay = findViewById(R.id.btpay);

        tvbill.setText("Bill Amount : "+grandSum);

        Customadapter3 ca3 = new Customadapter3(Bill.this,R.layout.mydesign3,nameList,unitList,priceList,totalList,btpay);
        lvbill.setAdapter(ca3);

    }
}