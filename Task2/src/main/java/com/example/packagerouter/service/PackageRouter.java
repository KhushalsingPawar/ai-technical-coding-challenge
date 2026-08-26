package com.example.packagerouter.service;

import com.example.packagerouter.belt.BeltAssigner;
import com.example.packagerouter.metrics.ThroughputMetrics;
import com.example.packagerouter.model.PackageAssignment;
import com.example.packagerouter.model.PackageItem;
import com.example.packagerouter.queue.PackageQueue;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class PackageRouter {
    private final PackageQueue queue;
    private final BeltAssigner beltAssigner;
    private final ThroughputMetrics metrics;
    private final Consumer<String> output;

    public PackageRouter(PackageQueue queue, BeltAssigner beltAssigner,
                         ThroughputMetrics metrics, Consumer<String> output) {
        this.queue = Objects.requireNonNull(queue);
        this.beltAssigner = Objects.requireNonNull(beltAssigner);
        this.metrics = Objects.requireNonNull(metrics);
        this.output = Objects.requireNonNull(output);
    }

    public boolean enqueue(PackageItem packageItem) {
        if (packageItem == null) {
            output.accept("INVALID package=null reason=package is required");
            return false;
        }
        if (!queue.enqueue(packageItem)) {
            output.accept("DUPLICATE id=" + packageItem.id());
            return false;
        }
        output.accept("ENQUEUE id=" + packageItem.id() + " priority=" + packageItem.priority());
        return true;
    }

    public List<PackageAssignment> processAll() {
        List<PackageAssignment> assignments = new ArrayList<>();
        while (!queue.isEmpty()) {
            PackageItem packageItem = queue.dequeue().orElseThrow();
            output.accept("DEQUEUE id=" + packageItem.id() + " priority=" + packageItem.priority());
            String belt = beltAssigner.assign(packageItem);
            PackageAssignment assignment = new PackageAssignment(packageItem, belt);
            assignments.add(assignment);
            metrics.recordSuccessfulAssignment();
            output.accept("ASSIGNED BELT " + belt + " id=" + packageItem.id());
        }
        return List.copyOf(assignments);
    }
}