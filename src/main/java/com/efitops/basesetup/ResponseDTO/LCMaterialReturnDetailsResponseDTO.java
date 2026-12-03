package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCMaterialReturnDetailsResponseDTO {

	private ItemResponse1DTO item;

	private UnitResponseDTO unit;

	private BigDecimal qtySold;

	private BigDecimal recdQty;

	private BigDecimal rate;

	private BigDecimal rateInSelectedCurrency;

	private BigDecimal amountInSelectedCurrency;

	private String taxType;

	private BigDecimal amount;

	private BigDecimal amountWithED;

}
