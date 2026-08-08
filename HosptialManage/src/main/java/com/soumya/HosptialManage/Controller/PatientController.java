package com.soumya.HosptialManage.Controller;

import com.soumya.HosptialManage.Entity.Patient;
import com.soumya.HosptialManage.Service.AppointmentService;
import com.soumya.HosptialManage.Service.PatientService;
import com.soumya.HosptialManage.dto.AppointmentResponseDto;
import com.soumya.HosptialManage.dto.CreateAppointmentRequestDto;
import com.soumya.HosptialManage.dto.PatientResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(@RequestBody CreateAppointmentRequestDto createAppointmentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createNewAppointment(createAppointmentRequestDto));
    }

    @GetMapping("/profile")
    private ResponseEntity<PatientResponseDto> getPatientProfile() {
        Long patientId = 4L;
        return ResponseEntity.ok(patientService.getPatientById(patientId));
    }

}