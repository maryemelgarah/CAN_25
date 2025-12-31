package com.can25.reader;

import com.can25.DTO.SpectatorDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.batch.item.json.JacksonJsonObjectReader;
import org.springframework.batch.item.json.JsonItemReader;
import org.springframework.batch.item.json.builder.JsonItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class spectatorJsonReader {

    @Autowired
    private ObjectMapper objectMapper;

    @Bean
    public JsonItemReader<SpectatorDTO> jsonReader() {
        JacksonJsonObjectReader<SpectatorDTO> jsonObjectReader =
                new JacksonJsonObjectReader<>(SpectatorDTO.class);

        // Utiliser l'ObjectMapper configuré
        jsonObjectReader.setMapper(objectMapper);

        return new JsonItemReaderBuilder<SpectatorDTO>()
                .name("spectatorJsonReader")

                .resource(new ClassPathResource("input/json/json/spectators.json"))
                .jsonObjectReader(jsonObjectReader)
                .build();
    }
}