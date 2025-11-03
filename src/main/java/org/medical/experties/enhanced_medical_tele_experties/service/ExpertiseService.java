package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.ExpertiseRequestStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.Priority;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;

import java.util.List;

public interface ExpertiseService {

    List<Specialist> getSpecialistsBySpecialty(Specialty specialty);
    
    List<Specialist> getSpecialistsBySpecialtyOrderByFee(Specialty specialty);
    
    List<TimeSlot> getAvailableTimeSlots(int specialistId);
    
    ExpertiseRequest createExpertiseRequest(int consultationId, int specialistId, int timeSlotId, String question, Priority priority);

    List<ExpertiseRequest> getExpertiseRequestsBySpecialist(int specialistId);

    List<ExpertiseRequest> getExpertiseRequestsBySpecialistAndStatus(int specialistId, ExpertiseRequestStatus status);
    
    List<ExpertiseRequest> getExpertiseRequestsBySpecialistAndPriority(int specialistId, Priority priority);

    List<ExpertiseRequest> getExpertiseRequestsWithRelationships(int specialistId);

    List<ExpertiseRequest> getExpertiseRequestsByGeneralist(int generalistId);

    ExpertiseRequest getExpertiseRequestById(int requestId);

    ExpertiseRequest getRequestByIdWithRelationships(int requestId);

    ExpertiseResponse respondToExpertise(int requestId, String opinion, String recommendations);

}