package com.efitops.basesetup.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkingDaysCalculationDTO {

	private Long id;

	private String year;

	private BigDecimal noOfYearDays;

	private BigDecimal noOfTotalHolidays;

	private BigDecimal noOfWorkingDays;

	private boolean active;

	private Long orgId;

	private String createdBy;

	private String FinancialYear;
	
	private List<WorkingDaysCalculationDetailsDTO> workingDaysCalculationDetailsDTO;

}
