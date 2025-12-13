package com.example.myrecyclerviewcardview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AnimalAdapter adapter;
    List<Animal> animalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        animalList = new ArrayList<>();

        // ic_launcher_background - ot raktam, hogy ne toltsem meg ezt a projektet is kepekkel

        animalList.add(new Animal("Macska", "Házi kedvenc, szeret dorombolni.", "12-18 év", R.drawable.ic_launcher_background));
        animalList.add(new Animal("Kutya", "Az ember legjobb barátja.", "10-13 év", R.drawable.ic_launcher_background));
        animalList.add(new Animal("Oroszlán", "Afrikai ragadozó, falkában él.", "10-14 év", R.drawable.ic_launcher_background));
        animalList.add(new Animal("Elefánt", "A legnagyobb szárazföldi emlős.", "60-70 év", R.drawable.ic_launcher_background));
        animalList.add(new Animal("Teknős", "Lassú, de nagyon sokáig él.", "80-150 év", R.drawable.ic_launcher_background));

        adapter = new AnimalAdapter(this, animalList, new AnimalAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Animal animal) {
                Toast.makeText(MainActivity.this, "Kiválasztva: " + animal.getName(), Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);
    }
}