package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.ConsultationDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.ExpertiseRequestDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.ExpertiseResponseDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.SpecialistDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.TimeSlotDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.ExpertiseRequestStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.Priority;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.enums.TimeSlotStatus;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;

import java.util.List;
import java.util.Optional;

public class ExpertiseServiceImpl implements ExpertiseService {
    
    private final SpecialistDao specialistDao;
    private final TimeSlotDao timeSlotDao;
    private final ExpertiseRequestDao expertiseRequestDao;
    private final ExpertiseResponseDao expertiseResponseDao;
    private final ConsultationDao consultationDao;
    
    public ExpertiseServiceImpl() {
        DaoFactory factory = DaoFactory.getInstance();
        this.specialistDao = factory.getSpecialistDao();
        this.timeSlotDao = factory.getTimeSlotDao();
        this.expertiseRequestDao = factory.getExpertiseRequestDao();
        this.expertiseResponseDao = factory.getExpertiseResponseDao();
        this.consultationDao = factory.getConsultationDao();
    }
    
    @Override
    public List<Specialist> getSpecialistsBySpecialty(Specialty specialty) {
        return specialistDao.findBySpecialty(specialty);
    }
    
    @Override
    public List<Specialist> getSpecialistsBySpecialtyOrderByFee(Specialty specialty) {
        return specialistDao.findBySpecialtyOrderByFee(specialty);
    }
    
    @Override
    public List<TimeSlot> getAvailableTimeSlots(int specialistId) {
        return timeSlotDao.findAvailableSlots(specialistId);
    }
    
    @Override
    public ExpertiseRequest createExpertiseRequest(int consultationId, int specialistId, int timeSlotId, 
                                                 String question, Priority priority) {
        Optional<Consultation> consultation = consultationDao.findById(consultationId);
        Optional<Specialist> specialist = specialistDao.findById(specialistId);
        Optional<TimeSlot> timeSlot = timeSlotDao.findById(timeSlotId);
        
        if (consultation.isPresent() && specialist.isPresent() && timeSlot.isPresent()) {
            // Update consultation status
            consultation.get().setStatus(ConsultationStatus.AWAITING_SPECIALIST_APPROVE);
            consultationDao.update(consultation.get());
            
            // Reserve time slot
            timeSlot.get().setStatus(TimeSlotStatus.RESERVED);
            timeSlotDao.update(timeSlot.get());
            
            // Create expertise request
            ExpertiseRequest request = new ExpertiseRequest();
            request.setConsultation(consultation.get());
            request.setSpecialist(specialist.get());
            request.setTimeSlot(timeSlot.get());
            request.setQuestion(question);
            request.setPriority(priority);
            request.setStatus(ExpertiseRequestStatus.PENDING);
            
            return expertiseRequestDao.save(request);
        }
        throw new IllegalArgumentException("Consultation, Specialist, or TimeSlot not found");
    }
    
    @Override
    public List<ExpertiseRequest> getExpertiseRequestsBySpecialist(int specialistId) {
        return expertiseRequestDao.findBySpecialistId(specialistId);
    }
    
    @Override
    public List<ExpertiseRequest> getExpertiseRequestsBySpecialistAndStatus(int specialistId, ExpertiseRequestStatus status) {
        return expertiseRequestDao.findBySpecialistIdAndStatus(specialistId, status);
    }
    
    @Override
    public List<ExpertiseRequest> getExpertiseRequestsBySpecialistAndPriority(int specialistId, Priority priority) {
        return expertiseRequestDao.findBySpecialistIdAndPriority(specialistId, priority);
    }

    @Override
    public List<ExpertiseRequest> getExpertiseRequestsWithRelationships(int specialistId) {
        return expertiseRequestDao.findBySpecialistIdWithRelationships(specialistId);
    }
    
    @Override
    public List<ExpertiseRequest> getExpertiseRequestsByGeneralist(int generalistId) {
        return expertiseRequestDao.findByGeneralistId(generalistId);
    }
    
    @Override
    public ExpertiseRequest getExpertiseRequestById(int requestId) {
        Optional<ExpertiseRequest> request = expertiseRequestDao.findById(requestId);
        return request.orElse(null);
    }
    
    @Override
    public ExpertiseRequest getRequestByIdWithRelationships(int requestId) {
        return expertiseRequestDao.findRequestByIdWithRelationships(requestId);
    }

    @Override
    public ExpertiseResponse respondToExpertise(int requestId, String opinion, String recommendations) {

        if (opinion == null || opinion.trim().isEmpty()) {
            throw new IllegalArgumentException("Medical opinion is required");
        }
        if (recommendations == null || recommendations.trim().isEmpty()) {
            throw new IllegalArgumentException("Recommendations are required");
        }

        ExpertiseRequest request = expertiseRequestDao.findRequestByIdWithRelationships(requestId);
        if (request == null) {
            throw new IllegalArgumentException("Expertise request not found with id: " + requestId);
        }

        if (request.getStatus() != ExpertiseRequestStatus.PENDING) {
            throw new IllegalStateException("Request is not in PENDING status");
        }


        ExpertiseResponse response = new ExpertiseResponse();
        response.setRequest(request);
        response.setSpecialistOpinion(opinion.trim());
        response.setSpecialistRecommendations(recommendations.trim());
        ExpertiseResponse savedResponse = expertiseResponseDao.save(response);


        request.setStatus(ExpertiseRequestStatus.COMPLETED);
        expertiseRequestDao.update(request);

        request.getConsultation().setStatus(ConsultationStatus.COMPLETED);
        consultationDao.update(request.getConsultation());

        if (request.getTimeSlot() != null) {
            request.getTimeSlot().setStatus(TimeSlotStatus.AVAILABLE);
            timeSlotDao.update(request.getTimeSlot());
        }
        return savedResponse;
}
}