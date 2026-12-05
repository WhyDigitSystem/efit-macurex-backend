package com.efitops.basesetup.entity;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lc_delivery_schedule_basic")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliveryScheduleVO {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_delivery_schedule_basicgen")
    @SequenceGenerator(name = "lc_delivery_schedule_basicgen", sequenceName = "lc_delivery_schedule_basicseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_delivery_schedule_basic_id")
    private Long id;

	@Column(name = "doc_id")
	private String docId;

	@Column(name = "doc_date")
	private LocalDate docDate = LocalDate.now();
	
	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "active")
	private boolean active;

	@Column(name = "cancel")
	private boolean cancel = false;

	@Column(name = "modified_by")
	private String updatedBy;

	@Column(name = "cancel_remarks")
	private String cancelRemarks;

	@Column(name = "screen_name")
	private String screenName = "LC DELIVERY SCHEDULE";

	@Column(name = "screen_code")
	private String screenCode = "LCDS";

	@Column(name = "org_id")
	private Long orgId;

	@Column(name = "financial_year")
	private String financialYear;

	@ManyToOne
	@JoinColumn(name = "branch")
	private BranchVO branch;
	
	@Column(name = "month_of_schedule")
	private String monthOfSchedule;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private CustomerVO customerId;
	
	@Column(name = "month_year")
	private String monthYear;
	
	@Column(name = "remarks")
	private String remarks;

	@OneToMany(mappedBy = "lcDeliveryScheduleVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCDeliveryScheduleDetailsVO> lcDeliveryScheduleDetailsVO;

	@OneToMany(mappedBy = "lcDeliveryScheduleVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCDeliveryBOMDetailsVO> lcDeliveryBOMDetailsVO;
}
