package model;

public class Fahrer {

    private int id;
    private String name;
    private String team;
    private FahrerStatus status;
    private int skillLevel;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getTeam() { return team; }
    public FahrerStatus getStatus() { return status; }
    public int getSkillLevel() { return skillLevel; }

    @Override
    public String toString() {
        return "[" + id + "] " + name +
                " (" + team + ") - " +
                status + ", skill=" + skillLevel;
    }
}
