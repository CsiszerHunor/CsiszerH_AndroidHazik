package com.example.currencylist;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);
        ArrayList<CurrencyItem> currencyList = new ArrayList<>();

        currencyList.add(new CurrencyItem(R.drawable.flag_eu, "EUR", "Euro", "4,4100", "4,5500"));
        currencyList.add(new CurrencyItem(R.drawable.flag_us, "USD", "Dolar american", "3,9750", "4,1450"));
        currencyList.add(new CurrencyItem(R.drawable.flag_gb, "GBP", "Lira sterlina", "6,1250", "6,3550"));
        currencyList.add(new CurrencyItem(R.drawable.flag_au, "AUD", "Dolar australian", "2,9600", "3,0600"));
        currencyList.add(new CurrencyItem(R.drawable.flag_ca, "CAD", "Dolar canadian", "3,0950", "3,2650"));
        currencyList.add(new CurrencyItem(R.drawable.flag_ch, "CHF", "Franc elvetian", "4,2300", "4,3300"));
        currencyList.add(new CurrencyItem(R.drawable.flag_dk, "DKK", "Coroana daneza", "0,5850", "0,6150"));
        currencyList.add(new CurrencyItem(R.drawable.flag_hu, "HUF", "Forint maghiar", "0,0136", "0,0146"));

        CurrencyAdapter adapter = new CurrencyAdapter(this, currencyList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                CurrencyItem selectedItem = currencyList.get(position);

                String message = "Pénznem: " + selectedItem.getCode() +
                        "\nVételi ár: " + selectedItem.getBuyPrice();

                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }
}