package com.airtribe.meditrack.entity;



public abstract class MedicalEntity {
    private final String id;
    protected MedicalEntity(String id) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID cannot be empty");
        this.id = id;
    }
    public String getId() { return id; }
    public abstract String getDisplayName();
}
