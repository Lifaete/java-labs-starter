package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {
    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    void handlesEmptyList() {
        List<Sample> samples = List.of();

        assertTrue(analytics.filterByStatus(samples, SampleStatus.READY).isEmpty());
        assertTrue(analytics.getSortedLabels(samples).isEmpty());
        assertTrue(analytics.countBySource(samples).isEmpty());
        assertTrue(analytics.sortSamples(samples).isEmpty());
    }

    @Test
    void handlesSingleElement() {
        Sample sample = new Sample("1", " col ", "camera", 10, SampleStatus.READY);

        List<Sample> samples = List.of(sample);

        assertEquals(List.of(sample), analytics.filterByStatus(samples, SampleStatus.READY));
        assertEquals(List.of("COL"), analytics.getSortedLabels(samples));
        assertEquals(Map.of("camera", 1L), analytics.countBySource(samples));
        assertEquals(Optional.of(sample), analytics.findMaxFeatureCount(samples));
        assertEquals(List.of(sample), analytics.sortSamples(samples));
    }

    @Test
    void filtersSamplesByStatus() {
        Sample first = new Sample("1", "lec", "camera", 10, SampleStatus.READY);
        Sample second = new Sample("2", "ver", "file", 20, SampleStatus.DONE);
        Sample third = new Sample("3", "rus", "camera", 15, SampleStatus.READY);
        Sample fourth = new Sample("4", "str", "file", 5, SampleStatus.IN_PROGRESS);

        List<Sample> samples = List.of(first, second, third, fourth);

        assertEquals(List.of(first, third), analytics.filterByStatus(samples, SampleStatus.READY));
        assertEquals(List.of(second), analytics.filterByStatus(samples, SampleStatus.DONE));
        assertEquals(List.of(fourth), analytics.filterByStatus(samples, SampleStatus.IN_PROGRESS));
    }

    @Test
    void returnsEmptyListWhenStatusDoesNotMatch() {
        Sample sample = new Sample("1", "bor", "camera", 10, SampleStatus.READY);

        assertTrue(analytics.filterByStatus(List.of(sample), SampleStatus.DONE).isEmpty());
    }

    @Test
    void normalizesAndSortsLabels() {
        List<Sample> samples = List.of(
                new Sample("1", " due ", "camera", 10, SampleStatus.READY),
                new Sample("2", "Col", "file", 20, SampleStatus.DONE),
                new Sample("3", "bear", "camera", 15, SampleStatus.READY),
                new Sample("4", " col ", "file", 5, SampleStatus.IN_PROGRESS)
        );

        assertEquals(List.of("BEAR", "COL", "COL", "DUE"), analytics.getSortedLabels(samples));
    }

    @Test
    void countsSamplesBySource() {
        List<Sample> samples = List.of(
                new Sample("1", "ros", "camera", 10, SampleStatus.READY),
                new Sample("2", "web", "file", 20, SampleStatus.DONE),
                new Sample("3", "tsu", "camera", 15, SampleStatus.READY),
                new Sample("4", "hul", "sensor", 5, SampleStatus.IN_PROGRESS)
        );

        assertEquals(Map.of("camera", 2L, "file", 1L, "sensor", 1L), analytics.countBySource(samples));
    }

    @Test
    void findsSampleWithMaximumFeatureCount() {
        Sample first = new Sample("1", "vet", "camera", 10, SampleStatus.READY);
        Sample second = new Sample("2", "sai", "file", 30, SampleStatus.DONE);
        Sample third = new Sample("3", "ric", "camera", 20, SampleStatus.READY);

        Optional<Sample> result = analytics.findMaxFeatureCount(List.of(first, second, third));

        assertTrue(result.isPresent());
        assertEquals(second, result.orElseThrow());
    }

    @Test
    void returnsEmptyOptionalForEmptyList() {
        Optional<Sample> result = analytics.findMaxFeatureCount(List.of());

        assertTrue(result.isEmpty());
    }

    @Test
    void sortsSamplesByTwoKeys() {
        Sample first = new Sample("1", "oco", "file", 30, SampleStatus.READY);
        Sample second = new Sample("2", "alb", "camera", 20, SampleStatus.DONE);
        Sample third = new Sample("3", "nor", "file", 10, SampleStatus.READY);
        Sample fourth = new Sample("4", "kvy", "camera", 5, SampleStatus.IN_PROGRESS);

        List<Sample> samples = List.of(first, second, third, fourth);

        assertEquals(List.of(fourth, second, third, first), analytics.sortSamples(samples));
    }

    @Test
    void preservesOrderWhenBothSortingKeysAreEqual() {
        Sample first = new Sample("1", "bor", "camera", 10, SampleStatus.READY);
        Sample second = new Sample("2", "pia", "camera", 10, SampleStatus.DONE);

        assertEquals(List.of(first, second), analytics.sortSamples(List.of(first, second)));
    }

    @Test
    void doesNotChangeOriginalList() {
        Sample first = new Sample("1", "gas", "file", 30, SampleStatus.READY);
        Sample second = new Sample("2", "laf", "camera", 10, SampleStatus.DONE);

        List<Sample> samples = new ArrayList<>(List.of(first, second));

        List<Sample> original = new ArrayList<>(samples);

        analytics.filterByStatus(samples, SampleStatus.READY);
        assertEquals(original, samples);

        analytics.getSortedLabels(samples);
        assertEquals(original, samples);

        analytics.countBySource(samples);
        assertEquals(original, samples);

        analytics.findMaxFeatureCount(samples);
        assertEquals(original, samples);

        List<Sample> sorted = analytics.sortSamples(samples);
        assertEquals(original, samples);

        assertNotSame(samples, sorted);
    }
}
