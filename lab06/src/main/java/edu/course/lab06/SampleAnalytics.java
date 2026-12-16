package edu.course.lab06;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Comparator;

public final class SampleAnalytics {

    public Map<SampleStatus, Integer> countByStatus(List<Sample> samples) {
        Map<SampleStatus, Integer> counts = new HashMap<>();
        for (Sample sample : samples) {
            SampleStatus status = sample.getStatus();
            counts.put(status, counts.getOrDefault(status, 0) + 1);
        }
        return counts;
    }

    public Set<String> uniqueSources(List<Sample> samples) {
        Set<String> sources = new HashSet<>();

        for (Sample sample : samples) {
            sources.add(sample.getSource());
        }
        return sources;
    }

    public List<Sample> sortSamples(List<Sample> samples) {
        List<Sample> sorted = new ArrayList<>(samples);

        Comparator<Sample> comparator = Comparator.comparingInt((Sample sample) -> sample.getFeatureCount()).thenComparing(sample -> sample.getId());
        sorted.sort(comparator);
        return sorted;
    }
}

