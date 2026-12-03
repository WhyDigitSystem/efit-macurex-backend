package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCInvoiceTaxDetailsVO;
import com.efitops.basesetup.entity.LCInvoiceVO;

public interface LCInvoiceTaxDetailsRepo extends JpaRepository<LCInvoiceTaxDetailsVO, Long>{

	List<LCInvoiceTaxDetailsVO> findByLcInvoiceVO(LCInvoiceVO lcInvoiceVO);

}
