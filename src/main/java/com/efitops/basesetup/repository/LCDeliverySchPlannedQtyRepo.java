package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCDeliverySchPlannedQtyDetailsVO;
import com.efitops.basesetup.entity.LCDeliveryScheduleDetailsVO;

public interface LCDeliverySchPlannedQtyRepo extends JpaRepository<LCDeliverySchPlannedQtyDetailsVO, Long> {

	List<LCDeliverySchPlannedQtyDetailsVO> findByLcDeliveryScheduleDetailsVO(LCDeliveryScheduleDetailsVO detailsVO);

}
