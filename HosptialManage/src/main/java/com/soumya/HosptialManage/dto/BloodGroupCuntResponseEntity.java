package com.soumya.HosptialManage.dto;

import com.soumya.HosptialManage.Entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@ToString
public class BloodGroupCuntResponseEntity {
    private BloodGroupType bloodGroupType;
    private Long count;
}
