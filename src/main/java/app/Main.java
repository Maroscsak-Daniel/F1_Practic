package app;

import model.*;
import service.RaceService;
import util.JsonUtil;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== Formula 1 - Race Control System =====\n");

        List<Fahrer> drivers =
                JsonUtil.readList(Path.of("C:\\FMI Facultate shit\\UBB FMI Anul II\\Semestrul I\\Pregatire Examen MAP\\Modele\\Formula1\\data\\drivers.json"), Fahrer.class);

        List<RennenEreignis> events =
                JsonUtil.readList(Path.of("C:\\FMI Facultate shit\\UBB FMI Anul II\\Semestrul I\\Pregatire Examen MAP\\Modele\\Formula1\\data\\events.json"), RennenEreignis.class);

        List<Strafe> penalties =
                JsonUtil.readList(Path.of("C:\\FMI Facultate shit\\UBB FMI Anul II\\Semestrul I\\Pregatire Examen MAP\\Modele\\Formula1\\data\\penalties.json"), Strafe.class);

        RaceService service =
                new RaceService(drivers, events, penalties);

        // ===================== TASK 1 =====================
        System.out.println("Task 1: Load and display data");

        System.out.println("Drivers loaded: " + drivers.size());
        System.out.println("Events loaded: " + events.size());
        System.out.println("Penalties loaded: " + penalties.size());

        drivers.forEach(System.out::println);

        System.out.println("Task 1 completed\n");


        // ===================== TASK 2 =====================
        System.out.println("Task 2: Filter by team and ACTIVE status");

        Scanner sc = new Scanner(System.in);
        System.out.print("Input team: ");
        String team = sc.nextLine();

        service.filterActiveByTeam(team)
                .forEach(System.out::println);

        System.out.println("Task 2 completed\n");


        // ===================== TASK 3 =====================
        System.out.println("Task 3: Sort drivers");

        List<Fahrer> sorted = service.sortedDrivers();
        sorted.forEach(System.out::println);

        System.out.println("Task 3 completed\n");


        // ===================== TASK 4 =====================
        System.out.println("Task 4: Write sorted drivers to file");

        service.writeDrivers(Path.of("drivers_sorted.txt"), sorted);

        System.out.println("drivers_sorted.txt created");
        System.out.println("Task 4 completed\n");


        // ===================== TASK 5 =====================
        System.out.println("Task 5: Compute points for first 5 events");

        service.getEvents().stream()
                .limit(5)
                .forEach(e -> System.out.println(
                        "Event " + e.getId()
                                + " -> raw=" + e.getBasePoints()
                                + " -> computed=" + e.computedPoints()
                ));

        System.out.println("Task 5 completed\n");


        // ===================== TASK 6 =====================
        System.out.println("Task 6: Ranking and Winning Team");

        var top5 = service.top5();

        System.out.println("Top 5 Drivers:");
        for (int i = 0; i < top5.size(); i++) {
            var r = top5.get(i);
            System.out.println((i + 1) + ". "
                    + r.name()
                    + " (" + r.team()
                    + ") -> "
                    + r.score());
        }

        System.out.println("Winning team: " + top5.get(0).team());
        System.out.println("Task 6 completed\n");


        // ===================== TASK 7 =====================
        System.out.println("Task 7: Generate race report");

        service.writeRaceReport(Path.of("race_report.txt"));

        System.out.println("race_report.txt created");
        System.out.println("Task 7 completed\n");


        System.out.println("===== Execution Finished =====");
    }
}
