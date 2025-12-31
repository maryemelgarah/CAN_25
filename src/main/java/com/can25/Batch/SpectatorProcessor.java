package com.can25.Batch;

import com.can25.DTO.SpectatorDTO;
import com.can25.Entity.*;
import com.can25.Repository.MatchEntryRepository;
import com.can25.Repository.SpectatorRepository;
import com.can25.mapper.SpectatorMapper;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SpectatorProcessor implements ItemProcessor<SpectatorDTO, Spectator> {

    @Autowired
    private SpectatorRepository spectatorRepository;

    @Autowired
    private MatchEntryRepository matchEntryRepository;

    @Autowired
    private SpectatorMapper mapper;

    @Override
    public Spectator process(SpectatorDTO dto) throws Exception {
        // Validation des données
        if (!isValid(dto)) {
            System.out.println("Invalid data for spectator: " + dto.getSpectatorId());
            return null;
        }

        // Vérifier si le ticket existe déjà
        if (matchEntryRepository.existsByTicketNumber(dto.getTicketNumber())) {
            System.out.println("Duplicate ticket number: " + dto.getTicketNumber());
            return null;
        }

        // Récupérer ou créer le spectateur
        Spectator spectator = spectatorRepository.findById(dto.getSpectatorId())
                .orElseGet(() -> mapper.dtoToEntity(dto));

        // Créer l'entrée de match
        MatchEntry matchEntry = mapper.dtoToMatchEntry(dto);

        // Ajouter l'entrée au spectateur
        spectator.addMatchEntry(matchEntry);

        // Calculer le nombre total de matchs
        int totalMatches = spectator.getMatchEntries().size();
        spectator.setTotalMatches(totalMatches);

        // Classification comportementale
        spectator.setBehaviorCategory(BehaviorCategory.fromMatchCount(totalMatches));

        return spectator;
    }

    private boolean isValid(SpectatorDTO dto) {
        if (dto.getSpectatorId() == null || dto.getSpectatorId().trim().isEmpty()) {
            return false;
        }
        if (dto.getMatchId() == null || dto.getMatchId().trim().isEmpty()) {
            return false;
        }
        if (dto.getAge() == null || dto.getAge() < 0 || dto.getAge() > 120) {
            return false;
        }
        if (dto.getTicketNumber() == null || dto.getTicketNumber().trim().isEmpty()) {
            return false;
        }
        if (dto.getEntryTime() == null) {
            return false;
        }
        if (dto.getSeatLocation() == null) {
            return false;
        }
        return true;
    }
}