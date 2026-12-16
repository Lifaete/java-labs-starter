package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;
import java.util.ArrayList;

class SampleAnalyticsTest {

    @Test
    void countsSamplesByStatus() {
        SampleAnalytics analytics = new SampleAnalytics();

        List<Sample> samples = List.of(
                new Sample("S1", "redbull", "camera", 5, SampleStatus.READY),
                new Sample("S2", "mercedes", "sensor", 3, SampleStatus.DONE),
                new Sample("S3", "ferrari", "camera", 4, SampleStatus.READY),
                new Sample("S4", "mclaren", "sensor", 6, SampleStatus.IN_PROGRESS)
        );

        Map<SampleStatus, Integer> result = analytics.countByStatus(samples);

        assertEquals(2, result.get(SampleStatus.READY));
        assertEquals(1, result.get(SampleStatus.DONE));
        assertEquals(1, result.get(SampleStatus.IN_PROGRESS));
        assertEquals(3, result.size());
    }

    @Test
    void returnEmptyMapForEmptyList() {
        SampleAnalytics analytics = new SampleAnalytics();

        List<Sample> samples = List.of();

        Map<SampleStatus, Integer> result = analytics.countByStatus(samples);

        assertTrue(result.isEmpty());
    }

    @Test
    void doesNotIncludeAbsentStatuses() {
        SampleAnalytics analytics = new SampleAnalytics();

        List<Sample> samples = List.of(new Sample("S1", "williams", "camera", 5, SampleStatus.READY));

        Map<SampleStatus, Integer> result = analytics.countByStatus(samples);

        assertEquals(1, result.size());
        assertFalse(result.containsKey(SampleStatus.DONE));
        assertFalse(result.containsKey(SampleStatus.IN_PROGRESS));
    }

    @Test
    void returnsUniqueSources() {
        SampleAnalytics analytics = new SampleAnalytics();

        List<Sample> samples = List.of(
                new Sample("S1", "racingbulls", "camera", 5, SampleStatus.READY),
                new Sample("S2", "alpine", "sensor", 3, SampleStatus.DONE),
                new Sample("S3", "haas", "camera", 4, SampleStatus.READY),
                new Sample("S4", "audi", "file", 6, SampleStatus.IN_PROGRESS)
        );

        Set<String> result = analytics.uniqueSources(samples);

        assertEquals(Set.of("camera", "sensor", "file"), result);
        assertEquals(3, result.size());
    }

    @Test
    void returnsEmpetySetForEmpetyList() {
        SampleAnalytics analytics = new SampleAnalytics();
        List<Sample> samples = List.of();
        Set<String> result = analytics.uniqueSources(samples);

        assertTrue(result.isEmpty());
    }

    @Test
    void doesNotDuplicateSameSource() {
        SampleAnalytics analytics = new SampleAnalytics();

        List<Sample> samples = List.of(
                new Sample("S1", "astonmartin", "camera", 5, SampleStatus.READY),
                new Sample("S2", "cadillac", "camera", 3, SampleStatus.DONE)
        );

        Set<String> result = analytics.uniqueSources(samples);

        assertEquals(Set.of("camera"), result);
    }

    @Test
    void sortsByFeatureCount() {
        SampleAnalytics analytics = new SampleAnalytics();

        Sample s1 = new Sample("S1", "STR", "camera", 5, SampleStatus.READY);
        Sample s2 = new Sample("S2", "COL", "sensor", 3, SampleStatus.DONE);
        Sample s3 = new Sample("S3", "LAW", "camera", 7, SampleStatus.READY);

        List<Sample> samples = List.of(s1, s2, s3);
        List<Sample> result = analytics.sortSamples(samples);

        assertEquals(List.of(s2, s1, s3), result);
    }

    @Test
    void sortsByIdWhenFeatureCountIsEqual() {
        SampleAnalytics analytics = new SampleAnalytics();

        Sample s1 = new Sample("S1", "PER", "camera", 5, SampleStatus.READY);
        Sample s2 = new Sample("S2", "NOR", "sensor", 7, SampleStatus.DONE);
        Sample s3 = new Sample("S3", "SAI", "camera", 5, SampleStatus.READY);

        List<Sample> samples = List.of(s1, s2, s3);
        List<Sample> result = analytics.sortSamples(samples);

        assertEquals(List.of(s1, s3, s2), result);
    }

    @Test
    void doesNotChangeOriginalList() {
        SampleAnalytics analytics = new SampleAnalytics();

        Sample s1 = new Sample("S1", "ALO", "camera", 5, SampleStatus.READY);
        Sample s2 = new Sample("S2", "GAS", "sensor", 7, SampleStatus.DONE);
        Sample s3 = new Sample("S3", "BOT", "camera", 5, SampleStatus.READY);

        List<Sample> samples = new ArrayList<>(List.of(s1, s2, s3));
        List<Sample> result = analytics.sortSamples(samples);

        assertEquals(List.of(s1, s2, s3), samples);
        assertEquals(List.of(s1, s3, s2), result);
        assertNotSame(samples, result);
    }

    @Test
    void returnsEmptyListForEmptyList() {
        SampleAnalytics analytics = new SampleAnalytics();
        List<Sample> samples = List.of();
        List<Sample> result = analytics.sortSamples(samples);

        assertTrue(result.isEmpty());
    }
}
