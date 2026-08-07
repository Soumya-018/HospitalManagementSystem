package com.soumya.HosptialManage.Repository;

import com.soumya.HosptialManage.Entity.Patient;
import com.soumya.HosptialManage.Entity.type.BloodGroupType;
import com.soumya.HosptialManage.dto.BloodGroupCuntResponseEntity;
import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findByName(String name);

    Patient findByEmail(String mail);

    List<Patient> findByBirthdateOrEmail(LocalDate birthdate, String email);

    @Query("select p from Patient p  where p.bloodGroup = ?1")
    List<Patient> findByBloodgroup(@Param("bloodgroup") BloodGroupType bloodGroup);

    @Query(" select  new com.soumya.HosptialManage.dto.BloodGroupCuntResponseEntity(p.bloodGroup,Count(p)) from Patient p group by p.bloodGroup" )
   // List<Object[]> countEachBloodGroupType();
    List<BloodGroupCuntResponseEntity> countEachBloodGroupType();


    @Query(value = "Select * from patient_tbl", countQuery ="select count(*) from patient_tbl" , nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable);

    @Transactional
    @Modifying
    @Query("update Patient p Set p.name  = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name ,@Param("id" ) Long id);

    @Query("SELECT p from Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();



}
