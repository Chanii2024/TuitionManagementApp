package com.example.tutionmanagementappication;

public class AssignmentModel {
    private String title;
    private String link;
    private String key; // Optional for Firebase delete

    public AssignmentModel() {
        // Required for Firebase
    }

    public AssignmentModel(String title, String link) {
        this.title = title;
        this.link = link;
    }

    public String getTitle() {
        return title;
    }

    public String getLink() {
        return link;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
