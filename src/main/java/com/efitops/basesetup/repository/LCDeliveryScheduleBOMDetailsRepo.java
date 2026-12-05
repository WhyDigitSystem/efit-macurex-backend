package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCDeliveryBOMDetailsVO;
import com.efitops.basesetup.entity.LCDeliveryScheduleVO;

public interface LCDeliveryScheduleBOMDetailsRepo extends JpaRepository<LCDeliveryBOMDetailsVO, Long>{

	List<LCDeliveryBOMDetailsVO> findByLcDeliveryScheduleVO(LCDeliveryScheduleVO lcDeliveryScheduleVO);

}
