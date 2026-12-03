package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.efitops.basesetup.entity.LCMaterialReturnDetailsVO;
import com.efitops.basesetup.entity.LCMaterialReturnVo;

public interface LCMaterialReturnDetailsRepo extends JpaRepository<LCMaterialReturnDetailsVO, Long> {

	List<LCMaterialReturnDetailsVO> findByLcMaterialReturnVo(LCMaterialReturnVo vo);

}
