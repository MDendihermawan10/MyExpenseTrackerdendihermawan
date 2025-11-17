package com.informatika.myexpensetrackerdendi;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import java.util.ArrayList;

public class AddExpenseActivity extends AppCompatActivity {

    EditText txtName, txtAmount, txtDate;
    Spinner spCategory;
    Button btnSave, btnDelete;

    ArrayList<ExpenseModel> list;
    int editIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        txtName = findViewById(R.id.edtName);
        txtAmount = findViewById(R.id.edtAmount);
        txtDate = findViewById(R.id.edtDate);
        spCategory = findViewById(R.id.spCategory);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        String[] cat = {"Makanan", "Transportasi", "Hiburan", "Belanja", "Lainnya"};
        spCategory.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, cat));

        list = ExpenseStorage.loadData(this);

        // cek apakah EDIT
        editIndex = getIntent().getIntExtra("edit_index", -1);

        if (editIndex >= 0) {
            ExpenseModel e = list.get(editIndex);
            txtName.setText(e.getName());
            txtAmount.setText(String.valueOf(e.getAmount()));
            txtDate.setText(e.getDate());

            int pos = java.util.Arrays.asList(cat).indexOf(e.getCategory());
            spCategory.setSelection(pos);
        } else {
            btnDelete.setEnabled(false);
        }

        btnSave.setOnClickListener(v -> saveData());
        btnDelete.setOnClickListener(v -> deleteData());
    }

    private void saveData() {
        String name = txtName.getText().toString();
        int amount = Integer.parseInt(txtAmount.getText().toString());
        String category = spCategory.getSelectedItem().toString();
        String date = txtDate.getText().toString();

        if (editIndex >= 0) {
            list.get(editIndex).setName(name);
            list.get(editIndex).setAmount(amount);
            list.get(editIndex).setCategory(category);
            list.get(editIndex).setDate(date);
        } else {
            list.add(new ExpenseModel(name, amount, category, date));
        }

        ExpenseStorage.saveData(this, list);
        finish();
    }

    private void deleteData() {
        list.remove(editIndex);
        ExpenseStorage.saveData(this, list);
        finish();
    }
}

