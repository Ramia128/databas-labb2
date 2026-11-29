package se.iths.rami.verksamhet.model;

public class Department {
    private final int departmentId;
    private final String name;
    private final String location;

    public Department(int departmentId, String name, String location) {
        this.departmentId = departmentId;
        this.name = name;
        this.location = location;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }
}