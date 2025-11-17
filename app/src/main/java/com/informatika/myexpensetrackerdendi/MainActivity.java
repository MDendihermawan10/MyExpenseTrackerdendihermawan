package com.informatika.myexpensetrackerdendi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recycler;
    TextView txtTotal;
    FloatingActionButton fab;

    ArrayList<ExpenseModel> list;
    ExpenseAdapter adapter;

    @Override
    protected void onResume() {
        super.onResume();
        loadList();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recycler = findViewById(R.id.recyclerExpenses);
        txtTotal = findViewById(R.id.txtTotalExpense);
        fab = findViewById(R.id.fabAdd);

        recycler.setLayoutManager(new LinearLayoutManager(this));

        fab.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddExpenseActivity.class));
        });

        loadList();
    }

    private void loadList() {
        list = ExpenseStorage.loadData(this);
        adapter = new ExpenseAdapter(this, list);
        recycler.setAdapter(adapter);

        int total = 0;
        for (ExpenseModel e : list) {
            total += e.getAmount();
        }
        txtTotal.setText("Total: Rp " + total);
    }
}
