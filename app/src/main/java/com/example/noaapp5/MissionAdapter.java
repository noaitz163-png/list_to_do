package com.example.noaapp5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MissionAdapter extends ArrayAdapter<Mission> {

    private Context context;
    private ArrayList<Mission> data;

    public MissionAdapter(Context context, ArrayList<Mission> data) {
        super(context, 0, data);

        this.context = context;
        this.data = data;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.mission_item, parent, false);
        }

        Mission mission = data.get(position);

        TextView txtName = convertView.findViewById(R.id.txtName);
        TextView txtDescription = convertView.findViewById(R.id.txtDescription);
        ImageView imgStatus = convertView.findViewById(R.id.imgStatus);

        txtName.setText(mission.getName());
        txtDescription.setText(mission.getDescription());

        if (mission.isCompleted()) {
            imgStatus.setImageResource(R.drawable.green_circle);
        } else {
            imgStatus.setImageResource(R.drawable.red_circle);
        }

        return convertView;
    }
}
