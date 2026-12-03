package fi.vesas.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3 {
    
    private static List<String> readInput(final String fileName) throws IOException {
        Path path = Path.of(fileName);
        return Files.readAllLines(path);
    }

    private static void doit1(final String fileName) throws IOException {
        final List<String> input = readInput(fileName);
        int qwe = 0;

        ForestMap fmap = new ForestMap(input);

        int count = 0;

        for(int y = 0; y < fmap.getMapSizeY(); y++) {
            for(int x = 0; x < fmap.getMapSizeX(); x++) {
                count += fmap.countSquaresFrom(x, y);
            }
        }

        System.out.println("Count: " + count);
    }

    private static void doit2(final String fileName) throws IOException {
        final List<String> input = readInput(fileName);
        int qwe = 0;

        ForestMap fmap = new ForestMap(input);

        int count = 0;

        for(int y = 0; y < fmap.getMapSizeY(); y++) {
            for(int x = 0; x < fmap.getMapSizeX(); x++) {
                count += fmap.countSquaresFromWithRotation(x, y);
            }
        }

        System.out.println("Count: " + count);
    }


    public static class ForestMap {

        private boolean[][] map = null;
        private int map_size_x;
        private int map_size_y;

        public int getMapSizeX() {
            return map_size_x;
        }

        public int getMapSizeY() {
            return map_size_y;
        }
        
        public ForestMap(final List<String> input) {

            map_size_x = input.get(0).trim().length();
            map_size_y = input.size();
            map = new boolean[map_size_x][map_size_y];
        
            for(int y = 0; y < map_size_y; y++) {
                String line = input.get(y);

                for(int x = 0; x < map_size_x; x++) {

                    if(line.charAt(x) == '#')
                        setValueAt(x, y, true);
                    else
                        setValueAt(x, y, false);
                }
            }
        }


        public void setValueAt(int x, int y, boolean value) {
            map[y][x] = value;
        }

        public boolean forestAt(int x, int y) {
            if(x < 0 || y < 0) {
                return false;
            }
            if(x >= map_size_x || y >= map_size_y)  {
                return false;
            }
            return map[y][x];
        }

        // count starting from location, only to the right and down
        public int countSquaresFrom(final int x, final int y) {

            // if no forest at x,y there cannot be a match
            if(!forestAt(x, y)) {
                return 0;
            }

            int count = 0;
            for(int i = x + 1; i < map_size_x; i++) {
                if(forestAt(i, y)) {
                    // this needs to match distance to the query in x direction
                    int distanceDown = i - x;

                    // we need two matches down, one starting from x,y other from i,y.
                    // because it has to be a square (equal length sides)
                    if(forestAt(x, y + distanceDown) && forestAt(i, y + distanceDown)) {
                        count++;
                    }
                }
            }

            return count;
        }

        // count starting from location, only to the right and down
        public int countSquaresFromWithRotation(final int x, final int y) {

            // if no forest at x,y there cannot be a match
            if(!forestAt(x, y)) {
                return 0;
            }

            int count = 0;

            for(int xCounter = x + 1; xCounter < map_size_x; xCounter++) {
                for(int yCounter = y; yCounter < map_size_y; yCounter++) {
            
                    if(forestAt(xCounter, yCounter)) {
                    
                        int distX = xCounter - x;
                        int distY = yCounter - y;

                        // first is the starting points "mirror" 
                        int firstX = x - distY;
                        int firstY = y + distX;

                        // second is the x/y counter points "mirror" 
                        int secondX = xCounter - distY;
                        int secondY = yCounter + distX;

                        if(forestAt(firstX, firstY) && forestAt(secondX, secondY)) {
                            count++;
                        }
                    }
                }
            }

            return count;
        }
    }

    public static void main(String[] args) throws IOException {

        final String fileName = "src/main/resources/day3input";
        Day3.doit1(fileName);
        Day3.doit2(fileName);
    }
}
