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
@Table(name = "lc_purchase_order_short_c_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCPurchaseOrderCDetailsVO {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lc_purchase_order_short_c_detailsgen")
    @SequenceGenerator(name = "lc_purchase_order_c_detailscgen", sequenceName = "lc_purchase_order_c_detailsseq", initialValue = 1000000001, allocationSize = 1)
    @Column(name = "lc_purchase_order_c_details_id")
    private Long id;
	
	@ManyToOne
	@JoinColumn(name = "item")
	private ItemMasterVO item;
	
	@Column(name = "order_qty")
	private BigDecimal orderQty;
	
	@Column(name = "supplied_qty")
	private BigDecimal suppliedQty;
	
	@Column(name = "pending_qty")
	private BigDecimal pendingQty;
	
	@Column(name = "qty_reqd")
	private BigDecimal QtyReqd;
	
	@Column(name = "short_close_qty")
	private BigDecimal shortCloseQty;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "lc_purchase_order_short_c_basic_id")
	LCPurchaseOrderShortCVO lcPurchaseOrderShortCVO;
	
	

}
