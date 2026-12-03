package com.efitops.basesetup.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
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
@Table(name = "lc_invoice_basic")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class LCInvoiceVO {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_invoice_basicgen")
    @SequenceGenerator(name = "lc_invoice_basicgen", sequenceName = "lc_invoice_basicseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_invoice_basic_id")
    private Long id;

	@Column(name = "doc_id")
	private String docId;

	@Column(name = "doc_date")
	private LocalDate docDate = LocalDate.now();
	
	@Column(name = "belongs_to")
	private String belongsTo;
	
	@ManyToOne
	@JoinColumn(name = "department")
	private DepartmentVO department;

	@ManyToOne
	@JoinColumn(name = "location")
	private LocationVO Location;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private CustomerVO customerId;
	
	@Column(name = "indent_no")
	private String indentNo;
	
	@Column(name = "schedule_no")
	private String scheduleNo;

	@Column(name = "stock_posting")
	private String stockPosting;
	
	@Column(name = "lcpo_no")
	private String lcpoNo;
	
	@Column(name = "pdi_no")
	private String pdiNo;
	
	@Column(name = "time_of_issue")
	private String timeOfIssue;
	
	@Column(name = "time_of_removal")
	private String timeOfRemoval;
	
	@Column(name = "fright")
	private BigDecimal fright;
	
	@Column(name = "payment_terms")
	private String paymentTerms;
	
	@Column(name = "mode_of_transport")
	private String modeOfTransport;
	
	@Column(name = "packages_type")
	private String packagesType;
	
	@Column(name = "total_amount")
	private BigDecimal totalAmount;
	
	@Column(name = "amount_in_words")
	private String amountInWords;
	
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
	private String screenName = "LCINVOICETAXINVOICE";

	@Column(name = "screen_code")
	private String screenCode = "LCI";

	@Column(name = "org_id")
	private Long orgId;

	@Column(name = "financial_year")
	private String financialYear;

	@ManyToOne
	@JoinColumn(name = "branch")
	private BranchVO branch;
	
	@OneToMany(mappedBy = "lcInvoiceVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCInvoiceDetailsVO> lcInvoiceDetailsVO;
	
	@OneToMany(mappedBy = "lcInvoiceVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCConsumedRMDetailsVO> lcConsumedRMDetailsVO;
	
	@OneToMany(mappedBy = "lcInvoiceVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCInvoiceTaxDetailsVO> lcInvoiceTaxDetailsVO;
}
