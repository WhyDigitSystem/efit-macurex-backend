package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCConsumedRMDetailsVO;
import com.efitops.basesetup.entity.LCInvoiceVO;

public interface LCConsumedRMRepo extends JpaRepository<LCConsumedRMDetailsVO, Long>{

	List<LCConsumedRMDetailsVO> findByLcInvoiceVO(LCInvoiceVO lcInvoiceVO);

}
