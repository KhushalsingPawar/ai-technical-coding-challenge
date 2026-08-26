package com.example.packagerouter;

import com.example.packagerouter.belt.BeltAssigner;
import com.example.packagerouter.input.PackageInputProcessor;
import com.example.packagerouter.metrics.ThroughputMetrics;
import com.example.packagerouter.queue.PackageQueue;
import com.example.packagerouter.service.PackageRouter;

import java.util.List;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        ThroughputMetrics metrics = new ThroughputMetrics();
        PackageRouter router = new PackageRouter(
                new PackageQueue(), new BeltAssigner(List.of("BELT-1", "BELT-2")), metrics, System.out::println);
        new PackageInputProcessor(router, System.out::println).acceptLines(List.of(
                "PKG-100,10", "PKG-200,90", "PKG-100,10", "PKG-300,90", "bad-input", "PKG-400,0"));
        router.processAll();
        System.out.println("THROUGHPUT processed=" + metrics.processedCount());
    }
}