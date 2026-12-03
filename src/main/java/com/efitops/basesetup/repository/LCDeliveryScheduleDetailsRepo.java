package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCDeliveryScheduleDetailsVO;
import com.efitops.basesetup.entity.LCDeliveryScheduleVO;

public interface LCDeliveryScheduleDetailsRepo extends JpaRepository<LCDeliveryScheduleDetailsVO, Long>{

	List<LCDeliveryScheduleDetailsVO> findByLcDeliveryScheduleVO(LCDeliveryScheduleVO lcDeliveryScheduleVO);

}
