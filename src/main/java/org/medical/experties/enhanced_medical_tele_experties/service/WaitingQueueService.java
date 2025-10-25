package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.WaitingQueue;

import java.util.List;

public interface WaitingQueueService {
    
    WaitingQueue addPatientToQueue(int patientId);
    
    List<WaitingQueue> getWaitingQueue();
    
    WaitingQueue removePatientFromQueue(int patientId);
    
    int getEstimatedWaitTime(int queueNumber);
}