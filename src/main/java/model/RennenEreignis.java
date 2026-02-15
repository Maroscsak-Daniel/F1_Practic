package model;

public class RennenEreignis {

    private int id;
    private int fahrerId;
    private EreignisTyp typ;
    private int basePoints;
    private int lap;

    public int getId() { return id; }
    public int getFahrerId() { return fahrerId; }
    public EreignisTyp getTyp() { return typ; }
    public int getBasePoints() { return basePoints; }
    public int getLap() { return lap; }

    public int computedPoints() {
        return switch (typ) {
            case OVERTAKE -> basePoints + 1;
            case FASTEST_LAP -> basePoints + 2 * (lap % 3);
            case TRACK_LIMITS -> basePoints - 5;
            case COLLISION -> basePoints - 10 - lap;
            case PIT_STOP -> lap <= 10
                    ? basePoints + 2
                    : basePoints;
        };
    }
}
