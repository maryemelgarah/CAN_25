package com.can25.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "entries")
public class MatchEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spectator_id", nullable = false)
    private Spectator spectator;

    @Column(name = "match_id", nullable = false)
    private String matchId;

    @Column(name = "entry_time", nullable = false)
    private LocalDateTime entryTime;

    @Column(nullable = false)
    private String gate;

    @Column(name = "ticket_number", nullable = false, unique = true)
    private String ticketNumber;

    @Column(name = "ticket_type", nullable = false)
    private String ticketType;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "seat_location_id")
    private SeatLocation seatLocation;

    public MatchEntry() {}

    public MatchEntry(String matchId, LocalDateTime entryTime, String gate,
                      String ticketNumber, String ticketType, SeatLocation seatLocation) {
        this.matchId = matchId;
        this.entryTime = entryTime;
        this.gate = gate;
        this.ticketNumber = ticketNumber;
        this.ticketType = ticketType;
        this.seatLocation = seatLocation;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Spectator getSpectator() { return spectator; }
    public void setSpectator(Spectator spectator) { this.spectator = spectator; }

    public String getMatchId() { return matchId; }
    public void setMatchId(String matchId) { this.matchId = matchId; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }

    public String getGate() { return gate; }
    public void setGate(String gate) { this.gate = gate; }

    public String getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(String ticketNumber) { this.ticketNumber = ticketNumber; }

    public String getTicketType() { return ticketType; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }

    public SeatLocation getSeatLocation() { return seatLocation; }
    public void setSeatLocation(SeatLocation seatLocation) { this.seatLocation = seatLocation; }
}