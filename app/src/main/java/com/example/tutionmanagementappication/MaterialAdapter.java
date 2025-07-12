package com.example.tutionmanagementappication;

import android.app.Activity;
import android.content.Context;
import android.view.*;
import android.widget.*;

import java.util.ArrayList;
import java.util.Random;

public class MaterialAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<String> titles;
    private ArrayList<String> descriptions;

    public MaterialAdapter(Context context, ArrayList<String> titles, ArrayList<String> descriptions) {
        this.context = context;
        this.titles = titles;
        this.descriptions = descriptions;
    }

    @Override
    public int getCount() {
        return titles.size();
    }

    @Override
    public Object getItem(int position) {
        return titles.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        TextView title, desc, note;
        ImageView icon;
        ProgressBar progressRing;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = ((Activity) context).getLayoutInflater();
            convertView = inflater.inflate(R.layout.list_item_material, parent, false);

            holder = new ViewHolder();
            holder.title = convertView.findViewById(R.id.materialTitle);
            holder.desc = convertView.findViewById(R.id.materialDesc);
            holder.note = convertView.findViewById(R.id.materialNote);
            holder.icon = convertView.findViewById(R.id.materialIcon);
            holder.progressRing = convertView.findViewById(R.id.progressRing);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.title.setText(titles.get(position));
        holder.desc.setText(descriptions.get(position));
        holder.note.setText("Tap to open");

        // Random progress ring value
        Random rand = new Random();
        int progress = 70 + rand.nextInt(31); // 70–100%
        holder.progressRing.setProgress(progress);

        return convertView;
    }
}
