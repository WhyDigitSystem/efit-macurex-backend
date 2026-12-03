package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCInvoiceDetailsResponseDTO {

	private ItemResponse1DTO outGoingItemCode;
	
	private String taxType;

	private Long taxPercentage;
	
	private Long unit;

	private BigDecimal rate;
	
	private BigDecimal availableQty;
	
	private BigDecimal qty;

	private int noOfPackage;
	
	private String packageType;
	
	private BigDecimal amount;
	
	private BigDecimal sgstRate;

	private BigDecimal sgstAmount;

	private BigDecimal cgstRate;

	private BigDecimal cgstAmount;

	private BigDecimal igstRate;
	
	private BigDecimal igstAmount;
	

}
