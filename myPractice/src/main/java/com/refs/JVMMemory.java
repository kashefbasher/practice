package com.refs;

public class JVMMemory {
    private String name; // Instance variable -> Stored on the Heap
    int score = 100; // Lives on the HEAP inside the JVMMemory object memory block

    public void createObject() {
        // "builder" is a local reference variable -> Stored on the Stack
        // "new StringBuilder()" allocates the actual data -> Stored on the Heap
        StringBuilder builder = new StringBuilder("Hello");
        int x = 50; // 'x' and its value 50 live entirely on the STACK

        int[] numbers = new int[]{1, 2, 3}; // 'numbers' pointer is on the STACK // The actual values [1, 2, 3] reside on the HEAP
    }
}
/*
Regardless of whether an object is referenced by a local variable, an instance variable, or a static variable,
all objects in Java are allocated on the Heap
The String Pool remained in the Heap, where it still resides
*/