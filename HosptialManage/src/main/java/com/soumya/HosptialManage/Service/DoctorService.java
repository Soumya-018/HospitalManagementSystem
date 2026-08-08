package com.soumya.HosptialManage.Service;


import com.soumya.HosptialManage.Entity.Doctor;
import com.soumya.HosptialManage.Repository.DoctorRepository;
import com.soumya.HosptialManage.dto.DoctorResponseDto;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doctor -> modelMapper.map(doctor, DoctorResponseDto.class))
                .toList();
    }

    public DoctorResponseDto createDoctor(Doctor doctor) {
        Doctor savedDoctor = doctorRepository.save(doctor);
        return modelMapper.map(savedDoctor, DoctorResponseDto.class);
    }
}