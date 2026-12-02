package fi.vesas.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public final class Day2 {

    public Day2() {}

    private static String waypoints = "roygbv";
    private static int waypointsLen = waypoints.length();

    private static void doit1(final String fileName) throws IOException {
        final String program = readProgram(fileName);
        programDistance(program);
    }
 
    private static void doit2(final String fileName) throws IOException {
        String program = readProgram(fileName);
        program = arrangeProgramForMaxDistance(program);
        programDistance(program);
    }

    private static char bestInstruction(char currentChar, int [] waypoint_counts) {

        if(currentChar == 'r') {
            if(waypoint_counts[0] > 0)
                return 'r';
            if(waypoint_counts[5] > 0)
                return 'v';
            if(waypoint_counts[4] > 0)
                return 'b';
            if(waypoint_counts[3] > 0)
                return 'g';
            if(waypoint_counts[2] > 0)
                return 'y';
            if(waypoint_counts[1] > 0)
                return 'o';
        }
        if(currentChar == '0') {
            if(waypoint_counts[0] > 0)
                return 'r';
            if(waypoint_counts[5] > 0)
                return 'v';
            if(waypoint_counts[4] > 0)
                return 'b';
            if(waypoint_counts[3] > 0)
                return 'g';
            if(waypoint_counts[2] > 0)
                return 'y';
            if(waypoint_counts[1] > 0)
                return 'o';
        } 
    }

    private static String arrangeProgramForMaxDistance(final String program) {

        int [] waypoint_counts = new int[waypointsLen];

        for(int i = 0; i < program.length(); i++) {
            char instruction = program.charAt(i);

            if(instruction == 'r')
                waypoint_counts[0]++;
            else if(instruction == 'o')
                waypoint_counts[1]++;
            else if(instruction == 'y')
                waypoint_counts[2]++;
            else if(instruction == 'g')
                waypoint_counts[3]++;
            else if(instruction == 'b')
                waypoint_counts[4]++;
            else if(instruction == 'v')
                waypoint_counts[5]++;
        }

        char currentChar = program.charAt(0);
        

        StringBuilder builder = new StringBuilder(program.length());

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
