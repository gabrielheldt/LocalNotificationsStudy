package com.example.localnotificationsstudy.notifications;

import androidx.core.app.NotificationCompat;

import com.example.localnotificationsstudy.model.NotificationScenario;

public class NotificationFactory {
    private final android.content.Context context;

    public NotificationFactory(android.content.Context context) {
        this.context = context.getApplicationContext();
    }

    public NotificationCompat.Builder build(NotificationScenario scenario) {
        return NotificationRecipes.build(context, scenario);
    }

    public NotificationCompat.Builder progress(NotificationScenario scenario, int progress, boolean indeterminate, boolean finished) {
        return NotificationRecipes.progress(context, scenario, progress, indeterminate, finished);
    }

    public NotificationCompat.Builder groupedChild(NotificationScenario scenario, int index) {
        return NotificationRecipes.groupedChild(context, scenario, index);
    }

    public NotificationCompat.Builder groupedSummary(NotificationScenario scenario) {
        return NotificationRecipes.groupedSummary(context, scenario);
    }
}
