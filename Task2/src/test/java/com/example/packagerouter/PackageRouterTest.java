package com.example.packagerouter;

import com.example.packagerouter.belt.BeltAssigner;
import com.example.packagerouter.input.PackageInputProcessor;
import com.example.packagerouter.metrics.ThroughputMetrics;
import com.example.packagerouter.model.PackageItem;
import com.example.packagerouter.queue.PackageQueue;
import com.example.packagerouter.service.PackageRouter;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PackageRouterTest {
    private final List<String> output = new ArrayList<>();
    private final ThroughputMetrics metrics = new ThroughputMetrics();
    private final PackageRouter router = new PackageRouter(
            new PackageQueue(), new BeltAssigner(List.of("A", "B")), metrics, output::add);

    @Test
    void basicEnqueueAndDequeue() {
        assertTrue(router.enqueue(new PackageItem("one", 1)));
        assertEquals("one", router.processAll().get(0).packageItem().id());
        assertTrue(output.get(0).startsWith("ENQUEUE"));
        assertTrue(output.get(1).startsWith("DEQUEUE"));
    }

    @Test
    void higherPriorityIsProcessedFirst() {
        router.enqueue(new PackageItem("low", 10));
        router.enqueue(new PackageItem("high", 90));
        assertEquals(List.of("high", "low"), ids(router.processAll()));
    }

    @Test
    void equalPriorityUsesEnqueueOrder() {
        router.enqueue(new PackageItem("first", 50));
        router.enqueue(new PackageItem("second", 50));
        assertEquals(List.of("first", "second"), ids(router.processAll()));
    }

    @Test
    void duplicatesBeforeProcessingAreIgnored() {
        assertTrue(router.enqueue(new PackageItem("same", 10)));
        assertFalse(router.enqueue(new PackageItem("same", 99)));
        assertEquals(1, router.processAll().size());
    }

    @Test
    void duplicatesAfterProcessingAreIgnored() {
        router.enqueue(new PackageItem("same", 10));
        router.processAll();
        assertFalse(router.enqueue(new PackageItem("same", 10)));
        assertEquals(1, metrics.processedCount());
    }

    @Test
    void retryDoesNotCreateDuplicateProcessing() {
        router.enqueue(new PackageItem("retry", 20));
        assertFalse(router.enqueue(new PackageItem("retry", 20)));
        assertEquals(1, router.processAll().size());
    }

    @Test
    void emptyInputProducesNoAssignments() {
        assertTrue(router.processAll().isEmpty());
        assertEquals(0, metrics.processedCount());
    }

    @Test
    void invalidPackageDataIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new PackageItem("", 1));
        assertThrows(IllegalArgumentException.class, () -> new PackageItem("bad", 101));
        PackageInputProcessor input = new PackageInputProcessor(router, output::add);
        input.acceptLines(List.of("broken", "valid,25", "also-valid,not-a-number"));
        assertEquals(1, router.processAll().size());
        assertEquals(2, output.stream().filter(line -> line.startsWith("INVALID")).count());
    }

    @Test
    void throughputCountsSuccessfulAssignmentsOnly() {
        router.enqueue(new PackageItem("a", 1));
        router.enqueue(new PackageItem("a", 1));
        router.enqueue(new PackageItem("b", 1));
        router.processAll();
        assertEquals(2, metrics.processedCount());
    }

    @Test
    void beltAssignmentIsDeterministicRoundRobin() {
        router.enqueue(new PackageItem("a", 1));
        router.enqueue(new PackageItem("b", 1));
        router.enqueue(new PackageItem("c", 1));
        assertEquals(List.of("A", "B", "A"), router.processAll().stream()
                .map(assignment -> assignment.belt()).toList());
    }

    @Test
    void queueReportsDuplicateAndSizeCorrectly() {
        PackageQueue queue = new PackageQueue();
        assertTrue(queue.enqueue(new PackageItem("a", 1)));
        assertFalse(queue.enqueue(new PackageItem("a", 1)));
        assertEquals(1, queue.size());
        assertEquals("a", queue.dequeue().orElseThrow().id());
        assertTrue(queue.isEmpty());
    }

    @Test
    void endToEndScenarioHasReadableDeterministicEvents() {
        new PackageInputProcessor(router, output::add).acceptLines(List.of("p1,10", "p2,80", "p1,10"));
        router.processAll();
        assertEquals(List.of("ENQUEUE id=p1 priority=10", "ENQUEUE id=p2 priority=80",
                "DUPLICATE id=p1", "DEQUEUE id=p2 priority=80", "ASSIGNED BELT A id=p2",
                "DEQUEUE id=p1 priority=10", "ASSIGNED BELT B id=p1"), output);
    }

    private static List<String> ids(List<com.example.packagerouter.model.PackageAssignment> assignments) {
        return assignments.stream().map(assignment -> assignment.packageItem().id()).toList();
    }
}