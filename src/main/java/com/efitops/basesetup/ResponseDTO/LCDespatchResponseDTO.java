package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.efitops.basesetup.dto.BranchResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDespatchResponseDTO {

	private Long id;
	
	private String DocId;
	
	private LocalDate DocDate;

	private String createdBy;

	private boolean active;

	private String cancelRemarks;

	private Long orgId;

	private String financialYear;

	private BranchResponseDTO branch;

	private CustomerResponse1DTO customer;

	private String scheduleNo;

	private String paymentTerms;

	private String modeOfTransport;

	private String deliveryInstructions;

	private BigDecimal freight;

	private BigDecimal insurance;

	private String consignee;
	
	private List<LCDespatchDetailsResponseDTO> lcDespatchDetailsResponseDTO;

}
