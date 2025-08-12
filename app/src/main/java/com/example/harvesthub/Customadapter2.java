package com.example.harvesthub;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

import java.util.ArrayList;
import java.util.List;

public class Customadapter2 extends ArrayAdapter<Grocery>
{
    Context cont;
    List<Grocery> list;
    int design;
    TextView tvQty2;
    int qty[];
    int price[];
    int total[];
    int grandSum=0;
    TextView tvTotal;
    Button btOrder;
    ArrayList<String> nameList = new ArrayList<String>();
    ArrayList<String> unitList = new ArrayList<String>();
    ArrayList<String> priceList = new ArrayList<String>();
    ArrayList<String> totalList = new ArrayList<String>();

    Customadapter2(Context cont, int design, List<Grocery> list,TextView tvTotal,Button btOrder)
    {
        super(cont,design,list);
        this.cont = cont;
        this.design = design;
        this.list = list;
        qty = new int[list.size()];
        price = new int[list.size()];
        total = new int[list.size()];

        this.tvTotal = tvTotal;
        this.btOrder = btOrder;
        for(int i=0;i<qty.length;i++)
        {
            qty[i]=0;
            total[i]=0;
            price[i]=list.get(i).getPrice();
            nameList.add("");
            unitList.add("");
            priceList.add("");
            totalList.add("");
        }
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent)
    {
        LayoutInflater inf = LayoutInflater.from(cont);
        View view = inf.inflate(design,null,false);

        ImageView iv = view.findViewById(R.id.iv2);
        TextView tvName = view.findViewById(R.id.tvName2);
        TextView tvPrice = view.findViewById(R.id.tvPrice2);
        TextView tvQty = view.findViewById(R.id.tvQty2);
        Button bAdd = view.findViewById(R.id.btadd2);
        Button bMin = view.findViewById(R.id.btMin2);

        tvQty.setText(""+qty[position]);



        Grocery g = list.get(position);

        tvName.setText(g.getName());
        tvPrice.setText(""+g.getPrice());

        Glide.with(cont)
                .load(g.getImage())
                .override(800,400)
                .fitCenter()
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(iv);


        bAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                grandSum = 0;
                qty[position]++;

                if(qty[position]>=1)
                {
                    nameList.set(position,g.getName());
                    unitList.set(position,""+qty[position]);
                    priceList.set(position,""+g.getPrice());
                    totalList.set(position,""+(qty[position]*g.getPrice()));
                }

                tvQty.setText(""+qty[position]);

                total[position]=qty[position]*price[position];

                for(int i=0;i<qty.length;i++)
                {
                    grandSum = grandSum +total[i];
                }

                tvTotal.setText("Total Price : "+grandSum);

            }
        });

        bMin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                grandSum = 0;
                if(qty[position]>=1)
                {
                    qty[position]--;
                    total[position]=qty[position]*price[position];
                }

                if(qty[position]>=1)
                {
                    nameList.set(position,g.getName());
                    unitList.set(position,""+qty[position]);
                    priceList.set(position,""+g.getPrice());
                    totalList.set(position,""+(qty[position]*g.getPrice()));
                }
                if(qty[position]==0)
                {
                    nameList.set(position,"");
                    unitList.set(position,"");
                    priceList.set(position,"");
                    totalList.set(position,"");
                }


                //  Toast.makeText(cont,"qty = "+qty[position]+" , PRICE = "+price[position],Toast.LENGTH_LONG).show();

                tvQty.setText(""+qty[position]);
                for(int i=0;i<qty.length;i++)
                {
                    grandSum = grandSum + total[i];
                }
                tvTotal.setText("Total Price : "+grandSum);

            }
        });

        btOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent ii = new Intent(cont, Bill.class);
                ii.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                ii.putExtra("grandSum",""+grandSum);
                ii.putStringArrayListExtra("buyname",nameList);
                ii.putStringArrayListExtra("buyunit",unitList);
                ii.putStringArrayListExtra("buyprice",priceList);
                ii.putStringArrayListExtra("buytotal",totalList);

                cont.startActivity(ii);



            }
        });


        return view;
    }



}