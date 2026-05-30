package com.example.noteflow;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;

public class NoteReminderService extends Service {
    private static final String CHANNEL_ID = "NoteFlow_Channel_ID";

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        createNotificationChannel();

        // PendingIntent per riaprire la MainActivity cliccando sulla notifica (Requisito 3.3)
        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this, 0, notificationIntent, PendingIntent.FLAG_IMMUTABLE
        );

        // Costruzione Notifica
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("NoteFlow Reminder")
                .setContentText("Ricordati di scrivere le tue note importanti oggi!")
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        NotificationManager manager = getSystemService(NotificationManager.class);
        if (manager != null) {
            manager.notify(101, builder.build());
        }

        return START_NOT_STICKY;
    }

    private void createNotificationChannel() {
        // Inizializzazione corretta del canale (richiesto da Android 8+)
        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Canale Promemoria Note",
                NotificationManager.IMPORTANCE_DEFAULT
        );

        NotificationManager manager = getSystemService(NotificationManager.class);
        if (manager != null) {
            manager.createNotificationChannel(channel);
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}