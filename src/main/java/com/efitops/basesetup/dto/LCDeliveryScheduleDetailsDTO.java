package com.efitops.basesetup.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliveryScheduleDetailsDTO {
   
	private Long id;
	
	private String lcPONO;
	
	private Long item;
	
	private Long unit;
	
	private BigDecimal poQty;
	
	private BigDecimal pendingQty;
	
	private BigDecimal plannedQty;
	
	private List<LCDeliverySchPlannedQtyDetailsDTO> lcDeliverySchPlannedQtyDetailsDTO;
	

}
