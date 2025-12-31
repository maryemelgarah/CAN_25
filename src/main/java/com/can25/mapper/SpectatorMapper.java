package com.can25.mapper;

import com.can25.DTO.SpectatorDTO;
import com.can25.Entity.*;
import org.springframework.stereotype.Component;

@Component
public class SpectatorMapper {

    public Spectator dtoToEntity(SpectatorDTO dto) {
        Spectator spectator = new Spectator();
        spectator.setSpectatorId(dto.getSpectatorId());
        spectator.setAge(dto.getAge());
        spectator.setNationality(dto.getNationality());
        return spectator;
    }

    public MatchEntry dtoToMatchEntry(SpectatorDTO dto) {
        MatchEntry entry = new MatchEntry();
        entry.setMatchId(dto.getMatchId());
        entry.setEntryTime(dto.getEntryTime());
        entry.setGate(dto.getGate());
        entry.setTicketNumber(dto.getTicketNumber());
        entry.setTicketType(dto.getTicketType());

        if (dto.getSeatLocation() != null) {
            SeatLocation seatLocation = new SeatLocation(
                    dto.getSeatLocation().getTribune(),
                    dto.getSeatLocation().getBloc(),
                    dto.getSeatLocation().getRang(),
                    dto.getSeatLocation().getSiege()
            );
            entry.setSeatLocation(seatLocation);
        }

        return entry;
    }
}