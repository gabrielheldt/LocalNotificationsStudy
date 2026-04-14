package com.example.localnotificationsstudy.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.core.app.NotificationManagerCompat;

public class NotificationActionReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        int scenarioId = intent.getIntExtra(PendingIntentFactory.EXTRA_SCENARIO_ID, -1);
        String title = intent.getStringExtra(PendingIntentFactory.EXTRA_SCENARIO_TITLE);
        String label = intent.getStringExtra(PendingIntentFactory.EXTRA_ACTION_LABEL);
        String action = intent.getAction();

        if (PendingIntentFactory.ACTION_DISMISS.equals(action) && scenarioId > 0) {
            NotificationManagerCompat.from(context).cancel(scenarioId);
        }
        NotificationDebugLog.add("Action recebida: id=" + scenarioId + " title=" + title + " action=" + action + " label=" + label);
    }
}
