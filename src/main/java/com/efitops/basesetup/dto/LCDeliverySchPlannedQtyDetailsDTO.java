package com.efitops.basesetup.dto;

import java.math.BigDecimal;

import javax.persistence.Column;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliverySchPlannedQtyDetailsDTO {

	private Long id;

	private String dayNo;

	private BigDecimal deliveryQty;

}
