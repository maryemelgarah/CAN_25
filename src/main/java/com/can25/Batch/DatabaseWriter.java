package com.can25.Batch;

import com.can25.Entity.Spectator;
import com.can25.Repository.SpectatorRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DatabaseWriter implements ItemWriter<Spectator> {

    @Autowired
    private SpectatorRepository spectatorRepository;

    @Override
    public void write(Chunk<? extends Spectator> chunk) throws Exception {
        spectatorRepository.saveAll(chunk.getItems());
        System.out.println("Saved " + chunk.size() + " spectators to database");
    }
}