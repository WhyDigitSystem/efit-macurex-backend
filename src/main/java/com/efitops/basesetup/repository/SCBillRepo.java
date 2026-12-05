package com.efitops.basesetup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.efitops.basesetup.entity.SCBillVO;

public interface SCBillRepo extends JpaRepository<SCBillVO, Long> {

	List<SCBillVO> findByOrgIdAndCancelFalse(Long orgId);
	
	
	@Query(nativeQuery = true, value = """
	        SELECT concat(prefix, lpad(last_no, 5, 0)) AS docid
	        FROM documenttypemapping_details
	        WHERE org_id = ?1
	          AND fin_year = ?2
	          AND screen_code = ?3
	        """)
	String getSCBillDocId(
	        Long orgId,
	        String financialYear,
	        String screenCode);
	
	
	

	    @Query(value = """
	        SELECT
	            ch.customer_name AS PNAME,
	            ch.customer_code AS PARTYID,
	            ch.customer_name AS PARTYNAME,
	            a.doc_id AS VBILLNO,
	            a.doc_date AS VBILLDT,
	            a.vendor_invoice_no AS VINVNO,
	            a.vendor_invoice_date AS VINVDT,
	            b.amount AS amount,
	            CAST(a.total_amount AS CHAR) AS GRANDTOTAL,
	            gr.gate_pass_no AS GRNNO,
	            i.item_code AS ITEMID,
	            i.item_description AS ITEMDESC,
	            b.challan_qty AS CQTY,
	            b.received_qty AS RECQTY,
	            b.grn_accepted_qty AS accqty,
	            u.unit_id AS UNITID,
	            b.rate AS RATE
	        FROM sc_bill_basic a
	        INNER JOIN sc_bill_detail b
	            ON a.sc_bill_basic_id = b.sc_bill_basic_id
	        INNER JOIN customer_header ch
	            ON ch.customer_id = a.vendor_name
	        INNER JOIN sub_contracting_grn gr
	            ON gr.gate_pass_no = b.sc_grn_no
	        INNER JOIN item i
	            ON i.item_id = b.incoming_item_code
	        INNER JOIN unitmaster u
	            ON u.unitmaster_id = b.unit
	        WHERE COALESCE(a.cancel, 0) = 0
	          AND a.doc_date BETWEEN :fromDate AND :toDate
	          AND a.branch = :plant
	          AND a.org_id = :orgId
	        ORDER BY
	            a.doc_id,
	            a.doc_date,
	            a.vendor_invoice_no,
	            ch.customer_name
	        """, nativeQuery = true)
	    List<Object[]> getscbillreport(
	        @Param("fromDate") String fromDate,
	        @Param("toDate") String toDate,
	        @Param("plant") Long plant,
	        @Param("orgId") Long orgId
	    );
	}


