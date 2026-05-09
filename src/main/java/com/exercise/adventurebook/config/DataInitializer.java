package com.exercise.adventurebook.config;

import com.exercise.adventurebook.model.entity.AdventureBook;
import com.exercise.adventurebook.repository.AdventureBookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;

import java.io.IOException;
import java.io.InputStream;

@Configuration
public class DataInitializer {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    @Bean
    CommandLineRunner runner(
            AdventureBookRepository repository,
            ResourcePatternResolver resolver,
            ObjectMapper mapper) {

        return args -> {
            // Path to your folder inside src/main/resources
            String path = "classpath:books/*.json";
            Resource[] resources = resolver.getResources(path);

            for (Resource resource : resources) {
                try (InputStream is = resource.getInputStream()) {
                    System.out.println("Loading data from: " + resource.getFilename());

                    AdventureBook book = mapper.readValue(is, AdventureBook.class);
                    repository.save(book);

                } catch (IOException e) {
                    System.err.println("Failed to load " + resource.getFilename() + ": " + e.getMessage());
                }
            }
            System.out.println("All adventure book files loaded");
        };
    }
}
