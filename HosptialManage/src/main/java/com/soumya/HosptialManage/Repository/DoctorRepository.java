package com.soumya.HosptialManage.Repository;

import com.soumya.HosptialManage.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
