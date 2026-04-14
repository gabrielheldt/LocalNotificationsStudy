package com.example.localnotificationsstudy.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.SystemClock;

import com.example.localnotificationsstudy.model.NotificationScenario;

public class SchedulerHelper {
    private final Context context;
    private final AlarmManager alarmManager;

    public SchedulerHelper(Context context) {
        this.context = context.getApplicationContext();
        alarmManager = (AlarmManager) this.context.getSystemService(Context.ALARM_SERVICE);
    }

    public void schedule(NotificationScenario scenario, int seconds) {
        PendingIntent pendingIntent = PendingIntentFactory.scheduledNotification(context, scenario);
        long triggerAt = SystemClock.elapsedRealtime() + seconds * 1000L;
        alarmManager.set(AlarmManager.ELAPSED_REALTIME_WAKEUP, triggerAt, pendingIntent);
        NotificationDebugLog.add("Agendado em " + seconds + "s: id=" + scenario.id + " channelId=" + scenario.channelId + ". Para testar background, pressione Home agora.");
    }
}
