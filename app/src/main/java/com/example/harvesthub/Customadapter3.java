package com.example.harvesthub;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class Customadapter3 extends ArrayAdapter<String>
{
    ArrayList<String> nameList;
    ArrayList<String> unitList;
    ArrayList<String> priceList;
    ArrayList<String> totalList;
    Context cont;
    int design;
    Button btpay;

    Customadapter3(Context cont,int design,ArrayList<String> nameList,ArrayList<String> unitList,ArrayList<String> priceList,ArrayList<String> totalList,Button btpay)
    {
        super(cont,design,nameList);
        this.cont = cont;
        this.design = design;
        this.nameList = nameList;
        this.unitList = unitList;
        this.priceList = priceList;
        this.totalList = totalList;
        this.btpay =btpay;
       // Toast.makeText(cont," size = "+unitList.size(),Toast.LENGTH_LONG).show();

    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        LayoutInflater inflat = LayoutInflater.from(cont);
        View view = inflat.inflate(design,null,false);


        TextView gName = view.findViewById(R.id.gName);
        TextView gPrice = view.findViewById(R.id.gPrice);
        TextView gUnit = view.findViewById(R.id.gStock);
        TextView gTotal = view.findViewById(R.id.gTotal);

        gName.setText(""+nameList.get(position));
        gPrice.setText(""+priceList.get(position));
        gUnit.setText(""+unitList.get(position));
        gTotal.setText(""+totalList.get(position));

        btpay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent ii = new Intent(cont, Address.class);
                cont.startActivity(ii);

            }
        });


        return view;
    }


}
