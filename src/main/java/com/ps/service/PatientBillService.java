package com.ps.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ps.entity.PatientBill;
import com.ps.repository.PatientBillRepo;

@Service
public class PatientBillService {
    @Autowired
    private PatientBillRepo patientBillRepo;
    
    public void addPatientBill(PatientBill patientBill) {
        patientBillRepo.save(patientBill);
    }

    public List<PatientBill> getPatientBillList(int count) {
        return patientBillRepo.findTop5ByOrderByBillIdDesc();
    }
}
