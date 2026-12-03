package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.efitops.basesetup.dto.BranchResponseDTO;
import com.efitops.basesetup.dto.CurrencyResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCMaterialReturnResponseDTO {

	private Long id;

	private String docId;
	
	private LocalDate docDate;
	
	private String createdBy;

	private boolean active;

	private String cancelRemarks;

	private Long orgId;

	private String financialYear;

	private BranchResponseDTO branch;

	private String belongsTo;

	private CustomerResponse1DTO customer;

	private LocationMasterResponseDTO location;

	private String refNo;

	private LocalDate refDate;

	private String invoiceType;

	private String invoiceNo;

	private LocalDate invoiceDate;

	private String returnType;

	private CurrencyResponseDTO currency;

	private BigDecimal exchangeRate;

	private BigDecimal netAmount;

	private String inWords;

	private String narration;
	
	private List<LCMaterialReturnTaxDetailsResponseDTO> lcMaterialReturnTaxDetailsResponseDTO;
	
	private List<LCMaterialReturnDetailsResponseDTO> LCMaterialReturnDetailsResponseDTO;
	
	

}
