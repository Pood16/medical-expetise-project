package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.PatientDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.WaitingQueueDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.WaitingQueue;
import org.medical.experties.enhanced_medical_tele_experties.enums.QueueStatus;
import org.medical.experties.enhanced_medical_tele_experties.service.WaitingQueueService;

import java.util.List;
import java.util.Optional;

public class WaitingQueueServiceImpl implements WaitingQueueService {
    
    private final WaitingQueueDao waitingQueueDao;
    private final PatientDao patientDao;
    private static final int AVERAGE_CONSULTATION_TIME = 20; // minutes
    
    public WaitingQueueServiceImpl() {
        DaoFactory factory = DaoFactory.getInstance();
        this.waitingQueueDao = factory.getWaitingQueueDao();
        this.patientDao = factory.getPatientDao();
    }
    
    @Override
    public WaitingQueue addPatientToQueue(int patientId) {
        Optional<Patient> patientOpt = patientDao.findById(patientId);
        if (patientOpt.isPresent()) {
            // Check if patient already in queue
            Optional<WaitingQueue> existingQueue = waitingQueueDao.findByPatientId(patientId);
            if (existingQueue.isPresent()) {
                return existingQueue.get();
            }
            
            // Create new queue entry
            int queueNumber = waitingQueueDao.getNextQueueNumber();
            WaitingQueue queue = new WaitingQueue();
            queue.setPatient(patientOpt.get());
            queue.setQueueNumber(queueNumber);
            queue.setEstimatedWaitTime(getEstimatedWaitTime(queueNumber));
            queue.setStatus(QueueStatus.WAITING);
            
            return waitingQueueDao.save(queue);
        }
        throw new IllegalArgumentException("Patient not found with id: " + patientId);
    }
    
    @Override
    public List<WaitingQueue> getWaitingQueue() {
        return waitingQueueDao.findWaitingQueueOrderByQueueNumber();
    }
    
    @Override
    public WaitingQueue removePatientFromQueue(int patientId) {
        Optional<WaitingQueue> queueOpt = waitingQueueDao.findByPatientId(patientId);
        if (queueOpt.isPresent()) {
            WaitingQueue queue = queueOpt.get();
            queue.setStatus(QueueStatus.SERVED);
            
            // Update patient status
            Patient patient = queue.getPatient();
            patient.setInWaitingQueue(false);
            patientDao.update(patient);
            
            return waitingQueueDao.update(queue);
        }
        throw new IllegalArgumentException("Patient not found in queue with id: " + patientId);
    }
    
    @Override
    public int getEstimatedWaitTime(int queueNumber) {
        return (queueNumber - 1) * AVERAGE_CONSULTATION_TIME;
    }
}