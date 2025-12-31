package com.can25.Repository;

import com.can25.Entity.Spectator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SpectatorRepository extends JpaRepository<Spectator, String> {

    @Query("SELECT s FROM Spectator s ORDER BY s.totalMatches DESC")
    List<Spectator> findTop10MostActiveSpectators();

    @Query("SELECT s.nationality, COUNT(s) FROM Spectator s GROUP BY s.nationality")
    List<Object[]> countByNationality();

    @Query("SELECT s.behaviorCategory, COUNT(s) FROM Spectator s GROUP BY s.behaviorCategory")
    List<Object[]> countByBehaviorCategory();
}