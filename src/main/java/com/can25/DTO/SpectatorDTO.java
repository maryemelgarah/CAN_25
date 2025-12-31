package com.can25.DTO;

import com.can25.config.LocalDateTimeAdapter;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.time.LocalDateTime;

@XmlRootElement(name = "spectatorEntry")
@XmlAccessorType(XmlAccessType.FIELD)
public class SpectatorDTO {

    @XmlElement(required = true)
    private String spectatorId;

    @XmlElement(required = true)
    private String matchId;

    @XmlElement(required = true)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)  // ✅ Adapter pour LocalDateTime
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime entryTime;

    @XmlElement(required = true)
    private String gate;

    @XmlElement(required = true)
    private String ticketNumber;

    @XmlElement(required = true)
    private Integer age;

    @XmlElement(required = true)
    private String nationality;

    @XmlElement(required = true)
    private String ticketType;

    @XmlElement(required = true)
    private SeatLocationDTO seatLocation;

    // Constructeur par défaut OBLIGATOIRE pour JAXB
    public SpectatorDTO() {}

    // Getters et Setters
    public String getSpectatorId() { return spectatorId; }
    public void setSpectatorId(String spectatorId) { this.spectatorId = spectatorId; }

    public String getMatchId() { return matchId; }
    public void setMatchId(String matchId) { this.matchId = matchId; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }

    public String getGate() { return gate; }
    public void setGate(String gate) { this.gate = gate; }

    public String getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(String ticketNumber) { this.ticketNumber = ticketNumber; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public String getTicketType() { return ticketType; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }

    public SeatLocationDTO getSeatLocation() { return seatLocation; }
    public void setSeatLocation(SeatLocationDTO seatLocation) {
        this.seatLocation = seatLocation;
    }
}