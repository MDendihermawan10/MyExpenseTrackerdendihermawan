package com.informatika.myexpensetrackerdendi;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class ExpenseStorage {
    private static final String PREF = "expense_data";
    private static final String KEY = "expense_list";

    public static void saveData(Context context, ArrayList<ExpenseModel> list) {
        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        Gson gson = new Gson();
        String json = gson.toJson(list);
        editor.putString(KEY, json);
        editor.apply();
    }

    public static ArrayList<ExpenseModel> loadData(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sp.getString(KEY, null);

        Type type = new TypeToken<ArrayList<ExpenseModel>>() {}.getType();
        ArrayList<ExpenseModel> list = gson.fromJson(json, type);

        if (list == null)
            list = new ArrayList<>();

        return list;
    }
}

