package com.example.booksapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ViewHolder> {

    private Context context;
    private ArrayList<ItemData> values;
    private LayoutInflater inflater;

    public ItemAdapter(Context context, ArrayList<ItemData> values) {
        this.context = context;
        this.values = values;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        ItemData data = values.get(position);

        holder.titleText.setText(data.itemTitle);
        holder.authorText.setText("Penulis : " + data.itemAuthor);
        holder.yearText.setText("Tahun : " + data.itemYear);
        holder.languageText.setText("Bahasa : " + data.itemLanguage);
        holder.publisherText.setText("Penerbit : " + data.itemPublisher);
        holder.editionText.setText("Edisi : " + data.itemEdition);

        Glide.with(context)
                .load(data.itemImage)
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .into(holder.imgBook);
    }

    @Override
    public int getItemCount() {
        return values.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgBook;

        TextView titleText;
        TextView authorText;
        TextView yearText;
        TextView languageText;
        TextView publisherText;
        TextView editionText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgBook = itemView.findViewById(R.id.imgBook);

            titleText = itemView.findViewById(R.id.textTitle);
            authorText = itemView.findViewById(R.id.textAuthor);
            yearText = itemView.findViewById(R.id.textYear);
            languageText = itemView.findViewById(R.id.textLanguage);
            publisherText = itemView.findViewById(R.id.textPublisher);
            editionText = itemView.findViewById(R.id.textEdition);
        }
    }
}