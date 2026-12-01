package fi.vesas.aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Day1 {
 
    public static class Data implements Comparable {
        public String key;
        public int count;

        public Data(String key, int count) {
            this.key = key;
            this.count = count;
        }

        public void increment() { this.count++; }

        public int compareTo(Object o) {

            if(o instanceof Data data) {

                if(data.count > this.count) {
                    return 1;
                }
                else if(data.count < this.count) {
                    return -1;
                }
                return 0;
            }

            return 0;
        }
    }

    public static void main(String[] args) throws IOException {
        
        Path path = Path.of("src/main/resources/day1input");

        List<String> lines = Files.readAllLines(path);
        
        PriorityQueue<Data> queue = new PriorityQueue<>();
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
}
