package com.example.localnotificationsstudy.notifications;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

import java.util.ArrayList;
import java.util.List;

public class NotificationChannelManager {
    public static final String BASIC_DEFAULT = "basic_default";
    public static final String BASIC_HIGH = "basic_high";
    public static final String POPUP_HIGH = "popup_high";
    public static final String SILENT_LOW = "silent_low";
    public static final String ALARM_HIGH = "alarm_high";
    public static final String MESSAGE_HIGH = "message_high";
    public static final String ONGOING_LOW = "ongoing_low";
    public static final String GROUPED_DEFAULT = "grouped_default";

    private static final String GROUP_BASIC = "group_basic";
    private static final String GROUP_POPUP = "group_popup";
    private static final String GROUP_BEHAVIOR = "group_behavior";

    private final Context context;
    private final NotificationManager notificationManager;

    public NotificationChannelManager(Context context) {
        this.context = context.getApplicationContext();
        notificationManager = (NotificationManager) this.context.getSystemService(Context.NOTIFICATION_SERVICE);
    }

    public void createOrUpdateChannels() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return;
        }

        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(GROUP_BASIC, "Basicas"));
        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(GROUP_POPUP, "Popup / Heads-up"));
        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(GROUP_BEHAVIOR, "Comportamento"));

        List<NotificationChannel> channels = new ArrayList<>();
        channels.add(channel(BASIC_DEFAULT, "Basic default", "Canal DEFAULT para notificacoes simples.", NotificationManager.IMPORTANCE_DEFAULT, GROUP_BASIC, true, false));
        channels.add(channel(BASIC_HIGH, "Basic high", "Canal HIGH para comparar heads-up.", NotificationManager.IMPORTANCE_HIGH, GROUP_BASIC, true, true));
        channels.add(channel(POPUP_HIGH, "Popup high", "Canal HIGH com som/vibracao para testes de popup.", NotificationManager.IMPORTANCE_HIGH, GROUP_POPUP, true, true));
        channels.add(channel(SILENT_LOW, "Silent low", "Canal LOW silencioso.", NotificationManager.IMPORTANCE_LOW, GROUP_BEHAVIOR, false, false));
        channels.add(channel(ALARM_HIGH, "Alarm high", "Canal HIGH para alarm/call/full-screen experiments.", NotificationManager.IMPORTANCE_HIGH, GROUP_POPUP, true, true));
        channels.add(channel(MESSAGE_HIGH, "Message high", "Canal HIGH para mensagens e actions.", NotificationManager.IMPORTANCE_HIGH, GROUP_POPUP, true, true));
        channels.add(channel(ONGOING_LOW, "Ongoing low", "Canal LOW para notificacoes persistentes.", NotificationManager.IMPORTANCE_LOW, GROUP_BEHAVIOR, false, false));
        channels.add(channel(GROUPED_DEFAULT, "Grouped default", "Canal DEFAULT para notificacoes agrupadas.", NotificationManager.IMPORTANCE_DEFAULT, GROUP_BEHAVIOR, true, false));
        notificationManager.createNotificationChannels(channels);
        NotificationDebugLog.add("Canais criados/atualizados. Alteracoes de importance feitas pelo usuario no sistema prevalecem.");
    }

    private NotificationChannel channel(String id, String name, String description, int importance, String groupId, boolean sound, boolean vibrate) {
        NotificationChannel channel = new NotificationChannel(id, name, importance);
        channel.setDescription(description);
        channel.setGroup(groupId);
        channel.setShowBadge(true);
        channel.enableLights(true);
        channel.enableVibration(vibrate);
        if (vibrate) {
            channel.setVibrationPattern(new long[]{0, 250, 120, 250});
        }
        if (!sound) {
            channel.setSound(null, null);
        } else {
            AudioAttributes attributes = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build();
            channel.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, attributes);
        }
        return channel;
    }

    public String describeChannels() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return "Android pre-8: nao ha Notification Channels; priority compat tem mais peso.";
        }
        StringBuilder builder = new StringBuilder("Canais reais no sistema: ");
        for (String id : ids()) {
            NotificationChannel channel = notificationManager.getNotificationChannel(id);
            if (channel == null) {
                builder.append(id).append("=ausente; ");
            } else {
                builder.append(id).append('=').append(importanceLabel(channel.getImportance())).append("; ");
            }
        }
        builder.append("apos criados, importance/som/vibracao podem ser alterados pelo usuario.");
        return builder.toString();
    }

    public void openAppNotificationSettings(Context source) {
        Intent intent = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                .putExtra(Settings.EXTRA_APP_PACKAGE, source.getPackageName());
        source.startActivity(intent);
    }

    public void openChannelSettings(Context source, String channelId) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Intent intent = new Intent(Settings.ACTION_CHANNEL_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, source.getPackageName())
                    .putExtra(Settings.EXTRA_CHANNEL_ID, channelId);
            source.startActivity(intent);
        } else {
            openAppNotificationSettings(source);
        }
    }

    public static String[] ids() {
        return new String[]{
                BASIC_DEFAULT,
                BASIC_HIGH,
                POPUP_HIGH,
                SILENT_LOW,
                ALARM_HIGH,
                MESSAGE_HIGH,
                ONGOING_LOW,
                GROUPED_DEFAULT
        };
    }

    public static String importanceLabel(int importance) {
        if (importance == NotificationManager.IMPORTANCE_NONE) return "NONE";
        if (importance == NotificationManager.IMPORTANCE_MIN) return "MIN";
        if (importance == NotificationManager.IMPORTANCE_LOW) return "LOW";
        if (importance == NotificationManager.IMPORTANCE_DEFAULT) return "DEFAULT";
        if (importance == NotificationManager.IMPORTANCE_HIGH) return "HIGH";
        if (importance == NotificationManager.IMPORTANCE_UNSPECIFIED) return "UNSPECIFIED";
        return String.valueOf(importance);
    }
}
