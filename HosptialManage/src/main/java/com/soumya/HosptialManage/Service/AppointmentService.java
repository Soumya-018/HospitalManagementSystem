package com.soumya.HosptialManage.Service;

import com.soumya.HosptialManage.Entity.Appointment;
import com.soumya.HosptialManage.Entity.Doctor;
import com.soumya.HosptialManage.Entity.Patient;
import com.soumya.HosptialManage.Repository.AppointmentRepository;
import com.soumya.HosptialManage.Repository.DoctorRepository;
import com.soumya.HosptialManage.Repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId,Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient= patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId()!=null)throw new IllegalArgumentException("appointment should nothave ");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); // to maintain bidirectional consistency

       return appointmentRepository.save(appointment);
    }






}
