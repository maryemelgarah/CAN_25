package com.can25.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seat_locations")
public class SeatLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tribune;

    @Column(nullable = false)
    private String bloc;

    @Column(nullable = false)
    private Integer rang;

    @Column(nullable = false)
    private Integer siege;

    public SeatLocation() {}

    public SeatLocation(String tribune, String bloc, Integer rang, Integer siege) {
        this.tribune = tribune;
        this.bloc = bloc;
        this.rang = rang;
        this.siege = siege;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTribune() { return tribune; }
    public void setTribune(String tribune) { this.tribune = tribune; }

    public String getBloc() { return bloc; }
    public void setBloc(String bloc) { this.bloc = bloc; }

    public Integer getRang() { return rang; }
    public void setRang(Integer rang) { this.rang = rang; }

    public Integer getSiege() { return siege; }
    public void setSiege(Integer siege) { this.siege = siege; }
}
