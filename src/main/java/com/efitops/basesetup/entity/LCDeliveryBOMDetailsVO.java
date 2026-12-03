package com.efitops.basesetup.entity;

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
@Table(name = "lc_delivery_bom_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDeliveryBOMDetailsVO {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_delivery_bom_detailsgen")
    @SequenceGenerator(name = "lc_delivery_bom_detailsgen", sequenceName = "lc_delivery_bom_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_delivery_bom_details_id")
    private Long id;
	
	@ManyToOne
	@JoinColumn(name = "item")
    private ItemMasterVO item;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_delivery_schedule_basic_id")
	LCDeliveryScheduleVO lcDeliveryScheduleVO;
}
