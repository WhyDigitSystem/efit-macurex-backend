package com.efitops.basesetup.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.efitops.basesetup.exception.ApplicationException;

@Service
public interface ReportService {

	Map<String, Object> getRegularSaleCustomerWiseCumlReport(String fromdate, String todate, Long orgId)
			throws ApplicationException;

	Map<String, Object> getDespatchInstructionReport(String fromdate, String todate, String division, Long orgId,
			Long branch) throws ApplicationException;

	Map<String, Object> getSalesRegisterAppliancesReport(String fromdate, String todate, Long orgId, Long branch)
			throws ApplicationException;

	List<Map<String, Object>> getCustomerSalesRegisterAppliancesReport(Long orgId, Long branch)
			throws ApplicationException;

	Map<String, Object> getSalesRegisterCustomerBosch(String fromdate, String todate) throws ApplicationException;

	Map<String, Object> getCustomerAchievedDetailsReport(String myear, String under) throws ApplicationException;

	Map<String, Object> getSubContractingGrnForInwardInspectionReport(String asOnDate) throws ApplicationException;

	Map<String, Object> getPendingInternalIndentToBeIssuedReport(String fromDate, String toDate)
			throws ApplicationException;

	Map<String, Object> getscbillreport(String fromDate, String toDate, Long plant, Long orgId)
			throws ApplicationException;

	Map<String, Object> getBomReport(String asondt) throws ApplicationException;

	Map<String, Object> getRateContractReport(String frdt, String todt) throws ApplicationException;

	Map<String, Object> getSubContractingGrnReport(String frdt, String todt, String locid, String plantid)
			throws ApplicationException;

	

	
	
	

}
