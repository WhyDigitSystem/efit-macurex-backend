package com.efitops.basesetup.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.efitops.basesetup.ResponseDTO.CostRateMasterResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDeliveryScheduleResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDespatchResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCInvoiceResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCMaterialReturnResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCPurchaseOrderShortResponseDTO;
import com.efitops.basesetup.common.CommonConstant;
import com.efitops.basesetup.common.UserConstants;
import com.efitops.basesetup.dto.CostRateMasterDTO;
import com.efitops.basesetup.dto.LCDeliveryScheduleDTO;
import com.efitops.basesetup.dto.LCInvoiceDTO;
import com.efitops.basesetup.dto.LCMaterialReturnDTO;
import com.efitops.basesetup.dto.LCPurchaseOrderShortCDTO;
import com.efitops.basesetup.dto.ResponseDTO;
import com.efitops.basesetup.entity.LCDespatchInstructionDTO;
import com.efitops.basesetup.service.LCInvoiceService;

@RestController
@RequestMapping("/api/lcinvoice")
public class LCInvoiceController extends BaseController {
	public static final Logger LOGGER = LoggerFactory.getLogger(OrderAcceptanceContoller.class);

	@Autowired
	LCInvoiceService lcInvoiceService;

	@PutMapping(value = "/createUpdateLCInvoice")
	public ResponseEntity<ResponseDTO> createUpdateLCInvoice(

			@RequestBody LCInvoiceDTO lcInvoiceDTO) {

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			Map<String, Object> lcInvoiceMap = lcInvoiceService.createUpdateLCInvoice(lcInvoiceDTO);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE, lcInvoiceMap.get("message"));

			responseObjectsMap.put("lcInvoiceVO", lcInvoiceMap.get("lcInvoiceVO"));

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			e.printStackTrace();

