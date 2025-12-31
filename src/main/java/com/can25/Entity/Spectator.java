package com.can25.Entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "spectators")
public class Spectator {

    @Id
    @Column(name = "spectator_id", nullable = false, unique = true)
    private String spectatorId;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private String nationality;

    @Column(name = "total_matches")
    private Integer totalMatches = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "behavior_category")
    private BehaviorCategory behaviorCategory;

    @OneToMany(mappedBy = "spectator", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MatchEntry> matchEntries = new ArrayList<>();

    public Spectator() {}

    public Spectator(String spectatorId, Integer age, String nationality) {
        this.spectatorId = spectatorId;
        this.age = age;
        this.nationality = nationality;
    }

    public String getSpectatorId() { return spectatorId; }
    public void setSpectatorId(String spectatorId) { this.spectatorId = spectatorId; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public Integer getTotalMatches() { return totalMatches; }
    public void setTotalMatches(Integer totalMatches) {
        this.totalMatches = totalMatches;
        this.behaviorCategory = BehaviorCategory.fromMatchCount(totalMatches);
    }

    public BehaviorCategory getBehaviorCategory() { return behaviorCategory; }
    public void setBehaviorCategory(BehaviorCategory behaviorCategory) {
        this.behaviorCategory = behaviorCategory;
    }

    public List<MatchEntry> getMatchEntries() { return matchEntries; }
    public void setMatchEntries(List<MatchEntry> matchEntries) {
        this.matchEntries = matchEntries;
    }

    public void addMatchEntry(MatchEntry entry) {
        matchEntries.add(entry);
        entry.setSpectator(this);
    }
}