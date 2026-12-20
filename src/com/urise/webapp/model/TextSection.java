package com.urise.webapp.model;

import java.util.Objects;

public class TextSection implements Section {
    private final String content;

    public TextSection(final String content) {
        this.content = content;
    }

    public String getContent() {
        return this.content;
    }

    @Override
    public boolean equals(final Object object) {
        if (null == object || this.getClass() != object.getClass()) return false;

        final TextSection that = (TextSection) object;
        return Objects.equals(this.content, that.content);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.content);
    }

    @Override
    public String toString() {
        return String.format("TextSection (%s)", content);
    }
}
