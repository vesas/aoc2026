package fi.vesas.aoc2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

public class Day2Tests {
    

    @Test
    public void test1() {

        Day2 day2 = new Day2();

        // private static String waypoints = "roygbv";
        int distanceTo1 = day2.distance(0,'r');
        assertEquals(6, distanceTo1);
        
        int distanceTo2 = day2.distance(1,'y');
        assertEquals(1, distanceTo2);
        
        int distanceTo3 = day2.distance(1,'r');
        assertEquals(5, distanceTo3);

    }
}
