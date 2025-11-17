package com.informatika.myexpensetrackerdendi;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    Context context;
    ArrayList<ExpenseModel> list;

    public ExpenseAdapter(Context context, ArrayList<ExpenseModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ExpenseModel e = list.get(position);

        holder.name.setText(e.getName());
        holder.amount.setText("Rp " + e.getAmount());
        holder.category.setText(e.getCategory());
        holder.date.setText(e.getDate());

        // KLIK ITEM (opsional)
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, AddExpenseActivity.class);
            i.putExtra("edit_index", position);
            context.startActivity(i);
        });

        // KLIK TOMBOL EDIT
        holder.btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(context, AddExpenseActivity.class);
            i.putExtra("edit_index", position);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, amount, category, date;
        ImageButton btnEdit;

        public ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.txtName);
            amount = v.findViewById(R.id.txtAmount);
            category = v.findViewById(R.id.txtCategory);
            date = v.findViewById(R.id.txtDate);

            // INISIALISASI TOMBOL EDIT
            btnEdit = v.findViewById(R.id.btnEdit);
        }
    }
}
