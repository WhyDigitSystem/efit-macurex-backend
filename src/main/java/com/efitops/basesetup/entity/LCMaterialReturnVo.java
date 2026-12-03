package com.efitops.basesetup.entity;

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

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lc_material_return_basic")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCMaterialReturnVo {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_material_return_basicgen")
    @SequenceGenerator(name = "lc_material_return_basicgen", sequenceName = "lc_material_return_basicseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_material_return_basic_id")
    private Long id;
	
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
	private String screenName = "LC MATERIAL RETURN";

	@Column(name = "screen_code")
	private String screenCode = "LCI";

	@Column(name = "org_id")
	private Long orgId;

	@Column(name = "financial_year")
	private String financialYear;

	@ManyToOne
	@JoinColumn(name = "branch")
	private BranchVO branch;
	
	@Column(name = "doc_id")
	private String docId;
	
	@Column(name = "doc_date")
	private LocalDate docDate = LocalDate.now();
	
	@Column(name = "belongs_to")
	private String belongsTo;
	
	@ManyToOne
	@JoinColumn(name = "customer")
	private CustomerVO customer;
	
	@ManyToOne
	@JoinColumn(name = "location")
	private LocationVO location;
	
	@Column(name = "ref_no")
	private String refNo;
	
	@Column(name = "ref_date")
	private LocalDate refDate;
	
	@Column(name = "invoice_type")
	private String invoiceType;
	
	@Column(name = "invoice_no")
	private String invoiceNo;
	
	@Column(name = "invoice_date")
	private LocalDate invoiceDate;
	
	@Column(name = "return_type")
	private String returnType;
	
	@ManyToOne
	@JoinColumn(name = "currency")
	private CurrencyVO currency;
	
	@Column(name = "exchange_rate")
	private BigDecimal exchangeRate;
	
	@Column(name = "net_amount")
	private BigDecimal netAmount;
	
	@Column(name = "in_words")
	private String inWords;
	
	@Column(name = "narration")
	private String  narration;

	@OneToMany(mappedBy = "lcMaterialReturnVo", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCMaterialReturnDetailsVO> lcMaterialReturnDetailsVO;
	
	@OneToMany(mappedBy = "lcMaterialReturnVo", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCMaterialReturnTaxDetailsVO> lcMaterialReturnTaxDetailsVO;
	
	
	
	
	

}
