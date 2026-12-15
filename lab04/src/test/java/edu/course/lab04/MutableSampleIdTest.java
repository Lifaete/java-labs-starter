package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class MutableSampleIdTest {

    @Test
    void changingKeyAfterAddingCanMakeItUnfindable() {
        Map<MutableSampleId, String> map = new HashMap<>();

        MutableSampleId id = new MutableSampleId("A");

        map.put(id, "Наблюдение");

        assertEquals("Наблюдение", map.get(id));

        int oldHashCode = id.hashCode();

        id.setDatasetName("B");

        assertNotEquals(oldHashCode, id.hashCode());
        assertNull(map.get(id));
    }

    private static final class MutableSampleId {
        private String datasetName;

        private MutableSampleId(String datasetName) {
            this.datasetName = datasetName;
        }

        private void setDatasetName(String datasetName) {
            this.datasetName = datasetName;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            MutableSampleId other = (MutableSampleId) obj;
            return Objects.equals(datasetName, other.datasetName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(datasetName);
        }
    }
}