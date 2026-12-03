package com.efitops.basesetup.dto;

import java.math.BigDecimal;

import javax.persistence.Column;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkingDaysCalculationDetailsDTO {

	private Long id;

	private String holiday;

	private BigDecimal noOfHolidays;

	private String remarks;

}
