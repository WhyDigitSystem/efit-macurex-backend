package com.efitops.basesetup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.WorkingDaysCalculationVO;

public interface WorkingDaysCalculationRepo extends JpaRepository<WorkingDaysCalculationVO, Long>{

}
