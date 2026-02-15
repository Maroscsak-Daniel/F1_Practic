package service;

import model.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class RaceService {

    private final List<Fahrer> drivers;
    private final List<RennenEreignis> events;
    private final List<Strafe> penalties;

    public RaceService(List<Fahrer> drivers,
                       List<RennenEreignis> events,
                       List<Strafe> penalties) {

        this.drivers = new ArrayList<>(drivers);
        this.events = new ArrayList<>(events);
        this.penalties = new ArrayList<>(penalties);
    }

    public List<Fahrer> getDrivers() { return drivers; }
    public List<RennenEreignis> getEvents() { return events; }
    public List<Strafe> getPenalties() { return penalties; }

    // Task 2
    public List<Fahrer> filterActiveByTeam(String team) {
        return drivers.stream()
                .filter(d -> d.getTeam().equals(team)
                        && d.getStatus() == FahrerStatus.ACTIVE)
                .toList();
    }

    // Task 3
    public List<Fahrer> sortedDrivers() {
        return drivers.stream()
                .sorted(Comparator
                        .comparingInt(Fahrer::getSkillLevel).reversed()
                        .thenComparing(Fahrer::getName))
                .toList();
    }

    // Task 4
    public void writeDrivers(Path out, List<Fahrer> list) {
        try {
            List<String> lines = list.stream()
                    .map(Fahrer::toString)
                    .toList();
            Files.write(out, lines);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Task 6
    public List<RankRow> top5() {

        Map<Integer, Integer> eventScore =
                events.stream()
                        .collect(Collectors.groupingBy(
                                RennenEreignis::getFahrerId,
                                Collectors.summingInt(
                                        RennenEreignis::computedPoints
                                )));

        Map<Integer, Integer> penaltySeconds =
                penalties.stream()
                        .collect(Collectors.groupingBy(
                                Strafe::getFahrerId,
                                Collectors.summingInt(
                                        Strafe::getSeconds
                                )));

        List<RankRow> rows = new ArrayList<>();

        for (Fahrer d : drivers) {
            int ev = eventScore.getOrDefault(d.getId(), 0);
            int pen = penaltySeconds.getOrDefault(d.getId(), 0);
            rows.add(new RankRow(
                    d.getName(),
                    d.getTeam(),
                    ev - pen
            ));
        }

        rows.sort(Comparator
                .comparingInt(RankRow::score).reversed()
                .thenComparing(RankRow::name));

        return rows.stream().limit(5).toList();
    }

    public record RankRow(String name, String team, int score) {}

    // Task 7
    public void writeRaceReport(Path out) {

        Map<EreignisTyp, Long> counts =
                events.stream()
                        .collect(Collectors.groupingBy(
                                RennenEreignis::getTyp,
                                Collectors.counting()));

        List<String> lines =
                counts.entrySet().stream()
                        .sorted(Map.Entry
                                .<EreignisTyp, Long>comparingByValue()
                                .reversed())
                        .map(e -> e.getKey()
                                + " -> "
                                + e.getValue())
                        .toList();

        try {
            Files.write(out, lines);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
