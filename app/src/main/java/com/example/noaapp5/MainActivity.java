package com.example.noaapp5;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.Button;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView lstMissions;
    Button btnAdd;

    ArrayList<Mission> missions;
    MissionAdapter adapter;

    static final int EDIT_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Find views
        lstMissions = findViewById(R.id.lstMissions);
        btnAdd = findViewById(R.id.btnAdd);

        // Create missions list
        missions = new ArrayList<>();

        // Sample missions
        missions.add(new Mission(
                "Study Java",
                "Learn Android programming",
                true));

        missions.add(new Mission(
                "Exercise",
                "Go to the gym",
                false));

        missions.add(new Mission(
                "Read a book",
                "Read 20 pages",
                false));

        // Create adapter
        adapter = new MissionAdapter(this, missions);

        lstMissions.setAdapter(adapter);

        // Add button - Open EditActivity
        btnAdd.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    EditActivity.class);

            startActivityForResult(intent, EDIT_REQUEST);
        });

        // Short click - Edit mission
        lstMissions.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Mission mission = missions.get(position);

                    Intent intent = new Intent(
                            MainActivity.this,
                            EditActivity.class);

                    intent.putExtra("position", position);
                    intent.putExtra("name", mission.getName());
                    intent.putExtra("description",
                            mission.getDescription());
                    intent.putExtra("completed",
                            mission.isCompleted());

                    startActivityForResult(intent, EDIT_REQUEST);
                });

        // Long click - Delete mission
        lstMissions.setOnItemLongClickListener(
                (parent, view, position, id) -> {

                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Delete Mission")
                            .setMessage(
                                    "Are you sure you want to delete this mission?")
                            .setPositiveButton("Yes", (dialog, which) -> {

                                missions.remove(position);

                                adapter.notifyDataSetChanged();

                                Toast.makeText(
                                        MainActivity.this,
                                        "Mission deleted",
                                        Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton("No", null)
                            .show();

                    return true;
                });
    }

    // Create menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main_menu, menu);

        return true;
    }

    // Menu click
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menuAdd) {

            Intent intent = new Intent(
                    MainActivity.this,
                    EditActivity.class);

            startActivityForResult(intent, EDIT_REQUEST);

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Receive result from EditActivity
    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == EDIT_REQUEST &&
                resultCode == Activity.RESULT_OK &&
                data != null) {

            int position = data.getIntExtra("position", -1);

            String name = data.getStringExtra("name");

            String description =
                    data.getStringExtra("description");

            boolean completed =
                    data.getBooleanExtra("completed", false);

            if (position == -1) {

                // Add new mission
                missions.add(new Mission(
                        name,
                        description,
                        completed));

            } else {

                // Edit existing mission
                Mission mission = missions.get(position);

                mission.setName(name);
                mission.setDescription(description);
                mission.setCompleted(completed);
            }

            adapter.notifyDataSetChanged();
        }
    }
}

