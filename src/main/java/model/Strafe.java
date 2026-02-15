package model;

public class Strafe {

    private int id;
    private int fahrerId;
    private StrafeGrund grund;
    private int seconds;
    private int lap;

    public int getId() { return id; }
    public int getFahrerId() { return fahrerId; }
    public StrafeGrund getGrund() { return grund; }
    public int getSeconds() { return seconds; }
    public int getLap() { return lap; }
}