			responseDTO = createServiceResponseError(responseObjectsMap, e.getMessage(), e.getMessage());
		}

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCInvoiceById")
	public ResponseEntity<ResponseDTO> getLCInvoiceById(@RequestParam Long id) {

		String methodName = "getLCInvoiceById()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		String errorMsg = null;
		Map<String, Object> responseObjectsMap = new HashMap<>();
		ResponseDTO responseDTO = null;

		try {
			LCInvoiceResponseDTO lcInvoiceResponseDTO = lcInvoiceService.getLCInvoiceById(id);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE, "LC Invoice information retrieved successfully");
			responseObjectsMap.put("lcInvoiceResponseVO", lcInvoiceResponseDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {
			errorMsg = e.getMessage();
			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, errorMsg);

			responseDTO = createServiceResponseError(responseObjectsMap, "LC Invoice information retrieval failed",
					errorMsg);
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCInvoiceByOrgId")
	public ResponseEntity<ResponseDTO> getLCInvoiceByOrgId(@RequestParam Long orgId, @RequestParam Long branch) {

		String methodName = "getLCInvoiceByOrgId()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();
		ResponseDTO responseDTO;

		try {
			List<LCInvoiceResponseDTO> lcInvoiceResponseDTO = lcInvoiceService.getLCInvoiceByOrgId(orgId, branch);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE, "LC Invoice information retrieved successfully");
			responseObjectsMap.put("lcInvoiceResponseVO", lcInvoiceResponseDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {
			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap, "LC Invoice information retrieval failed",
					e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

//	lcdelivery schedule

	@PutMapping(value = "/createUpdateLCDeliverySchedule")
	public ResponseEntity<ResponseDTO> createUpdateLCDeliverySchedule(
			@RequestBody LCDeliveryScheduleDTO lcDeliveryScheduleDTO) {

		String methodName = "createUpdateLCDeliverySchedule()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();
		ResponseDTO responseDTO = null;

		try {

			Map<String, Object> lcDeliveryScheduleMap = lcInvoiceService
					.createUpdateLCDeliverySchedule(lcDeliveryScheduleDTO);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE, lcDeliveryScheduleMap.get("message"));

			responseObjectsMap.put("lcDeliveryScheduleVO", lcDeliveryScheduleMap.get("lcDeliveryScheduleVO"));

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap, "LC Delivery Schedule creation failed",
					e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCDeliveryScheduleById")
	public ResponseEntity<ResponseDTO> getLCDeliveryScheduleById(@RequestParam Long id) {

		String methodName = "getLCDeliveryScheduleById()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			LCDeliveryScheduleResponseDTO lcDeliveryScheduleResponseDTO = lcInvoiceService
					.getLCDeliveryScheduleById(id);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
					"LC Delivery Schedule information retrieved successfully");

			responseObjectsMap.put("lcDeliveryScheduleResponseVO", lcDeliveryScheduleResponseDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Delivery Schedule information retrieval failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCDeliveryScheduleByOrgId")
	public ResponseEntity<ResponseDTO> getLCDeliveryScheduleByOrgId(@RequestParam Long orgId,
			@RequestParam Long branch) {

		String methodName = "getLCDeliveryScheduleByOrgId()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			List<LCDeliveryScheduleResponseDTO> lcDeliveryScheduleResponseDTO = lcInvoiceService
					.getLCDeliveryScheduleByOrgId(orgId, branch);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
					"LC Delivery Schedule information retrieved successfully");

			responseObjectsMap.put("lcDeliveryScheduleResponseVO", lcDeliveryScheduleResponseDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Delivery Schedule information retrieval failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCDeliveryScheduleDocId")
	public ResponseEntity<ResponseDTO> getLCDeliveryScheduleDocId(@RequestParam Long orgId,
			@RequestParam String financialYear) {

		String methodName = "getLCDeliveryScheduleDocId()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			Map<String, Object> docIdResponse = lcInvoiceService.getLCDeliveryScheduleDocId(orgId, financialYear);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE, "LC Delivery Schedule DocId generated successfully");

			responseObjectsMap.putAll(docIdResponse);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap, "LC Delivery Schedule DocId generation failed",
					e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

//	despatch instruction

	@PutMapping("/createUpdateLCDespatchInstruction")
	public ResponseEntity<ResponseDTO> createUpdateLCDespatchInstruction(
			@RequestBody LCDespatchInstructionDTO lcDespatchInstructionDTO) {

		String methodName = "createUpdateLCDespatchInstruction()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			responseObjectsMap = lcInvoiceService.createUpdateLCDespatchInstruction(lcDespatchInstructionDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Despatch Instruction creation/update failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCDespatchById")
	public ResponseEntity<ResponseDTO> getLCDespatchById(@RequestParam Long id) {

		String methodName = "getLCDespatchById()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			LCDespatchResponseDTO lcDespatchResponseDTO = lcInvoiceService.getLCDespatchById(id);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
					"LC Despatch Instruction information retrieved successfully");

			responseObjectsMap.put("lcDespatchResponseVO", lcDespatchResponseDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Despatch Instruction information retrieval failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCDespatchByOrgId")
	public ResponseEntity<ResponseDTO> getLCDespatchByOrgId(@RequestParam Long orgId, @RequestParam Long branch) {

		String methodName = "getLCDespatchByOrgId()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			List<LCDespatchResponseDTO> lcDespatchResponseDTO = lcInvoiceService.getLCDespatchByOrgId(orgId, branch);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
					"LC Despatch Instruction information retrieved successfully");

			responseObjectsMap.put("lcDespatchResponseVO", lcDespatchResponseDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Despatch Instruction information retrieval failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCDespatchDocId")
	public ResponseEntity<ResponseDTO> getLCDespatchDocId(@RequestParam Long orgId,
			@RequestParam String financialYear) {

		String methodName = "getLCDespatchDocId()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			responseObjectsMap = lcInvoiceService.getLCDespatchDocId(orgId, financialYear);

			responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
					"LC Despatch Instruction DocId generated successfully");

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Despatch Instruction DocId generation failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getScheduleNoDropdownForLCDI")
	public ResponseEntity<ResponseDTO> getScheduleNoDropdownForLCDI(@RequestParam Long partyId,
			@RequestParam String monthYear, @RequestParam Long branch, @RequestParam Long orgId) {

		String methodName = "getScheduleNoDropdownForLCDI()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();
		ResponseDTO responseDTO = null;

		try {

			List<Map<String, Object>> scheduleList = lcInvoiceService.getScheduleNoDropdownForLCDI(partyId, monthYear,
					branch, orgId);

			responseObjectsMap.put("scheduleList", scheduleList);
			responseObjectsMap.put("message", "Schedule numbers fetched successfully");

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap, "Failed to fetch schedule numbers",
					e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

//	lcPurchaseOrderShort
	@PutMapping("/createUpdateLCPurchaseOrderShortC")
	public ResponseEntity<ResponseDTO> createUpdateLCPurchaseOrderShortC(
			@RequestBody LCPurchaseOrderShortCDTO lcPurchaseOrderShortCDTO) {

		String methodName = "createUpdateLCPurchaseOrderShortC()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		ResponseDTO responseDTO;

		try {

			responseObjectsMap = lcInvoiceService.createUpdateLCPurchaseOrderShortC(lcPurchaseOrderShortCDTO);

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap,
					"LC Purchase Order Short Close creation/update failed", e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}

	@GetMapping("/getLCPurchaseOrderShortCByOrgId")
	public ResponseEntity<ResponseDTO> getLCPurchaseOrderShortCByOrgId(@RequestParam Long orgId,
			@RequestParam Long branch) {

		String methodName = "getLCPurchaseOrderShortCByOrgId()";
		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();
		ResponseDTO responseDTO;

		try {
			List<LCPurchaseOrderShortResponseDTO> responseList = lcInvoiceService.getLCPurchaseOrderShortCByOrgId(orgId,
					branch);

			responseObjectsMap.put("lcPurchaseOrderShortCVO", responseList);
			responseObjectsMap.put("message", "LC Purchase Order Short Close Fetched Successfully");

			responseDTO = createServiceResponse(responseObjectsMap);

		} catch (Exception e) {
			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			responseDTO = createServiceResponseError(responseObjectsMap, "LC Purchase Order Short Close fetch failed",
					e.getMessage());
		}

		LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

		return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getLCPurchaseOrderShortCById")
	public ResponseEntity<ResponseDTO> getLCPurchaseOrderShortCById(
	        @RequestParam Long id) {

	    String methodName = "getLCPurchaseOrderShortCById()";
	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {
	        responseObjectsMap = lcInvoiceService.getLCPurchaseOrderShortCById(id);
	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {
	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(
	                responseObjectsMap,
	                "LC Purchase Order Short Close fetch failed",
	                e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getLCPurchaseOrderShortCDocId")
	public ResponseEntity<ResponseDTO> getLCPurchaseOrderShortCDocId(
	        @RequestParam Long orgId,
	        @RequestParam String financialYear) {

	    String methodName = "getLCPurchaseOrderShortCDocId()";
	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {
	        responseObjectsMap = lcInvoiceService.getLCPurchaseOrderShortCDocId(orgId, financialYear);

	        responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
	                "LC Purchase Order Short Close DocId generated successfully");

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {
	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(
	                responseObjectsMap,
	                "LC Purchase Order Short Close DocId generation failed",
	                e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	@PutMapping("/createUpdateLCMaterialReturn")
	public ResponseEntity<ResponseDTO> createUpdateLCMaterialReturn(
	        @RequestBody LCMaterialReturnDTO lcMaterialReturnDTO) {

	    String methodName = "createUpdateLCMaterialReturn()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        responseObjectsMap = lcInvoiceService
	                .createUpdateLCMaterialReturn(lcMaterialReturnDTO);

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "LC Material Return creation/update failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getLCMaterialReturnById")
	public ResponseEntity<ResponseDTO> getLCMaterialReturnById(
	        @RequestParam Long id) {

	    String methodName = "getLCMaterialReturnById()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        responseObjectsMap = lcInvoiceService.getLCMaterialReturnById(id);

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "LC Material Return fetch failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getLCMaterialReturnByOrgId")
	public ResponseEntity<ResponseDTO> getLCMaterialReturnByOrgId(
	        @RequestParam Long orgId,
	        @RequestParam Long branch) {

	    String methodName = "getLCMaterialReturnByOrgId()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        List<LCMaterialReturnResponseDTO> responseList =
	                lcInvoiceService.getLCMaterialReturnByOrgId(orgId, branch);

	        responseObjectsMap.put("lcMaterialReturnVO", responseList);

	        responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
	                "LC Material Return Fetched Successfully");

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "LC Material Return fetch failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getLCMaterialReturnDocId")
	public ResponseEntity<ResponseDTO> getLCMaterialReturnDocId(
	        @RequestParam Long orgId,
	        @RequestParam String financialYear) {

	    String methodName = "getLCMaterialReturnDocId()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        responseObjectsMap = lcInvoiceService
	                .getLCMaterialReturnDocId(orgId, financialYear);

	        responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
	                "LC Material Return DocId generated successfully");

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "LC Material Return DocId generation failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@PutMapping("/createUpdateCostRateMaster")
	public ResponseEntity<ResponseDTO> createUpdateCostRateMaster(
	        @RequestBody CostRateMasterDTO costRateMasterDTO) {

	    String methodName = "createUpdateCostRateMaster()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        responseObjectsMap = lcInvoiceService
	                .createUpdateCostRateMaster(costRateMasterDTO);

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "Cost Rate Master creation/update failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getCostRateMasterById")
	public ResponseEntity<ResponseDTO> getCostRateMasterById(@RequestParam Long id) {

	    String methodName = "getCostRateMasterById()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        responseObjectsMap = lcInvoiceService.getCostRateMasterById(id);

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "Cost Rate Master fetch failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getCostRateMasterByOrgId")
	public ResponseEntity<ResponseDTO> getCostRateMasterByOrgId(@RequestParam Long orgId) {

	    String methodName = "getCostRateMasterByOrgId()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        List<CostRateMasterResponseDTO> responseList =
	                lcInvoiceService.getCostRateMasterByOrgId(orgId);

	        responseObjectsMap.put("costRateMasterVO", responseList);

	        responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
	                "Cost Rate Master Fetched Successfully");

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "Cost Rate Master fetch failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	@GetMapping("/getCostRateMasterDocId")
	public ResponseEntity<ResponseDTO> getCostRateMasterDocId(
	        @RequestParam Long orgId,
	        @RequestParam String financialYear) {

	    String methodName = "getCostRateMasterDocId()";

	    LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

	    Map<String, Object> responseObjectsMap = new HashMap<>();
	    ResponseDTO responseDTO;

	    try {

	        responseObjectsMap = lcInvoiceService
	                .getCostRateMasterDocId(orgId, financialYear);

	        responseObjectsMap.put(CommonConstant.STRING_MESSAGE,
	                "Cost Rate Master DocId generated successfully");

	        responseDTO = createServiceResponse(responseObjectsMap);

	    } catch (Exception e) {

	        LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

	        responseDTO = createServiceResponseError(responseObjectsMap,
	                "Cost Rate Master DocId generation failed", e.getMessage());
	    }

	    LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);

	    return ResponseEntity.ok(responseDTO);
	}
	
	
	
}
