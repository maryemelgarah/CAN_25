package com.can25.DTO;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"tribune", "bloc", "rang", "siege"})
public class SeatLocationDTO {

    @XmlElement(required = true)
    private String tribune;

    @XmlElement(required = true)
    private String bloc;

    @XmlElement(required = true)
    private Integer rang;

    @XmlElement(required = true)
    private Integer siege;

    // Constructeur par défaut OBLIGATOIRE pour JAXB
    public SeatLocationDTO() {}

    public SeatLocationDTO(String tribune, String bloc, Integer rang, Integer siege) {
        this.tribune = tribune;
        this.bloc = bloc;
        this.rang = rang;
        this.siege = siege;
    }

    // Getters et Setters
    public String getTribune() { return tribune; }
    public void setTribune(String tribune) { this.tribune = tribune; }

    public String getBloc() { return bloc; }
    public void setBloc(String bloc) { this.bloc = bloc; }

    public Integer getRang() { return rang; }
    public void setRang(Integer rang) { this.rang = rang; }

    public Integer getSiege() { return siege; }
    public void setSiege(Integer siege) { this.siege = siege; }
}