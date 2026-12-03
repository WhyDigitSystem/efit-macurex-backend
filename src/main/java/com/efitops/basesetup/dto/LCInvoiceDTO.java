package com.efitops.basesetup.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.efitops.basesetup.entity.BranchVO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCInvoiceDTO {
	
	private Long id;
	
	
	
	private String belongsTo;

	private Long department;

	private Long Location;
	
	private Long customerId;
	
	private String indentNo;
	
	private String scheduleNo;

	private String stockPosting;
	
	private String lcpoNo;
	
	private String pdiNo;
	
	private String timeOfIssue;
	
	private String timeOfRemoval;
	
	private BigDecimal fright;
	
	private String paymentTerms;
	
	private String modeOfTransport;
	
	private String packagesType;
	
	private BigDecimal totalAmount;
	
	private String amountInWords;
	
	private String createdBy;

	private boolean active;

	private Long orgId;

	private String financialYear;

	
	private Long branch;
	
	private List<LCInvoiceDetailsDTO> lcInvoiceDetailsDTO;
	private List<LCConsumedRMDetailsDTO> lcConsumedRMDetailsDTO;
	private List<LCInvoiceTaxDetailsDTO> lcInvoiceTaxDetailsDTO;
	

}
