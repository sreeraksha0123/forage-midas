package com.jpmc.midascore.component;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Component
public class FileLoader {
    public String[] loadStrings(String filePath) {
        try {
            ClassPathResource resource = new ClassPathResource(filePath);
            List<String> lines = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }
            }
            return lines.toArray(new String[0]);
        } catch (Exception e) {
            throw new RuntimeException("File not found on classpath: " + filePath, e);
        }
    }
}