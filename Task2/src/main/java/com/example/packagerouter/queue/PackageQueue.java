package com.example.packagerouter.queue;

import com.example.packagerouter.model.PackageItem;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;

public final class PackageQueue {
    private final PriorityQueue<QueuedPackage> queue = new PriorityQueue<>(
            Comparator.comparingInt((QueuedPackage item) -> item.packageItem().priority())
                    .reversed()
                    .thenComparingLong(QueuedPackage::sequence));
    private final Set<String> acceptedIds = new HashSet<>();
    private long nextSequence;

    public boolean enqueue(PackageItem packageItem) {
        if (packageItem == null || !acceptedIds.add(packageItem.id())) {
            return false;
        }
        queue.add(new QueuedPackage(packageItem, nextSequence++));
        return true;
    }

    public Optional<PackageItem> dequeue() {
        QueuedPackage next = queue.poll();
        return next == null ? Optional.empty() : Optional.of(next.packageItem());
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    private record QueuedPackage(PackageItem packageItem, long sequence) {
    }
}