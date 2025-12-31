package com.can25.Batch;

import com.can25.DTO.SpectatorDTO;
import com.can25.Entity.Spectator;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private SpectatorProcessor processor;

    @Autowired
    private DatabaseWriter writer;

    @Autowired
    @Qualifier("jsonReader")
    private ItemReader<SpectatorDTO> jsonReader;

    @Autowired
    @Qualifier("xmlReader")
    private ItemReader<SpectatorDTO> xmlReader;

    @Bean
    public Step jsonStep() {
        return new StepBuilder("jsonStep", jobRepository)
                .<SpectatorDTO, Spectator>chunk(10, transactionManager)
                .reader(jsonReader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Step xmlStep() {
        return new StepBuilder("xmlStep", jobRepository)
                .<SpectatorDTO, Spectator>chunk(10, transactionManager)
                .reader(xmlReader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job spectatorJob() {
        return new JobBuilder("spectatorJob", jobRepository)
                .start(jsonStep())
                .next(xmlStep())
                .build();
    }
}
