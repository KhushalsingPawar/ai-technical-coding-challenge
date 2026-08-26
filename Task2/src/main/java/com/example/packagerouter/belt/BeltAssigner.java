package com.example.packagerouter.belt;

import com.example.packagerouter.model.PackageItem;

import java.util.List;

public final class BeltAssigner {
    private final List<String> belts;
    private int nextBelt;

    public BeltAssigner(List<String> belts) {
        if (belts == null || belts.isEmpty() || belts.stream().anyMatch(belt -> belt == null || belt.isBlank())) {
            throw new IllegalArgumentException("At least one non-blank belt is required");
        }
        this.belts = List.copyOf(belts);
    }

    public String assign(PackageItem packageItem) {
        String belt = belts.get(nextBelt);
        nextBelt = (nextBelt + 1) % belts.size();
        return belt;
    }
}