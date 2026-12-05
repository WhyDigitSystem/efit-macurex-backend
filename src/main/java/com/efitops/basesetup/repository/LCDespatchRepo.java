package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.efitops.basesetup.entity.LCDespatchInstructionVO;

public interface LCDespatchRepo extends JpaRepository<LCDespatchInstructionVO, Long>{
	
	@Query(value = "SELECT CONCAT(prefix, LPAD(last_no + 1, 5, '0')) "
	        + "FROM documenttypemapping_details "
	        + "WHERE org_id = :orgId AND fin_year = :financialYear AND screen_code = :screenCode",
	        nativeQuery = true)
	String getLCDespatchDocId(
	        @Param("orgId") Long orgId,
	        @Param("financialYear") String financialYear,
	        @Param("screenCode") String screenCode);

	@Query("SELECT l FROM LCDespatchInstructionVO l "
	        + "WHERE l.orgId = :orgId AND l.branch.id = :branch")
	List<LCDespatchInstructionVO> getLCDespatchByOrgId(
	        @Param("orgId") Long orgId,
	        @Param("branch") Long branch);
	
	@Query(value = """
		    SELECT DISTINCT
		        sb.lc_delivery_schedule_basic_id AS lcdvbasicID,
		        sb.doc_id AS divno,
		        sb.doc_date AS divdt
		    FROM lc_delivery_schedule_basic sb
		    JOIN customer_header p
		        ON sb.customer_id = p.customer_id
		    JOIN lc_delivery_schedule_details sd
		        ON sb.lc_delivery_schedule_basic_id = sd.lc_delivery_schedule_basic_id
		    WHERE sb.cancel = 0
		      AND p.customer_id = :partyId
		      AND sb.month_year = :monthYear
		      AND sb.branch = :branch
		      AND sb.org_id = :orgId
		      AND sd.planned_qty > 0

		    UNION

		    SELECT DISTINCT
		        sb.lc_delivery_schedule_basic_id AS lcdvbasicID,
		        sb.doc_id AS divno,
		        sb.doc_date AS divdt
		    FROM lc_delivery_schedule_basic sb
		    JOIN customer_header p
		        ON sb.customer_id = p.customer_id
		    WHERE sb.cancel = 0
		      AND p.customer_id = :partyId
		      AND sb.month_year = :monthYear
		      AND sb.branch = :branch
		      AND sb.org_id = :orgId

		    ORDER BY divno
		    """, nativeQuery = true)
		List<Object[]> getScheduleNoDropdownForLCDI(
		        @Param("partyId") Long partyId,
		        @Param("monthYear") String monthYear,
		        @Param("branch") Long branch,
		        @Param("orgId") Long orgId
		);
}
