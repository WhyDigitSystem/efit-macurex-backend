package com.efitops.basesetup.service;

import java.util.List;
import java.util.Map;

import com.efitops.basesetup.ResponseDTO.CostRateMasterResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDeliveryScheduleResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDespatchResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCInvoiceResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCMaterialReturnResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCPurchaseOrderShortResponseDTO;
import com.efitops.basesetup.dto.CostRateMasterDTO;
import com.efitops.basesetup.dto.LCDeliveryScheduleDTO;
import com.efitops.basesetup.dto.LCInvoiceDTO;
import com.efitops.basesetup.dto.LCMaterialReturnDTO;
import com.efitops.basesetup.dto.LCPurchaseOrderShortCDTO;
import com.efitops.basesetup.entity.LCDespatchInstructionDTO;
import com.efitops.basesetup.exception.ApplicationException;

public interface LCInvoiceService {

	Map<String, Object> createUpdateLCInvoice(LCInvoiceDTO lcInvoiceDTO) throws ApplicationException;

	LCInvoiceResponseDTO getLCInvoiceById(Long id) throws ApplicationException;

	List<LCInvoiceResponseDTO> getLCInvoiceByOrgId(Long orgId, Long branch) throws ApplicationException;

	Map<String, Object> createUpdateLCDeliverySchedule(LCDeliveryScheduleDTO lcDeliveryScheduleDTO)
			throws ApplicationException;

	LCDeliveryScheduleResponseDTO getLCDeliveryScheduleById(Long id) throws ApplicationException;

	List<LCDeliveryScheduleResponseDTO> getLCDeliveryScheduleByOrgId(Long orgId, Long branch)
			throws ApplicationException;

	Map<String, Object> getLCDeliveryScheduleDocId(Long orgId, String financialYear)
	        throws ApplicationException;
	
	 Map<String, Object> createUpdateLCDespatchInstruction(
	            LCDespatchInstructionDTO lcDespatchInstructionDTO) throws ApplicationException;

	    LCDespatchResponseDTO getLCDespatchById(Long id) throws ApplicationException;

	    List<LCDespatchResponseDTO> getLCDespatchByOrgId(Long orgId, Long branch)
	            throws ApplicationException;

	    Map<String, Object> getLCDespatchDocId(Long orgId, String financialYear)
	            throws ApplicationException;

		List<Map<String, Object>> getScheduleNoDropdownForLCDI(Long partyId, String monnthYear, Long branch, Long orgId)
				throws ApplicationException;

		Map<String, Object> createUpdateLCPurchaseOrderShortC(LCPurchaseOrderShortCDTO dto) throws ApplicationException;

		Map<String, Object> getLCPurchaseOrderShortCById(Long id) throws ApplicationException;

		List<LCPurchaseOrderShortResponseDTO> getLCPurchaseOrderShortCByOrgId(Long orgId, Long branch)
				throws ApplicationException;

		Map<String, Object> getLCPurchaseOrderShortCDocId(Long orgId, String financialYear) throws ApplicationException;

		Map<String, Object> createUpdateLCMaterialReturn(LCMaterialReturnDTO dto) throws ApplicationException;

		Map<String, Object> getLCMaterialReturnById(Long id) throws ApplicationException;

		List<LCMaterialReturnResponseDTO> getLCMaterialReturnByOrgId(Long orgId, Long branch)
				throws ApplicationException;

		Map<String, Object> getLCMaterialReturnDocId(Long orgId, String financialYear) throws ApplicationException;

		Map<String, Object> createUpdateCostRateMaster(CostRateMasterDTO dto) throws ApplicationException;

		Map<String, Object> getCostRateMasterById(Long id) throws ApplicationException;

		List<CostRateMasterResponseDTO> getCostRateMasterByOrgId(Long orgId) throws ApplicationException;

		Map<String, Object> getCostRateMasterDocId(Long orgId, String financialYear) throws ApplicationException;
}
