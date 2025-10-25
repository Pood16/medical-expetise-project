package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.WaitingQueue;
import org.medical.experties.enhanced_medical_tele_experties.enums.QueueStatus;

import java.util.List;
import java.util.Optional;

public interface WaitingQueueDao extends GenericDao<WaitingQueue, Integer> {
    
    List<WaitingQueue> findByStatus(QueueStatus status);
    
    Optional<WaitingQueue> findByPatientId(int patientId);
    
    List<WaitingQueue> findWaitingQueueOrderByQueueNumber();
    
    int getNextQueueNumber();
}