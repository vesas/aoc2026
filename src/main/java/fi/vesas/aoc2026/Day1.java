package fi.vesas.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public final class Day1 {

    private Day1() {}
 
    public static class Data {
        public String key;
        public int count;

        public Data(String key, int count) {
            this.key = key;
            this.count = count;
        }

        public void increment() { this.count++; }
    }

    private static void doit(final String fileName, Comparator<Data> comparator) throws IOException {
        
        Path path = Path.of(fileName);

        List<String> lines = Files.readAllLines(path);
        
        PriorityQueue<Data> queue = new PriorityQueue<>(comparator);
        Map<String, Data> buckets = new HashMap<>();

        for(String value : lines) {

            value = value.trim();
            Data bucketData = buckets.get(value);
            
            if(bucketData != null) {
                bucketData.increment();
            }
            else {
                buckets.put(value, new Data(value, 1));
            }
        }

        for(Map.Entry<String, Data> entry : buckets.entrySet()) {
            queue.add(entry.getValue());
        }

        Data first = queue.poll();
        Data second = queue.poll();
        Data third = queue.poll();

        long result = Integer.parseInt(first.key) * Integer.parseInt(second.key) * Integer.parseInt(third.key);

        System.out.println("result: " + result);
    }

    public static void main(String[] args) throws IOException {

        Comparator<Data> comparator = (Data d1, Data d2) -> {
            if(d1.count < d2.count) {
                    return 1;
                }
                else if(d1.count > d2.count) {
                    return -1;
                }
                return 0;
        };

        final String fileName = "src/main/resources/day1input";
        Day1.doit(fileName, comparator);
        Day1.doit(fileName, comparator.reversed());
    }
}
