package net.ryanryan.loganalyzer;

import java.io.*;
import java.nio.file.*;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

public class Main {
  public static void main(String[] args) throws Exception {
    if (args.length == 0) {
      System.err.println("Usage: log-analyzer <path-to-logdir>");
      System.exit(1);
    }
    Path dir = Paths.get(args[0]);
    var counts = new ConcurrentHashMap<String, AtomicLong>();

    // Try virtual threads (JDK 21+) for lots of small I/O tasks:
    try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
      try (Stream<Path> files = Files.list(dir)) {
        files.filter(Files::isRegularFile).forEach(p -> exec.submit(() -> analyzeFile(p, counts)));
      }
    }

    // Print basic summary (top 10 keys)
    counts.entrySet().stream()
        .map(e -> Map.entry(e.getKey(), e.getValue().get()))
        .sorted((a,b) -> Long.compare(b.getValue(), a.getValue()))
        .limit(10)
        .forEach(e -> System.out.println(e.getKey() + " = " + e.getValue()));
  }

  static void analyzeFile(Path p, ConcurrentHashMap<String, AtomicLong> counts) {
    try (BufferedReader br = Files.newBufferedReader(p)) {
      for (String line; (line = br.readLine()) != null; ) {
        if (line.contains("ERROR")) {
          counts.computeIfAbsent("ERROR", k -> new AtomicLong()).incrementAndGet();
        }
        // extend with regex categories, e.g. error code extraction
      }
    } catch (IOException e) {
      System.err.println("Failed " + p + " : " + e);
    }
  }
}