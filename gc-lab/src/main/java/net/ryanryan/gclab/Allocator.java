package net.ryanryan.gclab;

import java.util.*;

public class Allocator {
  public static void main(String[] args) throws Exception {
    var list = new ArrayList<byte[]>(1_000_000);
    for (int i = 0; i < 1_000_000; i++) {
      list.add(new byte[1024]); // allocate 1KB objects
      if (i % 100_000 == 0) System.out.println("Allocated: " + i);
    }
    System.out.println("Hold to observe heap. Press Enter to exit.");
    System.in.read();
  }
}