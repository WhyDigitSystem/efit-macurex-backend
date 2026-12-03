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
@Table(name = "lc_consumed_rm_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCConsumedRMDetailsVO {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_consumed_rm_detailsgen")
	@SequenceGenerator(name = "lc_consumed_rm_detailsgen", sequenceName = "lc_consumed_rm_detailsseq", initialValue = 1000000001, allocationSize = 1)
	@Column(name = "lc_consumed_rm_details_id")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "item")
	private ItemMasterVO item;
	
	@Column(name = "consumed_qty")
	private BigDecimal consumedQty;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_invoice_basic_id")
	LCInvoiceVO lcInvoiceVO;

}
