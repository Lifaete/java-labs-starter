package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

public final class SampleFileLoader {
    private static final String EXPECTED_HEADER = "id;label;source;featureCount;status";
    private static final String[] FIELDS = {"id", "label", "source", "featureCount", "status"};

    public LoadResult load(Path path) {
        List<Sample> samples = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();
        List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException | SecurityException cause) {
            throw new DataLoadingException("Cannot read " + path, cause);
        }

        if (lines.isEmpty() || !EXPECTED_HEADER.equals(lines.get(0).trim())) {
            throw new DataLoadingException("Invalid file header", new IllegalArgumentException("Unexpected header"));
        }

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(";", -1);

            if (parts.length != FIELDS.length) {
                errors.add(new ValidationError(i+1, "row", "Expected 5 fields"));
                continue;
            }

            boolean empetyField = false;

            for (int j = 0; j < parts.length; j++) {
                parts[j] = parts[j].trim();
                if (parts[j].isEmpty()) {
                    errors.add(new ValidationError(i+1, FIELDS[j], "Field must not be empety"));
                    empetyField = true;
                    break;
                }
            }

            if (empetyField) {
                continue;
            }

            int featureCount;

            try {
                featureCount = Integer.parseInt(parts[3]);
            } catch (NumberFormatException cause) {
                errors.add(new ValidationError(i+1, "featureCount", "Expected an integer"));
                continue;
            }

            if (featureCount <= 0) {
                errors.add(new ValidationError(i+1, "featureCount", "Feature count must be positive"));
                continue;
            }

            SampleStatus status;

            try {
                status = SampleStatus.valueOf(parts[4].toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException cause) {
                errors.add(new ValidationError(i+1, "status", "Unknown status: " + parts[4]));
                continue;
            }

            Sample sample = new Sample(parts[0].toUpperCase(Locale.ROOT), parts[1], parts[2], featureCount, status);
            samples.add(sample);
        }
        return new LoadResult(samples, errors);
    }
}
