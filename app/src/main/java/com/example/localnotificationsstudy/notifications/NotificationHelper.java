package com.example.localnotificationsstudy.notifications;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import com.example.localnotificationsstudy.model.NotificationScenario;
import com.example.localnotificationsstudy.model.ScenarioType;

public class NotificationHelper {
    private static final int GROUP_CHILD_BASE = 22000;
    private static final int UPDATE_FIXED_ID = 24000;

    private final Context context;
    private final NotificationFactory factory;
    private final NotificationManagerCompat notificationManager;
    private final Handler handler = new Handler(Looper.getMainLooper());

    public NotificationHelper(Context context) {
        this.context = context.getApplicationContext();
        factory = new NotificationFactory(this.context);
        notificationManager = NotificationManagerCompat.from(this.context);
    }

    public void show(NotificationScenario scenario) {
        if (!canNotify()) {
            NotificationDebugLog.add("Bloqueado: notificacoes sem permissao/habilitacao para id=" + scenario.id);
            return;
        }

        switch (scenario.type) {
            case PROGRESS_DETERMINATE:
                showDeterminateProgress(scenario);
                return;
            case PROGRESS_INDETERMINATE:
                showIndeterminateProgress(scenario);
                return;
            case UPDATABLE:
                showUpdatable(scenario);
                return;
            case GROUPED:
                showGrouped(scenario);
                return;
            case UPDATE_EXISTING_POPUP:
                showPopupThenUpdate(scenario);
                return;
            default:
                notify(scenario.id, factory.build(scenario).build(), scenario, "show");
                return;
        }
    }

    public void cancel(int id) {
        notificationManager.cancel(id);
        NotificationDebugLog.add("Cancelada notificacao id=" + id);
    }

    public void cancelScenario(NotificationScenario scenario) {
        if (scenario.type == ScenarioType.UPDATABLE) {
            cancel(UPDATE_FIXED_ID);
            return;
        }
        if (scenario.type == ScenarioType.GROUPED) {
            for (int i = 1; i <= 3; i++) {
                notificationManager.cancel(GROUP_CHILD_BASE + i);
            }
            notificationManager.cancel(scenario.id);
            NotificationDebugLog.add("Cancelado grupo: summaryId=" + scenario.id + " filhos=" + GROUP_CHILD_BASE + "...");
            return;
        }
        cancel(scenario.id);
    }

    public void cancelAll() {
        notificationManager.cancelAll();
        NotificationDebugLog.add("Todas as notificacoes foram canceladas.");
    }

    private void showDeterminateProgress(NotificationScenario scenario) {
        int[] steps = new int[]{0, 25, 50, 75, 100};
        for (int i = 0; i < steps.length; i++) {
            int progress = steps[i];
            boolean finished = progress == 100;
            handler.postDelayed(() -> notify(scenario.id, factory.progress(scenario, progress, false, finished).build(), scenario, "progress=" + progress), i * 900L);
        }
    }

    private void showIndeterminateProgress(NotificationScenario scenario) {
        notify(scenario.id, factory.progress(scenario, 0, true, false).build(), scenario, "progress=indeterminate");
        handler.postDelayed(() -> notify(scenario.id, factory.progress(scenario, 100, false, true).build(), scenario, "progress=finished"), 4500L);
    }

    private void showUpdatable(NotificationScenario scenario) {
        int count = context.getSharedPreferences("notifications_lab", Context.MODE_PRIVATE)
                .getInt("updatable_count", 0) + 1;
        context.getSharedPreferences("notifications_lab", Context.MODE_PRIVATE)
                .edit()
                .putInt("updatable_count", count)
                .apply();

        NotificationCompat.Builder builder = factory.build(scenario)
                .setContentTitle("Atualizavel #" + count)
                .setContentText("Mesmo ID=" + UPDATE_FIXED_ID + ". Dispare novamente para atualizar.")
                .setOnlyAlertOnce(false);
        notify(UPDATE_FIXED_ID, builder.build(), scenario, "update fixedId=" + UPDATE_FIXED_ID + " count=" + count);
    }

    private void showGrouped(NotificationScenario scenario) {
        for (int i = 1; i <= 3; i++) {
            notify(GROUP_CHILD_BASE + i, factory.groupedChild(scenario, i).build(), scenario, "group child=" + i);
        }
        notify(scenario.id, factory.groupedSummary(scenario).build(), scenario, "group summary");
    }

    private void showPopupThenUpdate(NotificationScenario scenario) {
        notify(scenario.id, factory.build(scenario)
                .setContentTitle("Primeiro disparo HIGH")
                .setContentText("Aguarde a atualizacao do mesmo ID em 3s.")
                .build(), scenario, "popup initial");

        handler.postDelayed(() -> notify(scenario.id, factory.build(scenario)
                .setContentTitle("Atualizacao do mesmo ID")
                .setContentText("Observe se a atualizacao gerou novo heads-up ou apenas mudou a bandeja.")
                .setOnlyAlertOnce(false)
                .build(), scenario, "popup updated sameId"), 3000L);
    }

    private boolean canNotify() {
        if (!notificationManager.areNotificationsEnabled()) {
            return false;
        }
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU
                || ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED;
    }

    @SuppressLint("MissingPermission")
    private void notify(int notificationId, android.app.Notification notification, NotificationScenario scenario, String event) {
        notificationManager.notify(notificationId, notification);
        NotificationDebugLog.add(event
                + " | notificationId=" + notificationId
                + " | scenarioId=" + scenario.id
                + " | channelId=" + scenario.channelId
                + " | category=" + scenario.category
                + " | priority=" + NotificationScenario.priorityToLabel(scenario.priority)
                + " | sound=" + scenario.sound
                + " | vibrate=" + scenario.vibrate
                + " | autoCancel=" + scenario.autoCancel
                + " | ongoing=" + scenario.ongoing);
    }
}
