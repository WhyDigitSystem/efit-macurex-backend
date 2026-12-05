package com.efitops.basesetup.entity;

import java.beans.JavaBean;
import java.math.BigDecimal;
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

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lc_delivery_schedule_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliveryScheduleDetailsVO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_delivery_schedule_detailsgen")
    @SequenceGenerator(name = "lc_delivery_schedule_detailsgen", sequenceName = "lc_delivery_schedule_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_delivery_schedule_details_id")
    private Long id;
	
	@Column(name = "lc_po_no")
	private String lcPONO;
	
	@ManyToOne
	@JoinColumn(name = "item")
	private ItemMasterVO item;
	
	@ManyToOne
	@JoinColumn(name = "unit")
	private UnitMasterVO unit;
	
	@Column(name = "po_qty")
	private BigDecimal poQty;
	
	@Column(name = "pending_qty")
	private BigDecimal pendingQty;
	
	@Column(name = "planned_qty")
	private BigDecimal plannedQty;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_delivery_schedule_basic_id")
	LCDeliveryScheduleVO lcDeliveryScheduleVO;
	
	@OneToMany(mappedBy = "lcDeliveryScheduleDetailsVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCDeliverySchPlannedQtyDetailsVO> lcDeliverySchPlannedQtyDetailsVO;

}
