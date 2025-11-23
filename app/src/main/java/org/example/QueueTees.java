package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple queue that stores Cutie objects.
 * Uses an ArrayList "under the hood" with a fixed capacity.
 */
public class QueueTees {

    private final int capacity;
    private final List<Cutie> items;

    /**
     * Default constructor with a reasonable capacity.
     */
    public QueueTees() {
        this(10);
    }

    /**
     * Constructor that allows you to set the capacity.
     *
     * @param capacity maximum number of Cutie objects the queue can hold
     */
    public QueueTees(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be greater than zero");
        }
        this.capacity = capacity;
        this.items = new ArrayList<>(capacity);
    }

    /**
     * Add a Cutie to the back of the queue.
     * If the queue is full, prints a message and leaves the queue unchanged.
     *
     * @param cutie the Cutie to enqueue
     */
    public void enqueue(Cutie cutie) {
        if (cutie == null) {
            throw new IllegalArgumentException("cutie cannot be null");
        }
        if (isFull()) {
            System.out.println("Queue is full! Cannot enqueue: " + cutie.description());
            return;
        }
        items.add(cutie);
    }

    /**
     * Remove and return the Cutie at the front of the queue.
     * If the queue is empty, prints a message and returns null.
     *
     * @return the front Cutie or null if queue is empty
     */
    public Cutie dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Nothing to dequeue.");
            return null;
        }
        // FIFO: remove index 0
        return items.remove(0);
    }

    /**
     * Look at the front Cutie without removing it.
     *
     * @return the front Cutie or null if queue is empty
     */
    public Cutie peek() {
        if (isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    /**
     * @return how many elements are currently in the queue
     */
    public int size() {
        return items.size();
    }

    /**
     * @return true if there are no elements in the queue
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * @return true if the queue has reached its maximum capacity
     */
    public boolean isFull() {
        return items.size() >= capacity;
    }

    /**
     * @return the maximum capacity of this queue
     */
    public int getCapacity() {
        return capacity;
    }
}
