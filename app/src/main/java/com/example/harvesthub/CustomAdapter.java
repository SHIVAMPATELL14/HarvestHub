package com.example.harvesthub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

import java.util.List;


public class CustomAdapter extends ArrayAdapter<Grocery>
    {
        Context cont;
        List<Grocery> list;
        int design;

        CustomAdapter(Context cont, int design, List<Grocery> list)
        {
            super(cont,design,list);
            this.cont = cont;
            this.design = design;
            this.list = list;
        }



        @Override
        public View getView(final int position, View convertView, ViewGroup parent)
        {

            LayoutInflater inf = LayoutInflater.from(cont);
            View view= inf.inflate(design,null,false);

            ImageView iv = view.findViewById(R.id.img);
            TextView name = view.findViewById(R.id.tvname);
            TextView price = view.findViewById(R.id.tvprice);

            Grocery g = list.get(position);
            name.setText(g.getName());
            price.setText(""+g.getPrice());


            Glide.with(cont)
                    .load(g.getImage())
                    .override(800,400)
                    .fitCenter()
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(iv);

            return view;
        }
}
