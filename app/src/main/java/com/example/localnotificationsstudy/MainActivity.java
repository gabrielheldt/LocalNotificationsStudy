package com.example.localnotificationsstudy;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.localnotificationsstudy.model.NotificationScenario;
import com.example.localnotificationsstudy.model.ScenarioGroup;
import com.example.localnotificationsstudy.model.ScenarioRepository;
import com.example.localnotificationsstudy.notifications.NotificationChannelManager;
import com.example.localnotificationsstudy.notifications.NotificationDebugLog;
import com.example.localnotificationsstudy.notifications.NotificationHelper;
import com.example.localnotificationsstudy.notifications.PermissionHelper;
import com.example.localnotificationsstudy.notifications.SchedulerHelper;
import com.example.localnotificationsstudy.ui.NotificationScenarioAdapter;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements NotificationScenarioAdapter.Listener {
    private static final int SCHEDULE_DELAY_SECONDS = 8;

    private TextView permissionStatusText;
    private TextView channelStatusText;
    private TextView logText;
    private NotificationScenarioAdapter adapter;
    private NotificationChannelManager channelManager;
    private NotificationHelper notificationHelper;
    private SchedulerHelper schedulerHelper;
    private List<NotificationScenario> allScenarios;
    private ScenarioGroup selectedGroup = ScenarioGroup.ALL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        channelManager = new NotificationChannelManager(this);
        notificationHelper = new NotificationHelper(this);
        schedulerHelper = new SchedulerHelper(this);
        allScenarios = ScenarioRepository.all();

        bindViews();
        channelManager.createOrUpdateChannels();
        setupFilters();
        setupRecycler();
        setupGlobalActions();
        renderPermissionStatus();
        renderChannels();
        applyFilter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        renderPermissionStatus();
        renderChannels();
        NotificationDebugLog.setListener(text -> runOnUiThread(() -> logText.setText(text)));
    }

    @Override
    protected void onPause() {
        super.onPause();
        NotificationDebugLog.setListener(null);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PermissionHelper.REQUEST_POST_NOTIFICATIONS) {
            renderPermissionStatus();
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

    private void bindViews() {
        permissionStatusText = findViewById(R.id.permissionStatusText);
        channelStatusText = findViewById(R.id.channelStatusText);
        logText = findViewById(R.id.logText);
    }

    private void setupRecycler() {
        RecyclerView recyclerView = findViewById(R.id.scenarioRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificationScenarioAdapter(this);
        recyclerView.setAdapter(adapter);
    }

    private void setupFilters() {
        LinearLayout filterContainer = findViewById(R.id.filterContainer);
        filterContainer.removeAllViews();
        for (ScenarioGroup group : ScenarioGroup.values()) {
            MaterialButton button = new MaterialButton(this);
            button.setText(group.label);
            button.setCheckable(true);
            button.setChecked(group == selectedGroup);
            button.setMinHeight(0);
            button.setMinimumHeight(0);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 8, 0);
            button.setLayoutParams(params);
            button.setOnClickListener(v -> {
                selectedGroup = group;
                setupFilters();
                applyFilter();
            });
            filterContainer.addView(button);
        }
    }

    private void setupGlobalActions() {
        findViewById(R.id.requestPermissionButton).setOnClickListener(v -> {
            if (PermissionHelper.needsRuntimePermission(this)) {
                PermissionHelper.requestPostNotifications(this);
            } else {
                channelManager.openAppNotificationSettings(this);
            }
        });
        findViewById(R.id.recreateChannelsButton).setOnClickListener(v -> {
            channelManager.createOrUpdateChannels();
            renderChannels();
        });
        findViewById(R.id.openSettingsButton).setOnClickListener(v -> channelManager.openAppNotificationSettings(this));
        findViewById(R.id.studyGuideButton).setOnClickListener(v -> startActivity(new Intent(this, StudyGuideActivity.class)));
        findViewById(R.id.cancelAllButton).setOnClickListener(v -> notificationHelper.cancelAll());
    }

    private void applyFilter() {
        List<NotificationScenario> filtered = new ArrayList<>();
        for (NotificationScenario scenario : allScenarios) {
            if (scenario.matches(selectedGroup)) {
                filtered.add(scenario);
            }
        }
        adapter.submitList(filtered);
    }

    private void renderPermissionStatus() {
        boolean granted = PermissionHelper.hasNotificationPermission(this);
        String api = "Android API " + Build.VERSION.SDK_INT;
        String runtime = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                ? "POST_NOTIFICATIONS=" + (granted ? "concedida" : "negada/pendente")
                : "sem runtime permission POST_NOTIFICATIONS";
        permissionStatusText.setText(api + " | " + runtime + " | notificacoes app=" + (granted ? "habilitadas" : "bloqueadas"));
    }

    private void renderChannels() {
        channelStatusText.setText(channelManager.describeChannels());
    }
}
