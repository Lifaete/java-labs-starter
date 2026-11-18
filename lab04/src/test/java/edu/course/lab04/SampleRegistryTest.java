
package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SampleRegistryTest {

    @Test
    void addsAndGetsSample() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("MNIST", 1);
        DataSample sample = new DataSample(25.5);

        registry.add(id, sample);

        assertEquals(sample, registry.get(id));
    }

    @Test
    void findsValueUsingAnotherEqualKey() {
        SampleRegistry registry = new SampleRegistry();

        SampleId first = new SampleId("MNIST", 1);
        SampleId second = new SampleId("MNIST", 1);

        DataSample sample = new DataSample(10.5);

        registry.add(first, sample);

        assertEquals(sample, registry.get(second));
    }

    @Test
    void replacesValueWithoutIncreasingSize() {
        SampleRegistry registry = new SampleRegistry();

        SampleId first = new SampleId("MNIST", 1);
        SampleId second = new SampleId("MNIST", 1);

        DataSample oldSample = new DataSample(10.0);
        DataSample newSample = new DataSample(20.0);

        registry.add(first, oldSample);
        registry.add(second, newSample);

        assertEquals(1, registry.size());
        assertEquals(newSample, registry.get(first));
    }

    @Test
    void removesSample() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("MNIST", 1);
        registry.add(id, new DataSample(15.0));

        registry.remove(id);

        assertFalse(registry.contains(id));
        assertEquals(0, registry.size());
    }

    @Test
    void checksPresenceAndSize() {
        SampleRegistry registry = new SampleRegistry();

        SampleId first = new SampleId("MNIST", 1);
        SampleId second = new SampleId("MNIST", 2);

        registry.add(first, new DataSample(10.0));

        assertTrue(registry.contains(first));
        assertFalse(registry.contains(second));
        assertEquals(1, registry.size());
    }


    @Test
    void differentKeysWithSameHashCodeKeepSeparateValues() {
        SampleRegistry registry = new SampleRegistry();

        SampleId first = new SampleId("Aa", 1);
        SampleId second = new SampleId("BB", 1);

        DataSample firstSample = new DataSample(10.0);
        DataSample secondSample = new DataSample(20.0);

        registry.add(first, firstSample);
        registry.add(second, secondSample);

        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, second);

        assertEquals(firstSample, registry.get(first));
        assertEquals(secondSample, registry.get(second));

        assertEquals(2, registry.size());
    }
}
