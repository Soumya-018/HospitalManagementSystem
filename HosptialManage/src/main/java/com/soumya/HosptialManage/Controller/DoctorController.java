package com.soumya.HosptialManage.Controller;

import com.soumya.HosptialManage.Service.AppointmentService;
import com.soumya.HosptialManage.dto.AppointmentResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final AppointmentService appointmentService;

    @GetMapping("/appointments/{doctorId}")
    public ResponseEntity<List<AppointmentResponseDto>> getAppointments(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(
                appointmentService.getAllAppointmentsOfDoctor(doctorId)
        );
    }

}