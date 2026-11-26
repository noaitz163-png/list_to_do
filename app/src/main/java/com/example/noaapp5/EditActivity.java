package com.example.noaapp5;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.Button;

public class EditActivity extends Activity {

    EditText edtName;
    EditText edtDescription;
    CheckBox chkCompleted;
    Button btnSave;

    int position = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_edit);

        edtName = findViewById(R.id.edtName);
        edtDescription = findViewById(R.id.edtDescription);
        chkCompleted = findViewById(R.id.chkCompleted);
        btnSave = findViewById(R.id.btnSave);

        Intent intent = getIntent();

        position = intent.getIntExtra("position", -1);

        // If editing an existing mission
        if (position != -1) {

            edtName.setText(intent.getStringExtra("name"));

            edtDescription.setText(
                    intent.getStringExtra("description"));

            chkCompleted.setChecked(
                    intent.getBooleanExtra("completed", false));
        }

        btnSave.setOnClickListener(v -> {

            String name = edtName.getText().toString().trim();

            String description =
                    edtDescription.getText().toString().trim();

            boolean completed = chkCompleted.isChecked();

            if (name.isEmpty()) {
                edtName.setError("Enter mission name");
                return;
            }

            Intent result = new Intent();

            result.putExtra("position", position);
            result.putExtra("name", name);
            result.putExtra("description", description);
            result.putExtra("completed", completed);

            setResult(Activity.RESULT_OK, result);

            finish();
        });
    }
}
