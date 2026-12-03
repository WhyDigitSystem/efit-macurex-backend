package com.efitops.basesetup.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.efitops.basesetup.entity.ItemMasterVO;
import com.efitops.basesetup.entity.LocationVO;
import com.efitops.basesetup.entity.UnitMasterVO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LCDespatchDetailsDTO {
	
	private Long item;
	
	private Long unit;
	
	private String pdiNo;
	
	private LocalDate date;
	
	private String scheduleMonth;
	
	private BigDecimal plannedQty;
	
	private BigDecimal pendingQty;
	
	private Long fromLocation;
	
	private BigDecimal availableQty;
	
	private BigDecimal despQty;
	
	private BigDecimal noOfPackage;
	
	private String packageType;

}
