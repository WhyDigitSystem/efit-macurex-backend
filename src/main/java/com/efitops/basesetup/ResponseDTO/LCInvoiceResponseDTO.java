package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.efitops.basesetup.dto.BranchResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCInvoiceResponseDTO {
	
	private String docId;

	private LocalDate docDate = LocalDate.now();
	
	private String belongsTo;

	private DepartmentResponseDTO department;

	private LocationMasterResponseDTO Location;
	
	private CustomerResponse1DTO customerId;
	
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

	private BranchResponseDTO branch;
	
	private List<LCInvoiceDetailsResponseDTO> lcInvoiceDetailsResponseDTO;
	
	private List<LCConsumedRMDetailsResponseDTO> lcConsumedRMDetailsResponseDTO;
	
	private List <LCInvoiceTaxDetailsResponseDTO> lcInvoiceTaxDetailsResponseDTO;
	
}
