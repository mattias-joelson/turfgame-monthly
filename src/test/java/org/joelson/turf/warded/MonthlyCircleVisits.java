package org.joelson.turf.warded;

import org.joelson.turf.turfgame.apiv5.Zone;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MonthlyCircleVisits {

    public static final String NICK = "0beroff";
    public static final int ROUND = 197;

    public static void createVisitsBaseFile() throws IOException {
        Set<Zone> circleZones = HeatmapTest.getKrausTorgCircleZones();
        Map<String, Integer> takenZones = HeatmapTest.readTakenZones();
        Map<String, Integer> takenCircleZones = new HashMap<>();
        for (Zone zone : circleZones) {
            int takes = takenZones.getOrDefault(zone.getName(), 0);
            takenCircleZones.put(zone.getName(), takes);
        }
        String filename = String.format("src/test/resources/visits_%s_round_%d.properties", NICK,
                ROUND);
        try (PrintWriter writer = new PrintWriter(filename, StandardCharsets.UTF_8)) {
            takenCircleZones.entrySet().stream()
                    .sorted(MonthlyCircleVisits::compare)
                    .forEach(entry -> writer.printf("%s=%d%n", entry.getKey(), entry.getValue()));
        }
    }

    private static int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
        int valueCompare = o1.getValue().compareTo(o2.getValue());
        if (valueCompare == 0) {
            return o1.getKey().compareTo(o2.getKey());
        }
        return o1.getValue().compareTo(o2.getValue());
    }


    public static Map<String, Integer> getPreviousCircleVisits() throws IOException {
        Map<String, Integer> previousVisits = new HashMap<>();
        String filename = String.format("src/test/resources/visits_%s_round_%d.properties", NICK,
                ROUND - 1);
        for (String line : Files.readAllLines(Path.of(filename))) {
            int index = line.indexOf('=');
            previousVisits.put(line.substring(0, index), Integer.parseInt(line.substring(index + 1)));
        }
        return previousVisits;
    }

    public static Map<String, Integer> calcRoundCircleVisits()
            throws IOException {
        return calcRoundCircleVisits(HeatmapTest.getKrausTorgCircleZones());
    }

    public static Map<String, Integer> calcRoundCircleVisits(Set<Zone> circleZones) throws IOException {
        Map<String, Integer> takenZones = HeatmapTest.readTakenZones();
        Map<String, Integer> previousVisits = getPreviousCircleVisits();
        Map<String, Integer> monthlyVisits = new HashMap<>();
        for (Zone zone : circleZones) {
            String name = zone.getName();
            int takes = takenZones.getOrDefault(name, 0);
            int previous = previousVisits.getOrDefault(name, 0);
            if (takes > previous) {
                monthlyVisits.put(name, takes - previous);
            }
        }
        return monthlyVisits;
    }
}
