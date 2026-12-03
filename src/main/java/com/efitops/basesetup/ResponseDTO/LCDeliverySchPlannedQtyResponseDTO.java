package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliverySchPlannedQtyResponseDTO {
	
	private Long id;

	private String dayNo;

	private BigDecimal deliveryQty;

}
