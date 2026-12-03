package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCPurchaseOrderCDetailsVO;
import com.efitops.basesetup.entity.LCPurchaseOrderShortCVO;

public interface LCPurchaseOrderShortCDetailsRepo extends JpaRepository<LCPurchaseOrderCDetailsVO, Long>{

	List<LCPurchaseOrderCDetailsVO> findByLcPurchaseOrderShortCVO(LCPurchaseOrderShortCVO vo);

}
