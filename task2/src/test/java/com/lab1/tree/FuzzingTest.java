package com.lab1.tree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Random;

import org.junit.jupiter.api.Test;

public class FuzzingTest {
    @Test
    void FuzzTest() {
        FibonacciHeap heap = new FibonacciHeap();
        Random random = new Random();

        for (int i = 0; i < 10000; i++) {
            if (random.nextBoolean()) {
                heap.insert(random.nextInt(100));
            } else {
                FibonacciHeapNode minBefore = heap.findMin();
                FibonacciHeapNode extracted = heap.extractMin();

                if (minBefore == null) {
                    assertNull(extracted);
                } else {
                    assertNotNull(extracted);
                    assertEquals(minBefore.key, extracted.key);
                }
            }
        }
    }
}
