package com.can25.statistics;

import com.can25.Entity.*;
import com.can25.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class StatisticsCalculator {

    @Autowired
    private SpectatorRepository spectatorRepository;

    @Autowired
    private MatchEntryRepository matchEntryRepository;

    @Autowired
    private SpectatorStatisticsRepository statisticsRepository;

    /**
     * Calcule toutes les statistiques dérivées
     */
    public void calculateAllStatistics() {
        System.out.println("Début du calcul des statistiques...");

        // Nettoyer les anciennes statistiques
        statisticsRepository.deleteAll();

        // Calculer chaque type de statistique
        calculateNationalityDistribution();
        calculateTicketTypeDistribution();
        calculateGateOccupancy();
        calculateBehaviorCategoryDistribution();
        calculateTopActiveSpectators();
        calculateTribuneAttendance();
        calculateMatchAttendance();
        calculateAverageArrivalTime();

        System.out.println("Calcul des statistiques terminé!");
    }

    /**
     * Répartition des spectateurs par nationalité
     */
    private void calculateNationalityDistribution() {
        List<Object[]> results = spectatorRepository.countByNationality();

        long total = spectatorRepository.count();

        for (Object[] result : results) {
            String nationality = (String) result[0];
            Long count = (Long) result[1];

            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("NATIONALITY_DISTRIBUTION");
            stat.setStatKey(nationality);
            stat.setCountValue(count);
            stat.setPercentageValue((count * 100.0) / total);

            statisticsRepository.save(stat);
        }
    }

    /**
     * Répartition par type de ticket
     */
    private void calculateTicketTypeDistribution() {
        List<Object[]> results = matchEntryRepository.countByTicketType();

        long total = matchEntryRepository.count();

        for (Object[] result : results) {
            String ticketType = (String) result[0];
            Long count = (Long) result[1];

            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("TICKET_TYPE_DISTRIBUTION");
            stat.setStatKey(ticketType);
            stat.setCountValue(count);
            stat.setPercentageValue((count * 100.0) / total);

            statisticsRepository.save(stat);
        }
    }

    /**
     * Taux d'occupation des portes d'accès
     */
    private void calculateGateOccupancy() {
        List<Object[]> results = matchEntryRepository.countByGate();

        long total = matchEntryRepository.count();

        for (Object[] result : results) {
            String gate = (String) result[0];
            Long count = (Long) result[1];

            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("GATE_OCCUPANCY");
            stat.setStatKey(gate);
            stat.setCountValue(count);
            stat.setPercentageValue((count * 100.0) / total);

            statisticsRepository.save(stat);
        }
    }

    /**
     * Répartition par catégorie comportementale
     */
    private void calculateBehaviorCategoryDistribution() {
        List<Object[]> results = spectatorRepository.countByBehaviorCategory();

        long total = spectatorRepository.count();

        for (Object[] result : results) {
            BehaviorCategory category = (BehaviorCategory) result[0];
            Long count = (Long) result[1];

            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("BEHAVIOR_CATEGORY");
            stat.setStatKey(category.name());
            stat.setStatValue(category.getLabel());
            stat.setCountValue(count);
            stat.setPercentageValue((count * 100.0) / total);

            statisticsRepository.save(stat);
        }
    }

    /**
     * Top 10 des spectateurs les plus actifs
     */
    private void calculateTopActiveSpectators() {
        List<Spectator> topSpectators = spectatorRepository
                .findTop10MostActiveSpectators()
                .stream()
                .limit(10)
                .collect(Collectors.toList());

        int rank = 1;
        for (Spectator spectator : topSpectators) {
            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("TOP_ACTIVE_SPECTATORS");
            stat.setStatKey("RANK_" + rank);
            stat.setStatValue(spectator.getSpectatorId());
            stat.setCountValue(spectator.getTotalMatches().longValue());

            statisticsRepository.save(stat);
            rank++;
        }
    }

    /**
     * Affluence par tribune
     */
    private void calculateTribuneAttendance() {
        List<MatchEntry> entries = matchEntryRepository.findAll();

        Map<String, Long> tribuneCount = entries.stream()
                .filter(e -> e.getSeatLocation() != null)
                .collect(Collectors.groupingBy(
                        e -> e.getSeatLocation().getTribune(),
                        Collectors.counting()
                ));

        long total = tribuneCount.values().stream().mapToLong(Long::longValue).sum();

        for (Map.Entry<String, Long> entry : tribuneCount.entrySet()) {
            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("TRIBUNE_ATTENDANCE");
            stat.setStatKey(entry.getKey());
            stat.setCountValue(entry.getValue());
            stat.setPercentageValue((entry.getValue() * 100.0) / total);

            statisticsRepository.save(stat);
        }
    }

    /**
     * Évolution de la fréquentation match par match
     */
    private void calculateMatchAttendance() {
        List<Object[]> results = matchEntryRepository.countByMatch();

        for (Object[] result : results) {
            String matchId = (String) result[0];
            Long count = (Long) result[1];

            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("MATCH_ATTENDANCE");
            stat.setStatKey(matchId);
            stat.setCountValue(count);

            statisticsRepository.save(stat);
        }
    }

    /**
     * Temps moyen d'arrivée (calcul simplifié)
     * On suppose que les matchs commencent à 18h00
     */
    private void calculateAverageArrivalTime() {
        List<MatchEntry> entries = matchEntryRepository.findAll();

        if (entries.isEmpty()) return;

        // Temps minimum et maximum d'arrivée
        Optional<LocalDateTime> minTime = entries.stream()
                .map(MatchEntry::getEntryTime)
                .min(LocalDateTime::compareTo);

        Optional<LocalDateTime> maxTime = entries.stream()
                .map(MatchEntry::getEntryTime)
                .max(LocalDateTime::compareTo);

        if (minTime.isPresent()) {
            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("ARRIVAL_TIME");
            stat.setStatKey("MIN_TIME");
            stat.setStatValue(minTime.get().toString());
            statisticsRepository.save(stat);
        }

        if (maxTime.isPresent()) {
            SpectatorStatistics stat = new SpectatorStatistics();
            stat.setStatType("ARRIVAL_TIME");
            stat.setStatKey("MAX_TIME");
            stat.setStatValue(maxTime.get().toString());
            statisticsRepository.save(stat);
        }

        // Nombre total d'entrées
        SpectatorStatistics totalStat = new SpectatorStatistics();
        totalStat.setStatType("GENERAL");
        totalStat.setStatKey("TOTAL_ENTRIES");
        totalStat.setCountValue((long) entries.size());
        statisticsRepository.save(totalStat);

        // Nombre total de spectateurs uniques
        long uniqueSpectators = spectatorRepository.count();
        SpectatorStatistics uniqueStat = new SpectatorStatistics();
        uniqueStat.setStatType("GENERAL");
        uniqueStat.setStatKey("UNIQUE_SPECTATORS");
        uniqueStat.setCountValue(uniqueSpectators);
        statisticsRepository.save(uniqueStat);
    }

    /**
     * Taux de fidélité (nombre moyen de matchs par spectateur)
     */
    public double calculateLoyaltyRate() {
        long totalMatches = matchEntryRepository.count();
        long uniqueSpectators = spectatorRepository.count();

        if (uniqueSpectators == 0) return 0.0;

        double loyaltyRate = (double) totalMatches / uniqueSpectators;

        SpectatorStatistics stat = new SpectatorStatistics();
        stat.setStatType("GENERAL");
        stat.setStatKey("LOYALTY_RATE");
        stat.setPercentageValue(loyaltyRate);
        statisticsRepository.save(stat);

        return loyaltyRate;
    }

    /**
     * Affiche un résumé des statistiques
     */
    public void displayStatisticsSummary() {
        System.out.println("\n========== RÉSUMÉ DES STATISTIQUES ==========");

        List<SpectatorStatistics> allStats = statisticsRepository.findAll();

        Map<String, List<SpectatorStatistics>> groupedStats = allStats.stream()
                .collect(Collectors.groupingBy(SpectatorStatistics::getStatType));

        for (Map.Entry<String, List<SpectatorStatistics>> entry : groupedStats.entrySet()) {
            System.out.println("\n--- " + entry.getKey() + " ---");

            for (SpectatorStatistics stat : entry.getValue()) {
                if (stat.getCountValue() != null) {
                    System.out.printf("%s: %d",
                            stat.getStatKey(),
                            stat.getCountValue());

                    if (stat.getPercentageValue() != null) {
                        System.out.printf(" (%.2f%%)", stat.getPercentageValue());
                    }
                    System.out.println();
                }
            }
        }

        System.out.println("\n=============================================\n");
    }
}