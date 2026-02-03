package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    Button deleteCityBtn, confirmBtn;
    EditText cityInput;

    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        cityInput = findViewById(R.id.et_city);
        cityList = findViewById(R.id.city_list);
        confirmBtn = findViewById(R.id.btn_confirm);
        deleteCityBtn = findViewById(R.id.btn_delete);

        String[] cities = {"Edmonton", "Vancouver", "Moscow", "Sydney","Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        //used gpt to debug this as it kept on giving errors
        cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        cityList.setAdapter(cityAdapter);

        cityList.setOnItemClickListener((parent, view, position, id) -> {selectedIndex = position;});

        confirmBtn.setOnClickListener(v -> {
            String newCity = cityInput.getText().toString().trim();

            if (newCity.isEmpty()) {
                Toast.makeText(this, "Enter a city name", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.add(newCity);
            cityAdapter.notifyDataSetChanged();
            cityInput.setText("");
        });

        deleteCityBtn.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Select a city first", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selectedIndex);
            cityAdapter.notifyDataSetChanged();
            selectedIndex = -1;
        });
    }
}
