package com.soumya.HosptialManage;

import com.soumya.HosptialManage.Entity.Patient;
import com.soumya.HosptialManage.Entity.type.BloodGroupType;
import com.soumya.HosptialManage.Repository.PatientRepository;
import com.soumya.HosptialManage.Service.PatientService;
import com.soumya.HosptialManage.dto.BloodGroupCuntResponseEntity;
import org.springframework.data.domain.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> pateintList = patientRepository.findAll();
        System.out.println(pateintList);

        Patient p1= new Patient();
        patientRepository.save(p1);


    }
    @Test
    public void testTransactionMethods(){
     /*  Patient patient = patientRepository.findByName("Diya Patel");
        System.out.println(patient);

        List<Patient> patien = patientRepository.findByBirthdateOrEmail(LocalDate.of(1990,05,10),"dishant.verma@example.com");

        for(Patient p : patien){
            System.out.println(p);
        }

        List<Patient> people = patientRepository.findByBloodgroup(BloodGroupType.A_POSITIVE);
        for(Patient p : people) System.out.println(p);

        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
        for(Object[] obj: bloodGroupList){
            System.out.println(obj[0]+""+obj[1]);
        }*/

        int rowUpdate  = patientRepository.updateNameWithId("Aarav Sharma",1l);
        System.out.println(rowUpdate);

        List<BloodGroupCuntResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
        for(BloodGroupCuntResponseEntity  obj: bloodGroupList){
            System.out.println(obj);
        }


        Page<Patient> page =  patientRepository.findAllPatient(PageRequest.of(0,5));
        List<Patient> patients  =  page.getContent();
        System.out.println(page.getSize()+"total size");
        System.out.println(page.getTotalElements()+"total records");
        System.out.println(page.getSize()+"total size");

        for(Patient patient : patients){
            System.out.println(patient);
        }





    }
}
