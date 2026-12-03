package com.efitops.basesetup.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCMaterialReturnDTO {
	
	   private Long id;
		
		private String createdBy;

		private boolean active;

		private String cancelRemarks;

		private Long orgId;

		private String financialYear;

		private Long branch;
		
		private String belongsTo;
		
		private Long customer;
		
		private Long location;
	
		private String refNo;
		
		private LocalDate refDate;
		
		private String invoiceType;
		
		private String invoiceNo;
		
		private LocalDate invoiceDate;
		
		private String returnType;
	
		private Long currency;
	
		private BigDecimal exchangeRate;
		
		private BigDecimal netAmount;
	
		private String inWords;
	
		private String  narration;
		
		private List<LCMaterialReturnDetailsDTO> lcMaterialReturnDetailsDTO;
		
		private List<LCMaterialReturnTaxDetailsDTO> lcMaterialReturnTaxDetailsDTO;

}
