package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCInvoiceDetailsVO;
import com.efitops.basesetup.entity.LCInvoiceVO;

public interface LCInvoiceDetailsRepo extends JpaRepository<LCInvoiceDetailsVO, Long>{

	List<LCInvoiceDetailsVO> findByLcInvoiceVO(LCInvoiceVO lcInvoiceVO);

}
