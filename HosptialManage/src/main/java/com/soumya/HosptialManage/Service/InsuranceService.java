package com.soumya.HosptialManage.Service;

import com.soumya.HosptialManage.Entity.Insurance;
import com.soumya.HosptialManage.Entity.Patient;
import com.soumya.HosptialManage.Repository.InsuranceRepository;
import com.soumya.HosptialManage.Repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("patient not found with id: "+ patientId));


        patient.setInsurance(insurance);
        insurance.setPatient(patient); // bidirection consistency maintain

        return patient;


    }

    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("patient not found with id:"+patientId));

        patient.setInsurance(null);
        return patient;
    }


}
