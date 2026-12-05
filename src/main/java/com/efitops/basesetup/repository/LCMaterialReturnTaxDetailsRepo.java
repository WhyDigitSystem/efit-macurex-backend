package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCMaterialReturnTaxDetailsVO;
import com.efitops.basesetup.entity.LCMaterialReturnVo;

public interface LCMaterialReturnTaxDetailsRepo extends JpaRepository<LCMaterialReturnTaxDetailsVO, Long>{

	List<LCMaterialReturnTaxDetailsVO> findByLcMaterialReturnVo(LCMaterialReturnVo vo);

}
