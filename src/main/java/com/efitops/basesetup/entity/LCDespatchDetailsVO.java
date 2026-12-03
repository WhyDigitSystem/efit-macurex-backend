package com.efitops.basesetup.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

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
@Table(name = "lc_despatch_instruction_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDespatchDetailsVO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_despatch_instruction_detailsgen")
    @SequenceGenerator(name = "lc_despatch_instruction_detailsgen", sequenceName = "lc_despatch_instruction_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_despatch_instruction_details_id")
    private Long id;
	
	@ManyToOne
	@JoinColumn(name = "item")
	private ItemMasterVO item;
	
	@ManyToOne
	@JoinColumn(name = "unit")
	private UnitMasterVO unit;
	
	@Column(name = "pdi_no")
	private String pdiNo;
	
	@Column(name = "date")
	private LocalDate date;
	
	@Column(name = "schedule_month")
	private String scheduleMonth;
	
	@Column(name = "planned_qty")
	private BigDecimal plannedQty;
	
	@Column(name = "pending_qty")
	private BigDecimal pendingQty;
	
	@ManyToOne
	@JoinColumn(name = "from_location")
	private LocationVO fromLocation;
	
	@Column(name = "available_qty")
	private BigDecimal availableQty;
	
	@Column(name = "desp_qty")
	private BigDecimal despQty;
	
	@Column(name = "no_of_package")
	private BigDecimal noOfPackage;
	
	@Column(name = "package_type")
	private String packageType;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_despatch_instruction_basic_id")
	LCDespatchInstructionVO lcDespatchInstructionVO;

	
}
