package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtNote;
    Button btnSave;
    ListView listViewNotes;

    DatabaseHandler db;
    ArrayList<String> notes;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNote = findViewById(R.id.edtNote);
        btnSave = findViewById(R.id.btnSave);
        listViewNotes = findViewById(R.id.listViewNotes);

        db = new DatabaseHandler(this);

        loadNotes();

        btnSave.setOnClickListener(v -> {
            String content = edtNote.getText().toString().trim();
            if (content.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập ghi chú", Toast.LENGTH_SHORT).show();
                return;
            }

            db.addNote(content);
            edtNote.setText("");
            loadNotes();
        });

        // Xóa khi nhấn giữ
        listViewNotes.setOnItemLongClickListener((parent, view, position, id) -> {
            db.deleteNote(notes.get(position));
            loadNotes();
            Toast.makeText(this, "Đã xóa", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void loadNotes() {
        notes = db.getAllNotes();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, notes);
        listViewNotes.setAdapter(adapter);
    }
}
