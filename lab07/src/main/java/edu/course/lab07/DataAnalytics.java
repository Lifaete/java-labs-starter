package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    public List<Sample> filterByStatus(List<Sample> samples, SampleStatus status) {
        return samples.stream().filter(sample -> sample.getStatus() == status).toList();
    }

    public List<String> getSortedLabels(List<Sample> samples) {
        return samples.stream().map(Sample::getLabel).map(label -> label.trim().toUpperCase(Locale.ROOT)).sorted().toList();
    }

    public Map<String, Long> countBySource(List<Sample> samples) {
        return samples.stream().collect(Collectors.groupingBy(Sample::getSource, Collectors.counting()));
    }

    public Optional<Sample> findMaxFeatureCount(List<Sample> samples) {
        return samples.stream().max(Comparator.comparingInt(Sample::getFeatureCount));
    }

    public List<Sample> sortSamples(List<Sample> samples) {
        return samples.stream().sorted(Comparator.comparing(Sample::getSource).thenComparingInt(Sample::getFeatureCount)).toList();
    }
}
