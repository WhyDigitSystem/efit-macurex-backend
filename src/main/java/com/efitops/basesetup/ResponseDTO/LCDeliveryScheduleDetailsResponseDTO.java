package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCDeliveryScheduleDetailsResponseDTO {
	
	private Long id;
	
	private String lcPONO;
	
	private ItemResponse1DTO item;
	
	private UnitResponseDTO unit;
	
	private BigDecimal poQty;
	
	private BigDecimal pendingQty;
	
	private BigDecimal plannedQty;
	
	private List<LCDeliverySchPlannedQtyResponseDTO> LCDeliverySchPlannedQtyResponseDTO;

}
