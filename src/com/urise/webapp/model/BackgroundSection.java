package com.urise.webapp.model;

import java.time.YearMonth;
import java.util.List;
import java.util.Objects;

public final class BackgroundSection implements Section {
    private final Organization organization;
    private final List<Affiliation> affiliations;

    public BackgroundSection(Organization name, List<Affiliation> affiliations) {
        this.organization = name;
        this.affiliations = affiliations;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public List<Affiliation> getAffiliations() {
        return affiliations;
    }

    @Override
    public boolean equals(final Object o) {
        if (null == o || this.getClass() != o.getClass()) return false;
        final BackgroundSection that = (BackgroundSection) o;
        return Objects.equals(this.organization, that.organization) && Objects.equals(this.affiliations, that.affiliations);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.organization, this.affiliations);
    }

    @Override
    public String toString() {
        return String.format("BackgroundSection (%s %s)", organization, affiliations);
    }

    public static class Affiliation {
        private final YearMonth startDate;
        private final YearMonth endDate;
        private final String position;
        private final List<String> responsibilities;

        public Affiliation(final YearMonth startDate, final YearMonth endDate,
                           final String position, final List<String> responsibilities) {
            this.startDate = startDate;
            this.endDate = endDate;
            this.position = position != null ? position : "";
            this.responsibilities = responsibilities != null ? responsibilities : null;
        }

        public YearMonth getStartDate() {
            return this.startDate;
        }

        public YearMonth getEndDate() {
            return this.endDate;
        }

        public String getPosition() {
            return this.position;
        }

        public List<String> getResponsibilities() {
            return this.responsibilities;
        }
    }
}
