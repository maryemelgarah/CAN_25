package com.can25.Repository;
import com.can25.Entity.MatchEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MatchEntryRepository extends JpaRepository<MatchEntry, Long> {

    List<MatchEntry> findBySpectatorSpectatorId(String spectatorId);

    @Query("SELECT m.ticketType, COUNT(m) FROM MatchEntry m GROUP BY m.ticketType")
    List<Object[]> countByTicketType();

    @Query("SELECT m.gate, COUNT(m) FROM MatchEntry m GROUP BY m.gate")
    List<Object[]> countByGate();

    @Query("SELECT m.matchId, COUNT(m) FROM MatchEntry m GROUP BY m.matchId ORDER BY m.matchId")
    List<Object[]> countByMatch();

    boolean existsByTicketNumber(String ticketNumber);
}