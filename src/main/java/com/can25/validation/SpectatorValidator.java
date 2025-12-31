package com.can25.validation;

import com.can25.DTO.SpectatorDTO;
import com.can25.DTO.SeatLocationDTO;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class SpectatorValidator {

    /**
     * Valide complètement un SpectatorDTO
     * Retourne une liste d'erreurs (vide si valide)
     */
    public List<String> validate(SpectatorDTO dto) {
        List<String> errors = new ArrayList<>();

        // Validation du spectatorId
        if (!isValidSpectatorId(dto.getSpectatorId())) {
            errors.add("SpectatorId invalide: doit être non vide et commencer par 'SPX'");
        }

        // Validation du matchId
        if (!isValidMatchId(dto.getMatchId())) {
            errors.add("MatchId invalide: doit être non vide et commencer par 'MCH'");
        }

        // Validation de l'âge
        if (!isValidAge(dto.getAge())) {
            errors.add("Âge invalide: doit être entre 0 et 120 ans");
        }

        // Validation de la nationalité
        if (!isValidNationality(dto.getNationality())) {
            errors.add("Nationalité invalide: ne peut pas être vide");
        }

        // Validation du ticket number
        if (!isValidTicketNumber(dto.getTicketNumber())) {
            errors.add("Numéro de ticket invalide: format attendu TK-XXXXX-XXX");
        }

        // Validation du type de ticket
        if (!isValidTicketType(dto.getTicketType())) {
            errors.add("Type de ticket invalide: doit être VIP, Standard, Premium ou Etudiant");
        }

        // Validation de la porte
        if (!isValidGate(dto.getGate())) {
            errors.add("Porte invalide: doit commencer par 'Gate'");
        }

        // Validation de l'heure d'entrée
        if (!isValidEntryTime(dto.getEntryTime())) {
            errors.add("Heure d'entrée invalide: ne peut pas être dans le futur");
        }

        // Validation de la localisation
        List<String> seatErrors = validateSeatLocation(dto.getSeatLocation());
        errors.addAll(seatErrors);

        return errors;
    }

    /**
     * Vérifie si le DTO est valide
     */
    public boolean isValid(SpectatorDTO dto) {
        return validate(dto).isEmpty();
    }

    /**
     * Valide le spectatorId
     */
    private boolean isValidSpectatorId(String spectatorId) {
        if (spectatorId == null || spectatorId.trim().isEmpty()) {
            return false;
        }

        // Format: SPX suivi de chiffres (ex: SPX20245)
        return spectatorId.matches("^SPX\\d+$");
    }

    /**
     * Valide le matchId
     */
    private boolean isValidMatchId(String matchId) {
        if (matchId == null || matchId.trim().isEmpty()) {
            return false;
        }

        // Format: MCH suivi de chiffres (ex: MCH12)
        return matchId.matches("^MCH\\d+$");
    }

    /**
     * Valide l'âge
     */
    private boolean isValidAge(Integer age) {
        return age != null && age >= 0 && age <= 120;
    }

    /**
     * Valide la nationalité
     */
    private boolean isValidNationality(String nationality) {
        return nationality != null && !nationality.trim().isEmpty();
    }

    /**
     * Valide le numéro de ticket
     */
    private boolean isValidTicketNumber(String ticketNumber) {
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            return false;
        }

        // Format: TK-XXXXX-XXX (ex: TK-55231-AGD)
        return ticketNumber.matches("^TK-\\d{5}-[A-Z]{3}$");
    }

    /**
     * Valide le type de ticket
     */
    private boolean isValidTicketType(String ticketType) {
        if (ticketType == null || ticketType.trim().isEmpty()) {
            return false;
        }

        List<String> validTypes = List.of("VIP", "Standard", "Premium", "Etudiant");
        return validTypes.contains(ticketType);
    }

    /**
     * Valide la porte d'accès
     */
    private boolean isValidGate(String gate) {
        if (gate == null || gate.trim().isEmpty()) {
            return false;
        }

        // Format: Gate suivi d'une lettre et un chiffre (ex: Gate A3)
        return gate.matches("^Gate [A-Z]\\d+$");
    }

    /**
     * Valide l'heure d'entrée
     */
    private boolean isValidEntryTime(LocalDateTime entryTime) {
        if (entryTime == null) {
            return false;
        }

        // L'heure d'entrée ne peut pas être dans le futur
        return !entryTime.isAfter(LocalDateTime.now());
    }

    /**
     * Valide la localisation du siège
     */
    private List<String> validateSeatLocation(SeatLocationDTO seatLocation) {
        List<String> errors = new ArrayList<>();

        if (seatLocation == null) {
            errors.add("Localisation du siège manquante");
            return errors;
        }

        // Validation de la tribune
        if (seatLocation.getTribune() == null || seatLocation.getTribune().trim().isEmpty()) {
            errors.add("Tribune invalide: ne peut pas être vide");
        } else {
            List<String> validTribunes = List.of("Nord", "Sud", "Est", "Ouest");
            if (!validTribunes.contains(seatLocation.getTribune())) {
                errors.add("Tribune invalide: doit être Nord, Sud, Est ou Ouest");
            }
        }

        // Validation du bloc
        if (seatLocation.getBloc() == null || seatLocation.getBloc().trim().isEmpty()) {
            errors.add("Bloc invalide: ne peut pas être vide");
        } else if (!seatLocation.getBloc().matches("^[A-Z]$")) {
            errors.add("Bloc invalide: doit être une lettre majuscule (A-Z)");
        }

        // Validation du rang
        if (seatLocation.getRang() == null || seatLocation.getRang() < 1 || seatLocation.getRang() > 50) {
            errors.add("Rang invalide: doit être entre 1 et 50");
        }

        // Validation du siège
        if (seatLocation.getSiege() == null || seatLocation.getSiege() < 1 || seatLocation.getSiege() > 100) {
            errors.add("Siège invalide: doit être entre 1 et 100");
        }

        return errors;
    }

    /**
     * Affiche les erreurs de validation
     */
    public void displayValidationErrors(String spectatorId, List<String> errors) {
        if (errors.isEmpty()) {
            return;
        }

        System.out.println("⚠️  Erreurs de validation pour " + spectatorId + ":");
        for (String error : errors) {
            System.out.println("   - " + error);
        }
    }

    /**
     * Validation rapide des champs obligatoires
     */
    public boolean hasRequiredFields(SpectatorDTO dto) {
        return dto.getSpectatorId() != null &&
                dto.getMatchId() != null &&
                dto.getTicketNumber() != null &&
                dto.getAge() != null &&
                dto.getNationality() != null &&
                dto.getTicketType() != null &&
                dto.getGate() != null &&
                dto.getEntryTime() != null &&
                dto.getSeatLocation() != null;
    }
}