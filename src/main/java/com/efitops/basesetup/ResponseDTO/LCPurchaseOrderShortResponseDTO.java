package com.efitops.basesetup.ResponseDTO;

import java.time.LocalDate;
import java.util.List;

import com.efitops.basesetup.dto.BranchResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCPurchaseOrderShortResponseDTO {
	
	private String docId;
	
	private LocalDate docDate;
	
    private Long id;
	
	private String createdBy;

	private boolean active;

	private String cancelRemarks;

	private Long orgId;

	private String financialYear;

	private BranchResponseDTO branch;
	
	private CustomerResponse1DTO customer;
	
	private String saNo;
	
	private String referenceForShortClose;
	
	private List <LCPurchaseOrderShortCDetailsResponseDTO> lcPurchaseOrderShortCDetailsResponseDTO;

}
