package com.urise.webapp.model;

import java.time.YearMonth;
import java.util.List;
import java.util.Objects;

public final class BackgroundSection implements Section {
    private final YearMonth startDate;
    private final YearMonth endDate;
    private final Organization organizationName;
    private final String position;
    private final List<String> responsibilities;

    public BackgroundSection(YearMonth startDate, YearMonth endDate, Organization organizationName, String position,
                             List<String> responsibilities) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.organizationName = organizationName;
        this.position = (position == null) ? "" : position;
        this.responsibilities = responsibilities;
    }

    public YearMonth getStartDate() {
        return startDate;
    }

    public YearMonth getEndDate() {
        return endDate;
    }

    public Organization getOrganizationName() {
        return organizationName;
    }

    public String getPosition() {
        return position;
    }

    public List<String> getResponsibilities() {
        return responsibilities;
    }

    @Override
    public boolean equals(final Object object) {
        if (null == object || this.getClass() != object.getClass()) return false;

        final BackgroundSection that = (BackgroundSection) object;
        return Objects.equals(this.startDate, that.startDate) && Objects.equals(this.endDate, that.endDate) && Objects.equals(this.organizationName, that.organizationName) && Objects.equals(this.position, that.position) && Objects.equals(this.responsibilities, that.responsibilities);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(this.startDate);
        result = 31 * result + Objects.hashCode(this.endDate);
        result = 31 * result + Objects.hashCode(this.organizationName);
        result = 31 * result + Objects.hashCode(this.position);
        result = 31 * result + Objects.hashCode(this.responsibilities);
        return result;
    }

    @Override
    public String toString() {
        return String.format("BackgroundSection (%s - %s, %s, %s)",
                startDate, endDate, organizationName, position);

    }
}
