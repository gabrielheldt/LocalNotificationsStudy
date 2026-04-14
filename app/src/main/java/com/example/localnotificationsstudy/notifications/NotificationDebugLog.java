package com.example.localnotificationsstudy.notifications;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public final class NotificationDebugLog {
    public interface Listener {
        void onLogChanged(String text);
    }

    private static final int MAX_LINES = 60;
    private static final LinkedList<String> LINES = new LinkedList<>();
    private static Listener listener;

    private NotificationDebugLog() {
    }

    public static synchronized void setListener(Listener nextListener) {
        listener = nextListener;
        notifyListener();
    }

    public static synchronized void add(String message) {
        String time = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        LINES.addFirst(time + "  " + message);
        while (LINES.size() > MAX_LINES) {
            LINES.removeLast();
        }
        notifyListener();
    }

    public static synchronized String text() {
        StringBuilder builder = new StringBuilder();
        for (String line : LINES) {
            builder.append(line).append('\n');
        }
        return builder.toString();
    }

    public static synchronized List<String> snapshot() {
        return new LinkedList<>(LINES);
    }

    private static void notifyListener() {
        if (listener != null) {
            listener.onLogChanged(text());
        }
    }
}
