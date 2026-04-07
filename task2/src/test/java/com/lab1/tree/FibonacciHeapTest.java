package com.lab1.tree;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class FibonacciHeapTest {

    @Test
    void testInsertSingle() {
        FibonacciHeap heap = new FibonacciHeap();
        heap.insert(1);

        FibonacciHeapNode min = heap.findMin();
        assertNotNull(min);
        assertEquals(1, min.key);
    }

    @Test
    void testInsertMultiple() {
        FibonacciHeap heap = new FibonacciHeap();
        heap.insert(2);
        heap.insert(1);
        heap.insert(5);

        FibonacciHeapNode min = heap.findMin();
        assertNotNull(min);
        assertEquals(1, min.key);
    }


    @Test
    void testExtractMin() {
        FibonacciHeap heap = new FibonacciHeap();
        heap.insert(2);
        heap.insert(1);
        heap.insert(5);

        FibonacciHeapNode min = heap.extractMin();
        assertNotNull(min);
        assertEquals(1, min.key);

        min = heap.findMin();
        assertNotNull(min);
        assertEquals(2, min.key);
    }

    @Test
    void testExtractMinFromSingleRoot() {
        FibonacciHeap heap = new FibonacciHeap();
        heap.insert(1);
        
        FibonacciHeapNode min = heap.extractMin();
        assertNotNull(min);
    }

    @Test
    void testExtractMinFromEmptyHeap() {
        FibonacciHeap heap = new FibonacciHeap();
        
        FibonacciHeapNode min = heap.extractMin();
        assertNull(min);
    }

    @Test
    void testExtractConsolidation() {
        FibonacciHeap heap = new FibonacciHeap();
    
        heap.insert(7);
        heap.insert(3);
        heap.insert(18);
        heap.insert(38);
        heap.insert(24);
        heap.insert(17);
        heap.insert(23);
        heap.insert(21);
    
        heap.extractMin();
    
        FibonacciHeapNode root = heap.findMin();
        assertNotNull(root);
    
        Set<Integer> degrees = new HashSet<>();
        FibonacciHeapNode current = root;
    
        do {
            assertTrue(degrees.add(current.degree));
    
            int childCount = countChildren(current);
            assertEquals(childCount, current.degree);
    
            checkHeapOrder(current);
    
            current = current.right;
        } while (current != root);
    }
    
    private int countChildren(FibonacciHeapNode node) {
        if (node.child == null) return 0;
    
        int count = 0;
        FibonacciHeapNode child = node.child;
    
        do {
            count++;
            child = child.right;
        } while (child != node.child);
    
        return count;
    }
    
    private void checkHeapOrder(FibonacciHeapNode node) {
        if (node.child == null) return;
    
        FibonacciHeapNode child = node.child;
    
        do {
            assertTrue(node.key <= child.key);
            checkHeapOrder(child);
            child = child.right;
        } while (child != node.child);
    }
}