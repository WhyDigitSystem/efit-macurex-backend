package com.efitops.basesetup.entity;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "working_days_calculation_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkingDaysCalculationDetailsVO {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "working_days_calculation_detailsgen")
	@SequenceGenerator(name = "working_days_calculation_detailsgen", sequenceName = "working_days_calculation_detailsseq", initialValue = 1000000001, allocationSize = 1)
	@Column(name = "working_days_calculation_details_id")
	private Long id;
	
	@Column(name = "holiday")
	private String holiday;
	
	@Column(name = "no_of_holidays")
	private BigDecimal noOfHolidays;
	
	@Column(name = "remarks")
	private String remarks;
	
	@ManyToOne
	@JoinColumn(name = "working_days_calculation_basic_id")
	@JsonBackReference
	private WorkingDaysCalculationVO workingDaysCalculationVO;

}
