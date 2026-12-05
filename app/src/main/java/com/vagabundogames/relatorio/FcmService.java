package com.vagabundogames.relatorio;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class FcmService extends FirebaseMessagingService {
    @Override
    public void onNewToken(String token) {
        MainActivity.saveToken(this, token);
        if (MainActivity.live != null) MainActivity.live.pushToken(token);
    }

    @Override
    public void onMessageReceived(RemoteMessage msg) {
        // Com o app aberto o Android não mostra a notificação sozinho: mostramos aqui.
        RemoteMessage.Notification n = msg.getNotification();
        if (n == null) return;
        Intent i = new Intent(this, MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        int fl = Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_IMMUTABLE : 0;
        PendingIntent pi = PendingIntent.getActivity(this, 0, i, fl);
        NotificationCompat.Builder b = new NotificationCompat.Builder(this, "relatorio")
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(n.getTitle())
                .setContentText(n.getBody())
                .setAutoCancel(true)
                .setContentIntent(pi);
        try { ((NotificationManager) getSystemService(NOTIFICATION_SERVICE)).notify((int) (System.currentTimeMillis() & 0xfffffff), b.build()); } catch (Exception e) { }
    }
}
