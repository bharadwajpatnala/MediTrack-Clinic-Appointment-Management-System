package com.airtribe.meditrack.entity;
import com.airtribe.meditrack.util.Validator;
public abstract class Person extends MedicalEntity {
    private String name;
    private int age;
    private String phone;
    protected Person(String id, String name, int age, String phone) {
        super(id); setName(name); setAge(age); setPhone(phone);
    }
    public String getName() { return name; }
    public void setName(String name) { Validator.requireText(name, "Name"); this.name = name.trim(); }
    public int getAge() { return age; }
    public void setAge(int age) { if (age <= 0 || age > 120) throw new IllegalArgumentException("Age must be between 1 and 120"); this.age = age; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { Validator.requireText(phone, "Phone"); this.phone = phone.trim(); }
    @Override
    public String getDisplayName() {
        return name;
    }
}
