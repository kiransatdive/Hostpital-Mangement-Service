package com.ps.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ps.entity.Doctor;
import com.ps.entity.Patient;
import com.ps.entity.Prescription;
import com.ps.repository.DoctorRepo;
import com.ps.repository.PatientRepo;
import com.ps.repository.PrescriptionRepo;

@Service
public class PrescriptionService {
    
    @Autowired
    private PrescriptionRepo prescriptionRepo;
    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private DoctorRepo doctorRepo;
    

    public void addPrescription(Prescription prescription){
      

     
        prescriptionRepo.save(prescription);
    }
    public List<Prescription> getAllPrescriptions(){
        return prescriptionRepo.findAll();
    }
    public List<Prescription> getLatestPrescriptions(int count) {
        return prescriptionRepo.findTop5ByOrderByPidDesc();
    }
    public Prescription getPrescriptionById(int pid) {
        return prescriptionRepo.findById(pid).orElse(null);
    }
    
}
