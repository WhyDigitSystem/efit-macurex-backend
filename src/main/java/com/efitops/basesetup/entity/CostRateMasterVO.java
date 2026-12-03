package com.efitops.basesetup.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.efitops.basesetup.dto.CreatedUpdatedDate;
import com.fasterxml.jackson.annotation.JsonGetter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cost_rate_master_basic")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CostRateMasterVO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cost_rate_master_basicgen")
	@SequenceGenerator(name = "cost_rate_master_basicgen", sequenceName = "cost_rate_master_basicseq", initialValue = 1000000001, allocationSize = 1)
	@Column(name = "cost_rate_master_basic_id")
	private Long id;

	@Column(name = "cost_description")
	private String costDescription;

	@Column(name = "doc_id")
	private String docId;

	@Column(name = "doc_date")
	private LocalDate docDate = LocalDate.now();

	@Column(name = "admin_over_head")
	private BigDecimal adminOverHead;

	@Column(name = "building_depreciation_rate")
	private BigDecimal buildingDepreciationRate;

	@Column(name = "commision_percentage")
	private BigDecimal commissionPercentage;

	@Column(name = "cost_of_energy")
	private BigDecimal costOfEnergy;

	@Column(name = "direct_special_manufacturing_cost")
	private BigDecimal directSpecialManufacturingCost;

	@Column(name = "consumables_cost")
	private BigDecimal consumablesCost;

	@Column(name = "distribution_over_head")
	private BigDecimal DistributionOverHead;

	@Column(name = "handling_charges")
	private BigDecimal handling_charges;

	@Column(name = "imputed_interest")
	private BigDecimal imputedInterest;

	@Column(name = "imputed_maintenance_cost")
	private BigDecimal imputedMaintenanceCost;

	@Column(name = "imputed_surcharge")
	private BigDecimal imputedSurcharge;

	@Column(name = "indirect_production_cost")
	private BigDecimal indirectProductionCost;

	@Column(name = "insurance_rate")
	private BigDecimal insuranceRate;

	@Column(name = "active")
	private boolean active;

	@Column(name = "org_id")
	private Long orgId;

	@Column(name = "financial_year")
	private String financialYear;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "modified_by")
	private String updatedBy;

	@Column(name = "cancel")
	private boolean cancel = false;

	@Column(name = "cancel_remarks")
	private String cancelRemarks;

	@Column(name = "screen_name")
	private String screenName = "CONTROLPLAN";

	@Column(name = "screen_code")
	private String screenCode = "CP";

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

}
