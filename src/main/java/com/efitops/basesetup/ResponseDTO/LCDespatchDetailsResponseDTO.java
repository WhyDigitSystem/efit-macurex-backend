package com.efitops.basesetup.ResponseDTO;


import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDespatchDetailsResponseDTO {
	
	private ItemResponse1DTO item;
	
	private UnitResponseDTO unit;
	
	private String pdiNo;
	
	private LocalDate date;
	
	private String scheduleMonth;
	
	private BigDecimal plannedQty;
	
	private BigDecimal pendingQty;
	
	private LocationMasterResponseDTO fromLocation;
	
	private BigDecimal availableQty;
	
	private BigDecimal despQty;
	
	private BigDecimal noOfPackage;
	
	private String packageType;


}
