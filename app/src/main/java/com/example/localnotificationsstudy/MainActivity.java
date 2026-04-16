package com.example.localnotificationsstudy;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.localnotificationsstudy.model.NotificationScenario;
import com.example.localnotificationsstudy.model.ScenarioRepository;
import com.example.localnotificationsstudy.notifications.NotificationChannelManager;
import com.example.localnotificationsstudy.notifications.NotificationDebugLog;
import com.example.localnotificationsstudy.notifications.NotificationHelper;
import com.example.localnotificationsstudy.notifications.PermissionHelper;
import com.example.localnotificationsstudy.notifications.SchedulerHelper;
import com.example.localnotificationsstudy.ui.NotificationScenarioAdapter;

import java.util.List;

public class MainActivity extends AppCompatActivity implements NotificationScenarioAdapter.Listener {
    private static final int SCHEDULE_DELAY_SECONDS = 8;

    private NotificationScenarioAdapter adapter;
    private NotificationChannelManager channelManager;
    private NotificationHelper notificationHelper;
    private SchedulerHelper schedulerHelper;
    private List<NotificationScenario> allScenarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        channelManager = new NotificationChannelManager(this);
        notificationHelper = new NotificationHelper(this);
        schedulerHelper = new SchedulerHelper(this);
        allScenarios = ScenarioRepository.all();

        channelManager.createOrUpdateChannels();
        setupRecycler();
        requestNotificationPermissionIfNeeded();
        adapter.submitList(allScenarios);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PermissionHelper.REQUEST_POST_NOTIFICATIONS) {
            NotificationDebugLog.add("Resultado da permissao POST_NOTIFICATIONS recebido.");
        }
    }

    @Override
    public void onFire(NotificationScenario scenario) {
        notificationHelper.show(scenario);
    }

    @Override
    public void onSchedule(NotificationScenario scenario) {
        schedulerHelper.schedule(scenario, SCHEDULE_DELAY_SECONDS);
    }

    @Override
    public void onDetails(NotificationScenario scenario) {
        Intent intent = new Intent(this, ScenarioDetailActivity.class);
        intent.putExtra("extra_scenario_id", scenario.id);
        startActivity(intent);
    }

    @Override
    public void onChannel(NotificationScenario scenario) {
        channelManager.openChannelSettings(this, scenario.channelId);
    }

    @Override
    public void onCancel(NotificationScenario scenario) {
        notificationHelper.cancelScenario(scenario);
    }

    private void setupRecycler() {
        RecyclerView recyclerView = findViewById(R.id.scenarioRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificationScenarioAdapter(this);
        recyclerView.setAdapter(adapter);
    }

    private void requestNotificationPermissionIfNeeded() {
        if (PermissionHelper.needsRuntimePermission(this)) {
            PermissionHelper.requestPostNotifications(this);
        }
    }
}
