package com.efitops.basesetup.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.efitops.basesetup.dto.CreatedUpdatedDate;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "working_days_calculation_basic")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkingDaysCalculationVO {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "working_days_calculation_basicgen")
	@SequenceGenerator(name = "working_days_calculation_basicgen", sequenceName = "working_days_calculation_basicseq", initialValue = 1000000001, allocationSize = 1)
	@Column(name = "working_days_calculation_basic_id")
	private Long id;
	
	@Column(name = "year")
	private String year;
	
	@Column(name = "no_of_year_days")
	private BigDecimal noOfYearDays;
	
	@Column(name = "no_of_total_holidays")
	private BigDecimal noOfTotalHolidays;
	
	@Column(name = "no_of_working_days")
	private BigDecimal noOfWorkingDays;
	
	@Column(name = "active")
	private boolean active;

	@Column(name = "org_id")
	private Long orgId;

	@Column(name = "created_by")
	private String createdBy;
	
	@Column(name = "financial_year")
	private String FinancialYear;
	
	@Column(name = "modified_by")
	private String updatedBy;
	
	@Column(name = "cancel")
	private boolean cancel = false;
	
	@Column(name = "cancel_remarks")
	private String cancelRemarks;
	
	@Column(name = "screen_name")
	private String screenName = "WORKING DAYS CALCULATION";
	
	@Column(name = "screen_code")
	private String screenCode = "WDC";

	@JsonGetter("activeStatus")
	public String getActiveStatus() {
		return active ? "Active" : "In-Active";
	}

	@JsonGetter("cancelStatus")
	public String getCancelStatus() {
		return cancel ? "T" : "F";
	}

	@Embedded
	private CreatedUpdatedDate commonDate = new CreatedUpdatedDate();
	
	@OneToMany(mappedBy = "workingDaysCalculationVO", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonManagedReference
	private List<WorkingDaysCalculationDetailsVO> workingDaysCalculationDetailsVO = new ArrayList<>();


}
