package com.efitops.basesetup.dto;



import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CostRateMasterDTO {

	private Long id;
	
	private String costDescription;

	private BigDecimal adminOverHead;

	private BigDecimal buildingDepreciationRate;

	private BigDecimal commissionPercentage;

	private BigDecimal costOfEnergy;

	private BigDecimal directSpecialManufacturingCost;

	private BigDecimal consumablesCost;

	private BigDecimal DistributionOverHead;

	private BigDecimal handling_charges;

	private BigDecimal imputedInterest;

	private BigDecimal imputedMaintenanceCost;

	private BigDecimal imputedSurcharge;

	private BigDecimal indirectProductionCost;

	private BigDecimal insuranceRate;

	private boolean active;

	private Long orgId;

	private String financialYear;

	private String createdBy;

}
