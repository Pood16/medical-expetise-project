package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.entity.TechnicalProcedure;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ConsultationService {
    

    Consultation createConsultation(int patientId, int generalistId, String reason, String observations);
    
    Consultation updateConsultation(int consultationId, String observations, String diagnostic, String treatment);
    
    Consultation completeConsultation(int consultationId, String diagnostic, String treatment);
    
    Consultation completeConsultationWithProcedures(int consultationId, String diagnostic, String treatment, List<String> procedureTypes);

    BigDecimal calculateTotalCost(int consultationId);
    
    Consultation addTechnicalProcedure(int consultationId, TechnicalProcedure procedure);
    
    List<Consultation> getConsultationsByGeneralist(int generalistId);
    
    List<Consultation> getConsultationsByStatus(ConsultationStatus status);
    
    List<Consultation> getConsultationsByGeneralistWithRelationships(int generalistId);
    
    Optional<Consultation> getConsultationByIdWithRelationships(int consultationId);
    
    Consultation updateConsultationStatus(int consultationId, ConsultationStatus status);

    
}