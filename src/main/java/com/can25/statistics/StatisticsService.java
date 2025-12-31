package com.can25.statistics;

import com.can25.Entity.SpectatorStatistics;
import com.can25.Repository.SpectatorStatisticsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatisticsService {

    @Autowired
    private StatisticsCalculator calculator;

    @Autowired
    private SpectatorStatisticsRepository statisticsRepository;

    /**
     * Génère toutes les statistiques après le traitement batch
     */
    @Transactional
    public void generateStatistics() {
        calculator.calculateAllStatistics();
        calculator.displayStatisticsSummary();
    }

    /**
     * Récupère les statistiques par type
     */
    public List<SpectatorStatistics> getStatisticsByType(String statType) {
        return statisticsRepository.findByStatType(statType);
    }

    /**
     * Récupère toutes les statistiques groupées par type
     */
    public Map<String, List<SpectatorStatistics>> getAllStatisticsGrouped() {
        List<SpectatorStatistics> allStats = statisticsRepository.findAll();

        return allStats.stream()
                .collect(Collectors.groupingBy(SpectatorStatistics::getStatType));
    }

    /**
     * Récupère les statistiques de nationalité
     */
    public List<SpectatorStatistics> getNationalityStatistics() {
        return getStatisticsByType("NATIONALITY_DISTRIBUTION");
    }

    /**
     * Récupère les statistiques de type de ticket
     */
    public List<SpectatorStatistics> getTicketTypeStatistics() {
        return getStatisticsByType("TICKET_TYPE_DISTRIBUTION");
    }

    /**
     * Récupère les top spectateurs actifs
     */
    public List<SpectatorStatistics> getTopActiveSpectators() {
        return getStatisticsByType("TOP_ACTIVE_SPECTATORS");
    }

    /**
     * Récupère les statistiques d'affluence par match
     */
    public List<SpectatorStatistics> getMatchAttendanceStatistics() {
        return getStatisticsByType("MATCH_ATTENDANCE");
    }

    /**
     * Récupère les statistiques générales
     */
    public List<SpectatorStatistics> getGeneralStatistics() {
        return getStatisticsByType("GENERAL");
    }

    /**
     * Supprime toutes les statistiques
     */
    @Transactional
    public void clearAllStatistics() {
        statisticsRepository.deleteAll();
    }

    /**
     * Exporte les statistiques sous forme de rapport textuel
     */
    public String generateTextReport() {
        StringBuilder report = new StringBuilder();
        report.append("=".repeat(60)).append("\n");
        report.append("        RAPPORT DE STATISTIQUES - CAN 2025        \n");
        report.append("=".repeat(60)).append("\n\n");

        Map<String, List<SpectatorStatistics>> groupedStats = getAllStatisticsGrouped();

        for (Map.Entry<String, List<SpectatorStatistics>> entry : groupedStats.entrySet()) {
            report.append("--- ").append(entry.getKey()).append(" ---\n");

            for (SpectatorStatistics stat : entry.getValue()) {
                report.append(String.format("  %s: ", stat.getStatKey()));

                if (stat.getCountValue() != null) {
                    report.append(stat.getCountValue());
                }

                if (stat.getPercentageValue() != null) {
                    report.append(String.format(" (%.2f%%)", stat.getPercentageValue()));
                }

                if (stat.getStatValue() != null) {
                    report.append(" - ").append(stat.getStatValue());
                }

                report.append("\n");
            }

            report.append("\n");
        }

        report.append("=".repeat(60)).append("\n");

        return report.toString();
    }}