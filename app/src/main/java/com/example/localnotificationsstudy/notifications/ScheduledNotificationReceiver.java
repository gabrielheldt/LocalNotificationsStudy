package com.example.localnotificationsstudy.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.example.localnotificationsstudy.model.NotificationScenario;
import com.example.localnotificationsstudy.model.ScenarioRepository;

public class ScheduledNotificationReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        int scenarioId = intent.getIntExtra(PendingIntentFactory.EXTRA_SCENARIO_ID, 1001);
        NotificationScenario scenario = ScenarioRepository.findById(scenarioId);
        new NotificationChannelManager(context).createOrUpdateChannels();
        new NotificationHelper(context).show(scenario);
    }
}
