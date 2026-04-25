package com.example.endsem;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class FoodGridAdapter extends BaseAdapter {

    Context context;
    String[] names;
    int[] images;

    public FoodGridAdapter(Context context, String[] names, int[] images) {
        this.context = context;
        this.names = names;
        this.images = images;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);

        ImageView img = new ImageView(context);
        img.setLayoutParams(new LinearLayout.LayoutParams(180, 180));
        img.setImageResource(images[position]);

        TextView tv = new TextView(context);
        tv.setText(names[position]);
        tv.setTextSize(18);

        layout.addView(img);
        layout.addView(tv);

        return layout;
    }
}