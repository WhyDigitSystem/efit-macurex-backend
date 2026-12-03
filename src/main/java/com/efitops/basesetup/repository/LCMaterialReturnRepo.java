package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.efitops.basesetup.entity.LCMaterialReturnVo;

public interface LCMaterialReturnRepo  extends JpaRepository<LCMaterialReturnVo, Long>{
	
	  @Query(value = "SELECT CONCAT(prefix, LPAD(last_no + 1, 5, '0')) "
	            + "FROM documenttypemapping_details "
	            + "WHERE org_id = :orgId "
	            + "AND fin_year = :financialYear "
	            + "AND screen_code = :screenCode", nativeQuery = true)
	    String getLCMaterialReturnDocId(
	            @Param("orgId") Long orgId,
	            @Param("financialYear") String financialYear,
	            @Param("screenCode") String screenCode);

	    @Query(value = "SELECT * FROM lc_material_return_basic "
	            + "WHERE org_id = :orgId AND branch = :branch", nativeQuery = true)
	    List<LCMaterialReturnVo> getLCMaterialReturnByOrgId(
	            @Param("orgId") Long orgId,
	            @Param("branch") Long branch);

}
