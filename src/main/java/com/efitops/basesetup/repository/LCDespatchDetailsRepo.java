package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCDespatchDetailsVO;
import com.efitops.basesetup.entity.LCDespatchInstructionVO;

public interface LCDespatchDetailsRepo extends JpaRepository<LCDespatchDetailsVO, Long>{

	 List<LCDespatchDetailsVO> findByLcDespatchInstructionVO(
	            LCDespatchInstructionVO lcDespatchInstructionVO);

}
