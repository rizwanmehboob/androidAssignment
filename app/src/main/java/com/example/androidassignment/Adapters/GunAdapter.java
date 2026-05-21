package com.example.androidassignment.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidassignment.Models.GunModel;
import com.example.androidassignment.R;

import java.util.ArrayList;

public class GunAdapter extends RecyclerView.Adapter<GunAdapter.viewHolder> {

    ArrayList<GunModel> gunList;
    Context context;

    public GunAdapter(ArrayList<GunModel> gunList, Context context) {
        this.gunList = gunList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.sample_recyclerview, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        GunModel model = gunList.get(position);
        holder.imgview.setImageResource(model.getGunImage());
        holder.txtview.setText(model.getGunName());
    }

    @Override
    public int getItemCount() {
        return gunList.size();
    }

    public static class viewHolder extends RecyclerView.ViewHolder {
        ImageView imgview;
        TextView txtview;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            imgview = itemView.findViewById(R.id.imageView);
            txtview = itemView.findViewById(R.id.textView);
        }
    }
}
