package com.urise.webapp.util;

import com.urise.webapp.model.*;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class ConsoleFormatter {
    private static final String FIVE_TABS = "\t\t\t\t\t";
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
                    .append(System.lineSeparator());
            for (Section section : entry.getValue()) {
                stringBuilder.append(format(entry.getKey(), section))
                        .append(System.lineSeparator());
            }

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
            stringBuilder.append(" * ").append(wrapText(item, 80, section)).append(System.lineSeparator());
        }
        return stringBuilder.toString();
    }

    private static String formatBackground(BackgroundSection section) {
        Organization organization = section.getOrganization();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(FIVE_TABS).append(hyperlink(organization.getName(), organization.getWebsite()));

        for (BackgroundSection.Affiliation affiliation : section.getAffiliations()) {
            stringBuilder.append(System.lineSeparator())
                    .append(formatDate(affiliation.getStartDate()))
                    .append(" - ")
                    .append(formatDate(affiliation.getEndDate()))
                    .append("\t")
                    .append(affiliation.getPosition())
                    .append(System.lineSeparator());

            for (String responsibility : affiliation.getResponsibilities()) {
                stringBuilder.append(FIVE_TABS).append(wrapText(responsibility, 80, section))
                        .append(System.lineSeparator());
            }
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
            case PHONE, SKYPE, EMAIL -> {
                return type.getTitle() + ": " + hyperlink(value, "tel:" + value);
            }
            default -> {
                return type.getTitle() + ": " + value;
            }
        }
    }

    private static String wrapText(String text, int maxWidth, Section section) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        StringBuilder wrapper = new StringBuilder();
        int currentLineLength = 0;

        String[] words = text.split(" ");

        for (String word : words) {
            if (currentLineLength + word.length() > maxWidth && currentLineLength > 0) {
                wrapper.append("\n");
                if (section instanceof ListSection) {
                    wrapper.append("   ");
                } else if (section instanceof BackgroundSection) {
                    wrapper.append(FIVE_TABS);
                }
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
