package org.owodigi.stream;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Clarifying questions:
 *  * How long running will this process be?
 *  * Can we expect the number of id to be held in memory or might we run out of memory if we try
 *  to hold all the numbers?
 *  * Does this have to persist seeen numbers if the service restarts
 *  * Will this service be called by multiple threads?
 *  * Does sit have to be realtime or can it be eventually consistent?
 *
 *  Data Structures:
 *  I would store the numbers in two sets, linked hash set and a duplicates regular set.
 *      check dups, if it is there, skip.
 *      Check if it is in unique, if so, remove it from the unique set and move it to the dups;
 *      otherwise, add it to the unique set.
 *
 *  Analysis:
 *  processing
 *      post - O(1)
 *      getEarliestSingleVisit - O(1)
 *
 *
 */
public class FirstUnique {
    private final LinkedHashSet<Integer> unique = new LinkedHashSet<>();
    private final Set<Integer> duplicates = new HashSet<>();

    /**
     * Add id to the stream
     * @param id
     */
    public void post(final int id) {
        if (duplicates.contains(id)) {
            return;
        }
        if (unique.contains(id)) {
            unique.remove(id);
            duplicates.add(id);
        } else {
            unique.add(id);
        }
    }

    /**
     * Return the earliest id that has been posted exactly once
     * return -1 if none exists
     * @return
     */
    public int getEarliestSingleVisit() {
        return unique.isEmpty() ? -1 : unique.getFirst();
    }

    public static void main(String[] args) {
        final FirstUnique app = new FirstUnique();
        app.post(1);
        app.post(3);
        System.out.println(app.getEarliestSingleVisit());

        app.post(1);
        app.post(5);
        System.out.println(app.getEarliestSingleVisit());

        app.post(3);
        System.out.println(app.getEarliestSingleVisit());

        app.post(5);
        System.out.println(app.getEarliestSingleVisit());
    }
}
