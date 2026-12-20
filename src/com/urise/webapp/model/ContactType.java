package com.urise.webapp.model;

public enum ContactType {
    PHONE("Teл"),
    SKYPE("Skype"),
    EMAIL("Почта"),
    GITHUB("Профиль GitHub");

    private String title;

    ContactType(final String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }
}
