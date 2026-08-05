package com.soumya.HosptialManage.Repository;

import com.soumya.HosptialManage.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
}
