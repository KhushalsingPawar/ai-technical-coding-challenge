package com.example.packagerouter.input;

import com.example.packagerouter.model.PackageItem;
import com.example.packagerouter.service.PackageRouter;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class PackageInputProcessor {
    private final PackageRouter router;
    private final Consumer<String> output;

    public PackageInputProcessor(PackageRouter router, Consumer<String> output) {
        this.router = Objects.requireNonNull(router);
        this.output = Objects.requireNonNull(output);
    }

    public void acceptLines(List<String> lines) {
        if (lines == null) {
            return;
        }
        for (String line : lines) {
            try {
                String[] fields = line == null ? new String[0] : line.split(",", -1);
                if (fields.length != 2) {
                    throw new IllegalArgumentException("expected id,priority");
                }
                router.enqueue(new PackageItem(fields[0].trim(), Integer.parseInt(fields[1].trim())));
            } catch (RuntimeException exception) {
                output.accept("INVALID input=" + String.valueOf(line) + " reason=" + exception.getMessage());
            }
        }
    }
}