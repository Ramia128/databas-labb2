package se.iths.rami.verksamhet.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Person {
    private final int personId;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final LocalDate hireDate;
    private final Department department;

    private AccessCard accessCard;
    private final List<Skill> skills = new ArrayList<>();

    public Person(int personId, String firstName, String lastName,
                  String email, LocalDate hireDate, Department department) {
        this.personId = personId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.hireDate = hireDate;
        this.department = Objects.requireNonNull(
                department, "Personen måste ha en avdelning."
        );
    }

    public int getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public Department getDepartment() {
        return department;
    }

    public AccessCard getAccessCard() {
        return accessCard;
    }

    public void setAccessCard(AccessCard accessCard) {
        this.accessCard = accessCard;
    }

    public void addSkill(Skill skill) {
        Objects.requireNonNull(skill, "Kompetensen måste finnas.");

        for (Skill existing : skills) {
            if (existing.getSkillId() == skill.getSkillId()) {
                return;
            }
        }

        skills.add(skill);
    }

    public List<Skill> getSkills() {
        return List.copyOf(skills);
    }
}