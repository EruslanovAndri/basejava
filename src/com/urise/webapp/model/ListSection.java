package com.urise.webapp.model;

import java.util.List;
import java.util.Objects;

public class ListSection implements Section {
    private List<String> items;

    public ListSection(final List<String> items) {
        this.items = items;
    }

    public List<String> getItems() {
        return this.items;
    }

    @Override
    public boolean equals(final Object object) {
        if (null == object || this.getClass() != object.getClass()) return false;
        final ListSection that = (ListSection) object;
        return Objects.equals(this.items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.items);
    }

    @Override
    public String toString() {
        return String.format("ListSection (%s)", items);
    }
}
