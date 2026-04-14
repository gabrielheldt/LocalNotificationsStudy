package com.example.localnotificationsstudy.model;

public enum ScenarioGroup {
    ALL("Todos"),
    POPUP("Popup / Heads-up Lab"),
    BASIC("Basicas"),
    STYLES("Styles"),
    ACTIONS("Actions"),
    PROGRESS("Progress"),
    GROUPED("Grouped"),
    CHANNELS("Channels"),
    SYSTEM("Sistema");

    public final String label;

    ScenarioGroup(String label) {
        this.label = label;
    }
}
