package edu.course.lab04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SampleIdTest {

    @Test
    void equalIdsHaveSameHashCode() {
        SampleId first = new SampleId("MNIST", 1);
        SampleId second = new SampleId("MNIST", 1);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentDatasetNamesAreNotEqual() {
        SampleId first = new SampleId("MNIST", 1);
        SampleId second = new SampleId("CIFAR", 1);

        assertNotEquals(first, second);
    }

    @Test
    void differentObservationNumbersAreNotEqual() {
        SampleId first = new SampleId("MNIST", 1);
        SampleId second = new SampleId("MNIST", 2);

        assertNotEquals(first, second);
    }

    @Test
    void comparisonWithNullReturnsFalse() {
        SampleId id = new SampleId("MNIST", 1);

        assertFalse(id.equals(null));
    }

    @Test
    void comparisonWithAnotherTypeReturnsFalse() {
        SampleId id = new SampleId("MNIST", 1);

        assertFalse(id.equals("MNIST"));
    }

    @Test
    void sameInstanceIsEqualToItself() {
        SampleId id = new SampleId("MNIST", 1);

        assertEquals(id, id);
    }
}
