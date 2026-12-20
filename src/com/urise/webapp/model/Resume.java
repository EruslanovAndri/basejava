package com.urise.webapp.model;

import java.util.*;

/**
 * Initial resume class.
 */
public class Resume {
    // Unique identifier
    private final String uuid;
    private final String fullName;
    private final Map<ContactType, String> contacts = new EnumMap<>(ContactType.class);
    private final Map<SectionType, List<Section>> sections = new EnumMap<>(SectionType.class);

    public Resume() {
        this(UUID.randomUUID().toString(), null);
    }

    public Resume(String fullName) {
        this(UUID.randomUUID().toString(), fullName);
    }

    public Resume(String uuid, String fullName) {
        Objects.requireNonNull(uuid, "Uuid не может быть null");
        Objects.requireNonNull(fullName, "Full name не может быть null");
        this.uuid = uuid;
        this.fullName = fullName;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getContact(ContactType type) {
        return contacts.get(type);
    }

    public Map<ContactType, String> getContacts() {
        return contacts;
    }

    public List<Section> getSection(SectionType type) {
        return sections.get(type);
    }

    public Map<SectionType, List<Section>> getSections() {
        return sections;
    }

    public void addContact(ContactType type, String value) {
        contacts.put(type, value);
    }

    public void addSection(SectionType type, List<Section> newSection) {
        sections.computeIfAbsent(type, k -> new ArrayList<>()).addAll(newSection);
    }

    public void updateContact(ContactType type,String contact) {
        contacts.put(type, contact);
    }

    public void updateSection(SectionType type, List<Section> newSection) {
        sections.put(type, newSection);
    }

    @Override
    public boolean equals(final Object object) {
        if (null == object || this.getClass() != object.getClass()) return false;

        final Resume resume = (Resume) object;
        return Objects.equals(this.uuid, resume.uuid) && Objects.equals(this.fullName, resume.fullName) && Objects.equals(this.contacts, resume.contacts) && Objects.equals(this.sections, resume.sections);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(this.uuid);
        result = 31 * result + Objects.hashCode(this.fullName);
        result = 31 * result + Objects.hashCode(this.contacts);
        result = 31 * result + Objects.hashCode(this.sections);
        return result;
    }


    @Override
    public String toString() {
        return "UUID: " + uuid + " " + "Name: " + fullName;
    }


    public void printAllContacts() {
        for (Map.Entry<ContactType, String> entry : contacts.entrySet()) {
            ContactType type = entry.getKey();
            String value = entry.getValue();
            System.out.println(type.getTitle() + ": " + value);
        }
    }


    public void printAllSections() {
        for (Map.Entry<SectionType, List<Section>> entry : sections.entrySet()) {
            SectionType types = entry.getKey();
            List<Section> sections = entry.getValue();
            System.out.println(types.getTitle());
            sections.forEach(section -> {
                System.out.println(wrapText(section.toString(), 80));
            });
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
                wrapper.append("\n");
                wrapper.append("\t\t\t\t\t");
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
