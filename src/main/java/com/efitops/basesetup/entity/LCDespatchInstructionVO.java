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
@Table(name = "lc_despatch_instruction_basic")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDespatchInstructionVO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_despatch_instruction_basicgen")
    @SequenceGenerator(name = "lc_despatch_instruction_basicgen", sequenceName = "lc_despatch_instruction_basicseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_despatch_instruction_basic_id")
    private Long id;
	
	@Column(name = "doc_id")
	private String docId;

	@Column(name = "doc_date")
	private LocalDate docDate = LocalDate.now();
	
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
	private String screenName = "LC DESPATCH INSTRUCTION";

	@Column(name = "screen_code")
	private String screenCode = "LCDI";

	@Column(name = "org_id")
	private Long orgId;

	@Column(name = "financial_year")
	private String financialYear;

	@ManyToOne
	@JoinColumn(name = "branch")
	private BranchVO branch;
	
	@ManyToOne
	@JoinColumn(name = "customer")
	private CustomerVO customer;
	
	@Column(name = "schedule_no")
	private String scheduleNo;
	
	@Column(name = "payment_terms")
	private String paymentTerms;
	
	@Column(name = "mode_of_transport")
	private String modeOfTransport;
	
	@Column(name = "delivery_instructions")
	private String deliveryInstructions;
	
	@Column(name = "freight")
	private BigDecimal freight;
	
	@Column(name = "insurance")
	private BigDecimal insurance;
	
	@Column(name = "consignee")
	private String consignee;
	
	@OneToMany(mappedBy = "lcDespatchInstructionVO", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<LCDespatchDetailsVO> lcDespatchDetailsVO;
	

}
