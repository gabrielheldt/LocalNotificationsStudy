package com.example.localnotificationsstudy.model;

import androidx.core.app.NotificationCompat;

public class NotificationScenario {
    public final int id;
    public final String title;
    public final String description;
    public final String channelId;
    public final String category;
    public final int priority;
    public final ScenarioGroup group;
    public final ScenarioType type;
    public final boolean sound;
    public final boolean vibrate;
    public final boolean autoCancel;
    public final boolean ongoing;
    public final boolean fullScreenIntent;
    public final boolean publicOnLockscreen;
    public final String popupExpectation;
    public final String studyNote;

    private NotificationScenario(Builder builder) {
        id = builder.id;
        title = builder.title;
        description = builder.description;
        channelId = builder.channelId;
        category = builder.category;
        priority = builder.priority;
        group = builder.group;
        type = builder.type;
        sound = builder.sound;
        vibrate = builder.vibrate;
        autoCancel = builder.autoCancel;
        ongoing = builder.ongoing;
        fullScreenIntent = builder.fullScreenIntent;
        publicOnLockscreen = builder.publicOnLockscreen;
        popupExpectation = builder.popupExpectation;
        studyNote = builder.studyNote;
    }

    public boolean matches(ScenarioGroup filter) {
        return filter == ScenarioGroup.ALL || group == filter;
    }

    public String configSummary() {
        return "id=" + id
                + " | channelId=" + channelId
                + " | category=" + category
                + " | priority=" + priorityToLabel(priority)
                + " | sound=" + sound
                + " | vibrate=" + vibrate
                + " | autoCancel=" + autoCancel
                + " | ongoing=" + ongoing
                + " | fullScreen=" + fullScreenIntent;
    }

    public static String priorityToLabel(int priority) {
        if (priority == NotificationCompat.PRIORITY_MAX) return "MAX";
        if (priority == NotificationCompat.PRIORITY_HIGH) return "HIGH";
        if (priority == NotificationCompat.PRIORITY_DEFAULT) return "DEFAULT";
        if (priority == NotificationCompat.PRIORITY_LOW) return "LOW";
        if (priority == NotificationCompat.PRIORITY_MIN) return "MIN";
        return String.valueOf(priority);
    }

    public static class Builder {
        private final int id;
        private final ScenarioType type;
        private final String title;
        private String description = "";
        private String channelId = "basic_default";
        private String category = NotificationCompat.CATEGORY_STATUS;
        private int priority = NotificationCompat.PRIORITY_DEFAULT;
        private ScenarioGroup group = ScenarioGroup.BASIC;
        private boolean sound;
        private boolean vibrate;
        private boolean autoCancel = true;
        private boolean ongoing;
        private boolean fullScreenIntent;
        private boolean publicOnLockscreen;
        private String popupExpectation = "Tende a ir para a bandeja.";
        private String studyNote = "";

        public Builder(int id, ScenarioType type, String title) {
            this.id = id;
            this.type = type;
            this.title = title;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder channel(String channelId) {
            this.channelId = channelId;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Builder priority(int priority) {
            this.priority = priority;
            return this;
        }

        public Builder group(ScenarioGroup group) {
            this.group = group;
            return this;
        }

        public Builder sound(boolean sound) {
            this.sound = sound;
            return this;
        }

        public Builder vibrate(boolean vibrate) {
            this.vibrate = vibrate;
            return this;
        }

        public Builder autoCancel(boolean autoCancel) {
            this.autoCancel = autoCancel;
            return this;
        }

        public Builder ongoing(boolean ongoing) {
            this.ongoing = ongoing;
            return this;
        }

        public Builder fullScreenIntent(boolean fullScreenIntent) {
            this.fullScreenIntent = fullScreenIntent;
            return this;
        }

        public Builder publicOnLockscreen(boolean publicOnLockscreen) {
            this.publicOnLockscreen = publicOnLockscreen;
            return this;
        }

        public Builder popupExpectation(String popupExpectation) {
            this.popupExpectation = popupExpectation;
            return this;
        }

        public Builder studyNote(String studyNote) {
            this.studyNote = studyNote;
            return this;
        }

        public NotificationScenario build() {
            return new NotificationScenario(this);
        }
    }
}
