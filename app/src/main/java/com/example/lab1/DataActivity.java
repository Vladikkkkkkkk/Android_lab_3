package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DataActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listView;
    private TextView textEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data);

        listView = findViewById(R.id.listViewData);
        textEmpty = findViewById(R.id.textEmpty);
        Button buttonBack = findViewById(R.id.buttonBack);
        Button buttonClear = findViewById(R.id.buttonClear);

        dbHelper = new DatabaseHelper(this);

        loadData();

        buttonBack.setOnClickListener(v -> finish());

        buttonClear.setOnClickListener(v -> {
            dbHelper.clearData();
            Toast.makeText(this, "Сховище успішно очищено!", Toast.LENGTH_SHORT).show();
            loadData();
        });
    }

    private void loadData() {
        ArrayList<String> dataList = dbHelper.getAllData();
        if (dataList.isEmpty()) {
            textEmpty.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            textEmpty.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
            listView.setAdapter(adapter);
        }
    }
}