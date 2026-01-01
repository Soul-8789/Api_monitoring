package com.synthetic.monitoring.log;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.UUID;

@Component
public class SyntheticLogWriter {

    private static final String BASE_DIR = "logs/synthetics";

    private final ObjectMapper objectMapper;

    public SyntheticLogWriter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public synchronized void write(SyntheticLogEvent event) {

        try {
            String dateDir = LocalDate.now().toString();
            String dirPath = BASE_DIR + "/" + dateDir;

            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = event.getTestId() + "-" + UUID.randomUUID() + ".json";
            File file = new File(dirPath + "/" + fileName);

            try (FileWriter writer = new FileWriter(file)) {
                writer.write(objectMapper.writeValueAsString(event));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
