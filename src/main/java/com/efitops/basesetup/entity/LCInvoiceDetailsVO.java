package com.efitops.basesetup.entity;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "lc_invoice_details")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCInvoiceDetailsVO {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_invoice_detailsgen")
    @SequenceGenerator(name = "lc_invoice_detailsgen", sequenceName = "lc_invoice_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_invoice_details_id")
    private Long id;
	
	@ManyToOne
	@JoinColumn(name = "out_going_item_code")
	private ItemMasterVO outGoingItemCode;
	
	@Column(name = "tax_type")
	private String taxType;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "tax_percentage")
	private GSTRateMasterVO taxPercentage;
	
	@ManyToOne
	@JoinColumn(name = "unit")
	private UnitMasterVO unit;
	
	@Column(name = "rate")
	private BigDecimal rate;
	
	@Column(name = "available_qty")
	private BigDecimal availableQty;
	
	@Column(name = "qty")
	private BigDecimal qty;
	
	@Column(name = "no_of_package")
	private int noOfPackage;
	
	@Column(name = "package_type")
	private String packageType;
	
	@Column(name = "amount")
	private BigDecimal amount;
	
	@Column(name = "sgst_rate", precision = 10, scale = 2)
	private BigDecimal sgstRate;

	@Column(name = "sgst_amount", precision = 10, scale = 2)
	private BigDecimal sgstAmount;

	@Column(name = "cgst_rate", precision = 10, scale = 2)
	private BigDecimal cgstRate;

	@Column(name = "cgst_amount", precision = 10, scale = 2)
	private BigDecimal cgstAmount;

	@Column(name = "igst_rate", precision = 10, scale = 2)
	private BigDecimal igstRate;

	@Column(name = "igst_amount", precision = 10, scale = 2)
	private BigDecimal igstAmount;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_invoice_basic_id")
	LCInvoiceVO lcInvoiceVO;
	
	
	


}
