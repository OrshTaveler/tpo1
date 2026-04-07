package com.lab1.tree;

import java.util.*;

class FibonacciHeapNode {
    int key;                  
    int degree;               
    FibonacciHeapNode parent; 
    FibonacciHeapNode child;  
    FibonacciHeapNode left;   
    FibonacciHeapNode right;  
    boolean mark;           

    public FibonacciHeapNode(int key) {
        this.key = key;
        this.degree = 0;
        this.mark = false;
        this.parent = null;
        this.child = null;
        this.left = this;
        this.right = this;
    }
}

class FibonacciHeap {
    private FibonacciHeapNode minNode; 
  
    private int nodeCount;             

    public FibonacciHeap() {
        minNode = null;
        nodeCount = 0;
    }

    public void insert(int key) {
        FibonacciHeapNode node = new FibonacciHeapNode(key);
        if (minNode != null) {
            addToRootList(node); 
            if (key < minNode.key) {
                minNode = node; 
            }
        } else {
            minNode = node; 
        }
        nodeCount++;
    }

    private void addToRootList(FibonacciHeapNode node) {
        node.left = minNode;
        node.right = minNode.right;
        minNode.right.left = node;
        minNode.right = node;
    }

    public FibonacciHeapNode findMin() {
        return minNode;
    }

    public FibonacciHeapNode extractMin() {
        FibonacciHeapNode min = minNode;
        if (min != null) {
            if (min.child != null) {
                addChildrenToRootList(min); 
            }
        
            removeNodeFromRootList(min); 
            if (min == min.right) {
                minNode = null; 
            } 
          	else {
                minNode = min.right;
                consolidate(); 
            }
            nodeCount--;
        }
        return min;
    }

    private void addChildrenToRootList(FibonacciHeapNode min) {
        FibonacciHeapNode child = min.child;
        do {
            FibonacciHeapNode nextChild = child.right;
            child.left = minNode;
            child.right = minNode.right;
            minNode.right.left = child;
            minNode.right = child;
            child.parent = null;
            child = nextChild;
        } while (child != min.child);
    }

    private void removeNodeFromRootList(FibonacciHeapNode node) {
        node.left.right = node.right;
        node.right.left = node.left;
    }

    private void consolidate() {
        int arraySize = ((int) Math.floor(Math.log(nodeCount) / Math.log(2.0))) + 2;
        List<FibonacciHeapNode> array = new ArrayList<>(Collections.nCopies(arraySize, null));
        List<FibonacciHeapNode> rootList = getRootList();

        for (FibonacciHeapNode node : rootList) {
            int degree = node.degree;

            while (array.get(degree) != null) {
                FibonacciHeapNode other = array.get(degree);

                if (node.key > other.key) {
                    FibonacciHeapNode temp = node;
                    node = other;
                    other = temp;
                }

                link(other, node);
                array.set(degree, null);
                degree++;
            }

            array.set(degree, node);
        }

        minNode = null;

        for (FibonacciHeapNode node : array) {
            if (node != null) {
                node.left = node;
                node.right = node;

                if (minNode == null) {
                    minNode = node;
                } else {
                    addToRootList(node);
                    if (node.key < minNode.key) {
                        minNode = node;
                    }
                }
            }
        }
    }

    private List<FibonacciHeapNode> getRootList() {
        List<FibonacciHeapNode> rootList = new ArrayList<>();
        if (minNode != null) {
            FibonacciHeapNode current = minNode;
            do {
                rootList.add(current);
                current = current.right;
            } while (current != minNode);
        }
        return rootList;
    }

    private void link(FibonacciHeapNode y, FibonacciHeapNode x) {

        removeNodeFromRootList(y); 
        y.left = y.right = y;
        y.parent = x;
      	
        if (x.child == null) {
            x.child = y; 
        } else {
            y.right = x.child;
            y.left = x.child.left;
            x.child.left.right = y;
            x.child.left = y;
        }
        x.degree++;
        y.mark = false;
    }
}