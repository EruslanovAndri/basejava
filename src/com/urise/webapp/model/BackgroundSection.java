package com.urise.webapp.model;

import java.time.YearMonth;
import java.util.List;
import java.util.Objects;

public final class BackgroundSection implements Section {
    private final SiteUrl name;
    private final List<Period> periods;

    public BackgroundSection(SiteUrl name, List<Period> periods) {
        this.name = name;
        this.periods = periods;
    }

    public SiteUrl getName() {
        return this.name;
    }

    public List<Period> getPeriods() {
        return periods;
    }

    @Override
    public boolean equals(final Object o) {
        if (null == o || this.getClass() != o.getClass()) return false;
        final BackgroundSection that = (BackgroundSection) o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.periods, that.periods);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.periods);
    }

    @Override
    public String toString() {
        return String.format("BackgroundSection (%s %s)", name, periods);
    }

    public static class Period {
        private final YearMonth startDate;
        private final YearMonth endDate;
        private final String position;
        private final List<String> responsibilities;

        public Period(final YearMonth startDate, final YearMonth endDate,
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
