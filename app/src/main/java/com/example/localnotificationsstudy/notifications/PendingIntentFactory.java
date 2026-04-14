package com.example.localnotificationsstudy.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

import com.example.localnotificationsstudy.NotificationTargetActivity;
import com.example.localnotificationsstudy.ScenarioDetailActivity;
import com.example.localnotificationsstudy.model.NotificationScenario;

public final class PendingIntentFactory {
    public static final String EXTRA_SCENARIO_ID = "extra_scenario_id";
    public static final String EXTRA_SCENARIO_TITLE = "extra_scenario_title";
    public static final String EXTRA_ACTION_LABEL = "extra_action_label";
    public static final String ACTION_MARK_READ = "com.example.localnotificationsstudy.MARK_READ";
    public static final String ACTION_DISMISS = "com.example.localnotificationsstudy.DISMISS";
    public static final String ACTION_DELETE = "com.example.localnotificationsstudy.DELETE";
    public static final String ACTION_SCHEDULED_FIRE = "com.example.localnotificationsstudy.SCHEDULED_FIRE";

    private PendingIntentFactory() {
    }

    public static PendingIntent content(Context context, NotificationScenario scenario) {
        Intent intent = new Intent(context, NotificationTargetActivity.class);
        intent.putExtra(EXTRA_SCENARIO_ID, scenario.id);
        intent.putExtra(EXTRA_SCENARIO_TITLE, scenario.title);
        intent.setAction("content_" + scenario.id + "_" + System.currentTimeMillis());
        return PendingIntent.getActivity(context, scenario.id, intent, immutableUpdate());
    }

    public static PendingIntent details(Context context, NotificationScenario scenario) {
        Intent intent = new Intent(context, ScenarioDetailActivity.class);
        intent.putExtra(EXTRA_SCENARIO_ID, scenario.id);
        intent.setAction("details_" + scenario.id + "_" + System.currentTimeMillis());
        return PendingIntent.getActivity(context, scenario.id + 30000, intent, immutableUpdate());
    }

    public static PendingIntent fullScreen(Context context, NotificationScenario scenario) {
        Intent intent = new Intent(context, NotificationTargetActivity.class);
        intent.putExtra(EXTRA_SCENARIO_ID, scenario.id);
        intent.putExtra(EXTRA_SCENARIO_TITLE, scenario.title + " (full-screen)");
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        intent.setAction("full_screen_" + scenario.id + "_" + System.currentTimeMillis());
        return PendingIntent.getActivity(context, scenario.id + 40000, intent, immutableUpdate());
    }

    public static PendingIntent action(Context context, NotificationScenario scenario, String action, String label) {
        Intent intent = new Intent(context, NotificationActionReceiver.class);
        intent.setAction(action);
        intent.putExtra(EXTRA_SCENARIO_ID, scenario.id);
        intent.putExtra(EXTRA_SCENARIO_TITLE, scenario.title);
        intent.putExtra(EXTRA_ACTION_LABEL, label);
        return PendingIntent.getBroadcast(context, scenario.id + Math.abs(action.hashCode()), intent, immutableUpdate());
    }

    public static PendingIntent delete(Context context, NotificationScenario scenario) {
        Intent intent = new Intent(context, NotificationActionReceiver.class);
        intent.setAction(ACTION_DELETE);
        intent.putExtra(EXTRA_SCENARIO_ID, scenario.id);
        intent.putExtra(EXTRA_SCENARIO_TITLE, scenario.title);
        return PendingIntent.getBroadcast(context, scenario.id + 50000, intent, immutableUpdate());
    }

    public static PendingIntent scheduledNotification(Context context, NotificationScenario scenario) {
        Intent intent = new Intent(context, ScheduledNotificationReceiver.class);
        intent.setAction(ACTION_SCHEDULED_FIRE);
        intent.putExtra(EXTRA_SCENARIO_ID, scenario.id);
        return PendingIntent.getBroadcast(context, scenario.id + 60000, intent, immutableUpdate());
    }

    private static int immutableUpdate() {
        return PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
    }
}
