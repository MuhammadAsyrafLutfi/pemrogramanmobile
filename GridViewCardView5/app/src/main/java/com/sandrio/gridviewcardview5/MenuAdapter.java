package com.sandrio.gridviewcardview5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class MenuAdapter extends BaseAdapter {

    private final Context context;
    private final String[] judul;
    private final int[] gambar;

    public MenuAdapter(Context context, String[] judul, int[] gambar) {
        this.context = context;
        this.judul = judul;
        this.gambar = gambar;
    }

    @Override
    public int getCount() {
        return judul.length;
    }

    @Override
    public Object getItem(int position) {
        return judul[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_menu, parent, false);
        }
        ImageView img = convertView.findViewById(R.id.imgMenu);
        TextView txt = convertView.findViewById(R.id.txtMenu);
        img.setImageResource(gambar[position]);
        txt.setText(judul[position]);
        return convertView;
    }
}
