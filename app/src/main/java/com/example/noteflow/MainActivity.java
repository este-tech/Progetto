package com.example.noteflow;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textViewWelcome = findViewById(R.id.textViewWelcome);
        Button buttonNewNote = findViewById(R.id.buttonNewNote);
        Button buttonSearchWeb = findViewById(R.id.buttonSearchWeb);
        Button buttonShareApp = findViewById(R.id.buttonShareApp);

        // Recupero stringa passata da Activity precedente
        String user = getIntent().getStringExtra("USER_NAME");
        if (user != null) {
            textViewWelcome.setText("Ciao, " + user + "!");
        }

        // Navigazione verso EditNoteActivity
        buttonNewNote.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditNoteActivity.class);
            startActivity(intent);
        });

        // Intent Implicito 1: Apertura Browser (Requisito 3.4)
        buttonSearchWeb.setOnClickListener(v -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
            startActivity(browserIntent);
        });

        // Intent Implicito 2: Condivisione Testo (Requisito 3.4)
        buttonShareApp.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Sto usando NoteFlow per gestire le mie note! Scaricala anche tu.");
            startActivity(Intent.createChooser(shareIntent, "Condividi via:"));
        });
    }
}