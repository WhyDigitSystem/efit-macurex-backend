package com.efitops.basesetup.ResponseDTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkingDaysCalculationDetailsResponseDTO {
	
	private Long id;

	private String year;

	private BigDecimal noOfYearDays;

	private BigDecimal noOfTotalHolidays;

	private BigDecimal noOfWorkingDays;

	private boolean active;

	private Long orgId;

	private String createdBy;

	private String FinancialYear;

}
