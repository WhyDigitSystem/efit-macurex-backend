package com.efitops.basesetup.dto;



import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCPurchaseOrderShortCDTO {
	
	    private Long id;
		
		private String createdBy;

		private boolean active;

		private String cancelRemarks;

		private Long orgId;

		private String financialYear;

		private Long branch;
		
		private Long customer;
		
		private String saNo;
		
		private String referenceForShortClose;
		
		private List<LCPurchaseOrderShortCDetailsDTO> lcPurchaseOrderShortCDetailsDTO;

}
