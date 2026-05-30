package com.example.noteflow;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.FileOutputStream;
import java.io.IOException;

public class EditNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);

        EditText editTextNoteContent = findViewById(R.id.editTextNoteContent);
        Button buttonSaveNote = findViewById(R.id.buttonSaveNote);
        Button buttonStartService = findViewById(R.id.buttonStartService);

        // Salvataggio su file interno (Requisito 3.5)
        buttonSaveNote.setOnClickListener(v -> {
            String text = editTextNoteContent.getText().toString();
            String filename = "nota_locale.txt";

            try (FileOutputStream fos = openFileOutput(filename, Context.MODE_PRIVATE)) {
                fos.write(text.getBytes());
                Toast.makeText(this, "Salva in Internal Storage completato!", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // Avvio del Service con controllo permessi per Android 13+ (Requisito 3.2 e 3.3)
        buttonStartService.setOnClickListener(v -> {
            // Controllo specifico per Android 13 o superiore (API 33+)
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {

                    // Richiede il permesso all'utente a runtime
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
                    return; // Ferma l'esecuzione temporaneamente fino alla risposta dell'utente
                }
            }

            // Se il permesso è già concesso (o la versione di Android è precedente), avvia il Service
            Intent serviceIntent = new Intent(EditNoteActivity.this, NoteReminderService.class);
            startService(serviceIntent);
            Toast.makeText(this, "Service avviato!", Toast.LENGTH_SHORT).show();
        });
    }
}