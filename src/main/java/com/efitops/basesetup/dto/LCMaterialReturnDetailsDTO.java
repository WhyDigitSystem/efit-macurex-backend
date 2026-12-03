package com.efitops.basesetup.dto;

import java.math.BigDecimal;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCMaterialReturnDetailsDTO {
	
	private Long item;
	
	private Long unit;
	
	private BigDecimal qtySold;
	
	private BigDecimal recdQty;
	
	private BigDecimal rate;
	
	private BigDecimal rateInSelectedCurrency;
	
	private BigDecimal amountInSelectedCurrency;
	
	private String taxType;
	
	private BigDecimal amount;
	
	private BigDecimal amountWithED;

}
