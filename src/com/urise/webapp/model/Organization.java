package com.urise.webapp.model;

import java.util.Objects;

public class Organization {
    private String name;
    private String website;

    public Organization() {
    }

    public Organization(final String name, final String website) {
        this.name = name;
        this.website = normalize(website);
    }

    public String getName() {
        return this.name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setWebsite(final String website) {
        this.website = normalize(website);
    }

    private static String normalize(String url) {
        if (url == null) {
            return null;
        }
        String u = url.trim();
        if (u.isEmpty()) {
            return null;
        }
        if (!u.matches("^[a-zA-Z][a-zA-Z0-9+.-]*://.*")) {
            u = "https://" + u;
        }
        return u;
    }

    @Override
    public boolean equals(final Object object) {
        if (null == object || this.getClass() != object.getClass()) return false;

        final Organization that = (Organization) object;
        return Objects.equals(this.name, that.name) && Objects.equals(this.website, that.website);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.website);
        return result;
    }

    @Override
    public String toString() {
        return name + " " + website;
    }
}
