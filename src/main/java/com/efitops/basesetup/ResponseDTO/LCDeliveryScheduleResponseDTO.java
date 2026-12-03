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
public class LCDeliveryScheduleResponseDTO {
	
	private Long id;
	
	private String docId;
	
	private LocalDate DocDate;
	
	private String cancelRemarks;
		
	private String createdBy;

	private boolean active;

	private Long orgId;

	private String financialYear;

	private BranchResponseDTO branch;
	
	private String monthOfSchedule;
	
	private CustomerResponse1DTO customerId;
	
	private String monthYear;
	
	private String remarks;
	
	private List<LCDeliveryScheduleDetailsResponseDTO> lcDeliveryScheduleDetailsResponseDTO;
	
	private List<LCDeliveryScheduleBOMResponseDTO> lcDeliveryScheduleBOMResponseDTO;

}
