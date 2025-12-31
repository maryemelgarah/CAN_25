package com.can25.Entity;

public enum BehaviorCategory {
    PREMIERE_VISITE("Première visite"),
    SPECTATEUR_OCCASIONNEL("Spectateur occasionnel"),
    SPECTATEUR_REGULIER("Spectateur régulier"),
    SUPER_FAN("Super fan");

    private final String label;

    BehaviorCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static BehaviorCategory fromMatchCount(int matchCount) {
        if (matchCount == 1) {
            return PREMIERE_VISITE;
        } else if (matchCount >= 2 && matchCount <= 3) {
            return SPECTATEUR_OCCASIONNEL;
        } else if (matchCount >= 4 && matchCount <= 6) {
            return SPECTATEUR_REGULIER;
        } else {
            return SUPER_FAN;
        }
    }
}