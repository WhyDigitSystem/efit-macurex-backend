package com.efitops.basesetup.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliveryScheduleDTO {
	
	private Long id;
	
	private String createdBy;

	private boolean active;

	private boolean cancel = false;

	private Long orgId;

	private String financialYear;

	private Long branch;
	
	private String monthOfSchedule;
	
	private Long customerId;
	
	private String monthYear;
	
	private String remarks;
	
	private List<LCDeliveryScheduleDetailsDTO> lcDeliveryScheduleDetailsDTO;
	
	private List<LCDeliveryScheduleBOMDetailsDTO> lcDeliveryScheduleBOMDetailsDTO;

}
