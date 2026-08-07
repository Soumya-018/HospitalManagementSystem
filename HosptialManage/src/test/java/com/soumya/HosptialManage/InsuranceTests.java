package com.soumya.HosptialManage;

import com.soumya.HosptialManage.Entity.Appointment;
import com.soumya.HosptialManage.Entity.Insurance;
import com.soumya.HosptialManage.Entity.Patient;
import com.soumya.HosptialManage.Service.AppointmentService;
import com.soumya.HosptialManage.Service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;


@SpringBootTest
public class InsuranceTests {
    @Autowired
            private InsuranceService insuranceService;
    @Autowired
           private AppointmentService appointmentService;

    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder().policyNumber("HDFC_1234").provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 12)).build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

       var newPatient = insuranceService.disassociateInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);

    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026,8,8,14,0,0))
                .reason("cancer").build();

        Appointment newAppointment =appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(newAppointment);

        var updatedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(),3L);
        System.out.println(updatedAppointment);

    }

}
