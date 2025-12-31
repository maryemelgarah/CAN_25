package com.can25.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "statistics")
public class SpectatorStatistics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stat_type", nullable = false)
    private String statType;

    @Column(name = "stat_key")
    private String statKey;

    @Column(name = "stat_value")
    private String statValue;

    @Column(name = "count_value")
    private Long countValue;

    @Column(name = "percentage_value")
    private Double percentageValue;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public SpectatorStatistics() {
        this.createdAt = LocalDateTime.now();
    }

    public SpectatorStatistics(String statType, String statKey, Long countValue) {
        this.statType = statType;
        this.statKey = statKey;
        this.countValue = countValue;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatType() { return statType; }
    public void setStatType(String statType) { this.statType = statType; }

    public String getStatKey() { return statKey; }
    public void setStatKey(String statKey) { this.statKey = statKey; }

    public String getStatValue() { return statValue; }
    public void setStatValue(String statValue) { this.statValue = statValue; }

    public Long getCountValue() { return countValue; }
    public void setCountValue(Long countValue) { this.countValue = countValue; }

    public Double getPercentageValue() { return percentageValue; }
    public void setPercentageValue(Double percentageValue) {
        this.percentageValue = percentageValue;
    }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}