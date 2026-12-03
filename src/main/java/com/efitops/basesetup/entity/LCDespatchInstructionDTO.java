package com.efitops.basesetup.entity;

import java.math.BigDecimal;
import java.util.List;

import com.efitops.basesetup.dto.LCDespatchDetailsDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDespatchInstructionDTO {
	
	    private Long id;
	
		private String createdBy;

		private boolean active;

		private String cancelRemarks;

		private Long orgId;

		private String financialYear;

		private Long branch;
		
		private Long customer;
		
		private String scheduleNo;
		
		private String paymentTerms;
		
		private String modeOfTransport;
	
		private String deliveryInstructions;
		
		private BigDecimal freight;
		
		private BigDecimal insurance;
		
		private String consignee;
		
		private List<LCDespatchDetailsDTO> lcDespatchDetailsDTO;
		

}
