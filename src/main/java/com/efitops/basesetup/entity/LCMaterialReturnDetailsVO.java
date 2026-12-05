package com.efitops.basesetup.entity;

import java.beans.JavaBean;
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
@Table(name = "lc_material_return_details")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCMaterialReturnDetailsVO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_material_return_detailsgen")
    @SequenceGenerator(name = "lc_material_return_detailsgen", sequenceName = "lc_material_return_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_material_return_details_id")
    private Long id;
	
	@ManyToOne
	@JoinColumn(name = "item")
	private ItemMasterVO item;
	
	@ManyToOne
	@JoinColumn(name = "unit")
	private UnitMasterVO unit;
	
	@Column(name = "qty_sold")
	private BigDecimal qtySold;
	
	@Column(name = "recd_qty")
	private BigDecimal recdQty;
	
	@Column(name = "rate")
	private BigDecimal rate;
	
	@Column(name = "rate_in_selected_currency")
	private BigDecimal rateInSelectedCurrency;
	
	@Column(name = "amount_in_selected_currency")
	private BigDecimal amountInSelectedCurrency;
	
	@Column(name = "tax_type")
	private String taxType;
	
	@Column(name = "amount")
	private BigDecimal amount;
	
	@Column(name = "amount_with_ed")
	private BigDecimal amountWithED;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_material_return_basic_id")
	LCMaterialReturnVo lcMaterialReturnVo;

}
