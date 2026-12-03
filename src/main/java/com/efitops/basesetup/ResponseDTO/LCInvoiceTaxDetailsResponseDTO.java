package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCInvoiceTaxDetailsResponseDTO {

	private String particulars;

	private BigDecimal amount;

	private String glAccountName;

}
