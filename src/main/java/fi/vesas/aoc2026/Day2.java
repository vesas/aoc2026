package fi.vesas.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Day2 {

    public Day2() {}

    private static String waypoints = "roygbv";
    private static int waypointsLen = waypoints.length();

    private static int waypointIndex(char c) {
        int i = switch (c) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default  -> -1;
        };
        
        return i;
    }

    private static int previousIndex(int index) {
        return index > 0 ? index - 1 : 5;
    }

    private static void doit1(final String fileName) throws IOException {
        final String program = readProgram(fileName);
        programDistance(program);
    }
 
    private static void doit2(final String fileName) throws IOException {
        String program = readProgram(fileName);
        program = arrangeProgramForMaxDistance(program);

        System.out.println("rearranged program: " + program);
        programDistance(program);
    }

    private static char bestInstruction(char currentChar, int [] waypointCounts) {

        int bestIndex = waypointIndex(currentChar);

        for(int i = 0; i < waypointsLen; i++) {
            if(waypointCounts[bestIndex] > 0) {
                return waypoints.charAt(bestIndex);
            }

            // the next best index is the previous
            bestIndex = previousIndex(bestIndex);
        }

        // no more best instructions found
        return '-';
    }

    private static String arrangeProgramForMaxDistance(final String program) {

        int [] waypointCounts = new int[waypointsLen];

        for(int i = 0; i < program.length(); i++) {
            char instruction = program.charAt(i);

            if(instruction == 'r')
                waypointCounts[0]++;
            else if(instruction == 'o')
                waypointCounts[1]++;
            else if(instruction == 'y')
                waypointCounts[2]++;
            else if(instruction == 'g')
                waypointCounts[3]++;
            else if(instruction == 'b')
                waypointCounts[4]++;
            else if(instruction == 'v')
                waypointCounts[5]++;
        }

        //char currentChar = program.charAt(0);
        char currentChar = 'r'; // robot starts with red waypoint
        
        StringBuilder builder = new StringBuilder(program.length());

        char best = bestInstruction(currentChar, waypointCounts);

        while(best != '-') {
            builder.repeat(best, waypointCounts[waypointIndex(best)]);

            // this instruction is spent, mark it zero
            waypointCounts[waypointIndex(best)] = 0;
            currentChar = best;
            best = bestInstruction(currentChar, waypointCounts);
        }
        

        return builder.toString();
    }

    private static String readProgram(final String fileName) throws IOException {
        Path path = Path.of(fileName);
        return Files.readString(path);
    }

    private static void programDistance(final String program) throws IOException {
        
        int distance = 0;

        for(int i = 0; i < program.length(); i++) {
            char currentInstruction = program.charAt(i);

            distance += distance(distance, currentInstruction);
        }

        System.out.println("distance: " + distance);
    }

    // returns distance to next waypoint
    public static int distance(int currentPos, char destWaypoint) {
        int currentWaypointIndex = currentPos % waypointsLen;
        char currentWaypoint = waypoints.charAt(currentWaypointIndex);

        // move to the next 
        if(currentWaypoint == destWaypoint)
            return waypointsLen;

        int distance = 0;
        while(currentWaypoint != destWaypoint) {
            currentPos++;
            distance++;
            currentWaypointIndex = currentPos % waypointsLen;
            currentWaypoint = waypoints.charAt(currentWaypointIndex);

            if(currentWaypoint == destWaypoint)
                return distance;
        }

        return distance;

    }

    public static void main(String[] args) throws IOException {


        final String fileName = "src/main/resources/day2input";
        Day2.doit2(fileName);
    }
}
