package com.can25.reader;

import com.can25.DTO.SpectatorDTO;
import com.can25.DTO.SeatLocationDTO;
import org.springframework.batch.item.xml.StaxEventItemReader;
import org.springframework.batch.item.xml.builder.StaxEventItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;  // ✅ CORRECTION : ClassPathResource
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class SpectatorXmlReader {

    @Bean
    public StaxEventItemReader<SpectatorDTO> xmlReader() {
        return new StaxEventItemReaderBuilder<SpectatorDTO>()
                .name("spectatorXmlReader")

                .resource(new ClassPathResource("input/json/xml/spectators.xml"))
                .addFragmentRootElements("spectatorEntry")
                .unmarshaller(spectatorMarshaller())
                .build();
    }

    @Bean
    public Jaxb2Marshaller spectatorMarshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setClassesToBeBound(SpectatorDTO.class, SeatLocationDTO.class);
        return marshaller;
    }
}
