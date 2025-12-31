package com.can25.Repository;

import com.can25.Entity.SpectatorStatistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SpectatorStatisticsRepository extends JpaRepository<SpectatorStatistics, Long> {

    List<SpectatorStatistics> findByStatType(String statType);

    void deleteByStatType(String statType);
}

