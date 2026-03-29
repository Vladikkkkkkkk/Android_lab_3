package com.example.lab1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {

    private InputFragment inputFragment;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        if (savedInstanceState == null) {
            inputFragment = new InputFragment();
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.container_input, inputFragment, "INPUT_FRAGMENT")
                    .commit();
        } else {
            inputFragment = (InputFragment) getSupportFragmentManager().findFragmentByTag("INPUT_FRAGMENT");
        }
    }

    @Override
    public void onDataSent(String type, String brand) {
        // Зберігаємо в БД
        boolean isInserted = dbHelper.insertData(type, brand);

        if (isInserted) {
            Toast.makeText(this, "Дані успішно збережено у сховище!", Toast.LENGTH_SHORT).show();
            // Очищаємо форму після успішного запису
            if (inputFragment != null) {
                inputFragment.clearForm();
            }
        } else {
            Toast.makeText(this, "Помилка при збереженні даних!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onOpenClicked() {
        Intent intent = new Intent(this, DataActivity.class);
        startActivity(intent);
    }
}