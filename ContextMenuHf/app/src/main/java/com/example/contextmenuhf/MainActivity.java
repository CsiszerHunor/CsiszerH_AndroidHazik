package com.example.contextmenuhf;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {

    ArrayList<SimpleItem> listItems;
    ColorAdapter adapter;
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        listItems = new ArrayList<>();

        listItems.add(new SimpleItem("Körte"));
        listItems.add(new SimpleItem("Alma"));
        listItems.add(new SimpleItem("Szilva"));
        listItems.add(new SimpleItem("Banán"));
        listItems.add(new SimpleItem("Dinnye"));

        adapter = new ColorAdapter(this, listItems);
        listView.setAdapter(adapter);

        registerForContextMenu(listView);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.opt_sort) {
            Collections.sort(listItems, new Comparator<SimpleItem>() {
                @Override
                public int compare(SimpleItem o1, SimpleItem o2) {
                    return o1.getText().compareTo(o2.getText());
                }
            });
            adapter.notifyDataSetChanged();
            return true;
        } else if (id == R.id.opt_delete) {
            // Lista törlése
            listItems.clear();
            adapter.notifyDataSetChanged();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position = info.position;
        SimpleItem selectedItem = listItems.get(position);

        int id = item.getItemId();

        if (id == R.id.ctx_red) {
            selectedItem.setColor(Color.RED);
        } else if (id == R.id.ctx_green) {
            selectedItem.setColor(Color.GREEN);
        } else if (id == R.id.ctx_yellow) {
            selectedItem.setColor(Color.parseColor("#FFD700"));
        } else {
            return super.onContextItemSelected(item);
        }

        adapter.notifyDataSetChanged();
        return true;
    }
}