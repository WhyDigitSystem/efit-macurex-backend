package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCPurchaseOrderShortCDetailsResponseDTO {

	private Long id;

	private ItemResponse1DTO item;

	private BigDecimal orderQty;

	private BigDecimal suppliedQty;

	private BigDecimal pendingQty;

	private BigDecimal QtyReqd;

	private BigDecimal shortCloseQty;

}
