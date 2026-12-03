package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.efitops.basesetup.entity.CostRateMasterVO;

public interface CostRateMasterRepo extends JpaRepository<CostRateMasterVO, Long>{

	 List<CostRateMasterVO> findByOrgId(Long orgId);

	    @Query(value = "SELECT CONCAT(prefix, LPAD(last_no + 1, 5, '0')) "
	            + "FROM documenttypemapping_details "
	            + "WHERE org_id = :orgId "
	            + "AND fin_year = :financialYear "
	            + "AND screen_code = :screenCode", nativeQuery = true)
	    String getCostRateMasterDocId(
	            @Param("orgId") Long orgId,
	            @Param("financialYear") String financialYear,
	            @Param("screenCode") String screenCode);
}
