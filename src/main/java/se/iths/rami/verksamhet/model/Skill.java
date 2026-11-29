package se.iths.rami.verksamhet.model;

public class Skill {
    private final int skillId;
    private final String name;
    private final String description;

    public Skill(int skillId, String name, String description) {
        this.skillId = skillId;
        this.name = name;
        this.description = description;
    }

    public int getSkillId() {
        return skillId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
