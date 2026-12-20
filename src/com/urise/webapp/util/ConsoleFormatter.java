package com.urise.webapp.util;

import com.urise.webapp.model.*;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class ConsoleFormatter {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("MM/yyyy");
    private static final boolean HYPERLINK = Boolean.getBoolean("console.hyperlinks");

    public ConsoleFormatter() {
    }

    public static String format(Resume resume) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(resume.getFullName()).append(System.lineSeparator());
        stringBuilder.append(formatContacts(resume.getContacts()));

        for (Map.Entry<SectionType, List<Section>> entry : resume.getSections().entrySet()) {
            stringBuilder.append(System.lineSeparator())
                    .append("===").append(entry.getKey().getTitle()).append("===")
                    .append(System.lineSeparator())
                    .append(format(entry.getKey(), entry.getValue().get(0)));
        }
        return stringBuilder.toString();
    }

    public static String format(SectionType type, Section section) {
        if (section == null) {
            return "";
        }

        switch (type) {
            case OBJECTIVE, PERSONAL -> {
                return formatText((TextSection) section);
            }
            case ACHIEVEMENTS, QUALIFICATIONS -> {
                return formatList((ListSection) section);
            }
            case EXPERIENCE, EDUCATION -> {
                return formatBackground((BackgroundSection) section);
            }
            default -> throw new IllegalArgumentException("Unknown type of the section" + type);
        }
    }

    private static String formatText(TextSection section) {
        return section.getContent() + System.lineSeparator();
    }

    public static String formatList(ListSection section) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String item : section.getItems()) {
            stringBuilder.append(" * ").append(wrapText(item, 80)).append(System.lineSeparator());
        }
        return stringBuilder.toString();
    }

    private static String formatBackground(BackgroundSection section) {
        Organization organization = section.getOrganizationName();
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("\t\t\t\t\t").append(hyperlink(organization.getName(),
                        organization.getWebsite()))
                .append(System.lineSeparator())
                .append("\t\t\t\t\t").append(section.getPosition())
                .append(System.lineSeparator())
                .append(formatDate(section.getStartDate()))
                .append(" - ")
                .append(formatDate(section.getEndDate()))
                .append(System.lineSeparator());

        for (String responsibility : section.getResponsibilities()) {
            stringBuilder.append("\t\t\t\t\t").append("* ")
                    .append(responsibility)
                    .append(System.lineSeparator());
        }
        return stringBuilder.toString();
    }

    private static String formatDate(YearMonth date) {
        return date == null ? "Сейчас" : DATE.format(date);
    }

    private static String hyperlink(String text, String url) {
        if (!HYPERLINK || url == null || url.isEmpty()) {
            return text;
        }
        return "\u001B]8" + url + "\u001B\\" + text + "\u001B]8;;\u001B\\";
    }

    private static String formatContacts(Map<ContactType, String> contacts) {
        if (contacts == null || contacts.isEmpty()) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry<ContactType, String> entry : contacts.entrySet()) {
            stringBuilder.append(formatContact(entry.getKey(), entry.getValue()))
                    .append(System.lineSeparator());
        }
        return stringBuilder.toString();
    }

    private static String formatContact(ContactType type, String value) {
        if (value == null || value.isEmpty()) {
            return type.getTitle() + ": - ";
        }
        switch (type) {
            case PHONE -> {
                return type.getTitle() + ": " + hyperlink(value, "tel:" + value);
            }
            case SKYPE -> {
                return type.getTitle() + ": " + hyperlink(value, "skype:" + value);
            }
            case EMAIL -> {
                return type.getTitle() + ": " + hyperlink(value, "mailto:" + value);
            }
            default -> {
                return type.getTitle() + ": " + value;
            }
        }
    }

    private static String wrapText(String text, int maxWidth) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        StringBuilder wrapper = new StringBuilder();
        int currentLineLength = 0;

        String[] words = text.split(" ");

        for (String word : words) {
            if (currentLineLength + word.length() > maxWidth && currentLineLength > 0) {
                wrapper.append("\n").append("   ");
                currentLineLength = 0;
            }
            if (currentLineLength > 0) {
                wrapper.append(" ");
                currentLineLength++;
            }
            wrapper.append(word);
            currentLineLength += word.length();
        }
        return wrapper.toString();
    }
}
