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
@Table(name = "lc_delivery_sch_planned_qty_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliverySchPlannedQtyDetailsVO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_delivery_sch_planned_qty_detailsgen")
    @SequenceGenerator(name = "lc_delivery_sch_planned_qty_detailsgen", sequenceName = "lc_delivery_sch_planned_qty_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_delivery_sch_planned_qty_details_id")
    private Long id;
	
	@Column(name = "day_no")
	private String dayNo;
	
	@Column(name = "delivery_qty")
	private BigDecimal deliveryQty;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_delivery_schedule_details_id")
	LCDeliveryScheduleDetailsVO lcDeliveryScheduleDetailsVO;
	
	
	

}
