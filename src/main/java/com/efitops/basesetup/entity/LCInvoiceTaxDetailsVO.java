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
@Table(name = "lc_invoice_tax_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCInvoiceTaxDetailsVO {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_invoice_tax_detailsgen")
	@SequenceGenerator(name = "lc_invoice_tax_detailsgen", sequenceName = "lc_invoice_tax_detailsseq", initialValue = 1000000001, allocationSize = 1)
	@Column(name = "lc_invoice_tax_details_id")
	private Long id;
	
	@Column(name = "particulars")
	private String particulars;
	
	@Column(name = "amount")
	private BigDecimal amount;
	
	@Column(name = "gl_account_name")
	private String glAccountName;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_invoice_basic_id")
	LCInvoiceVO lcInvoiceVO;
	

}
