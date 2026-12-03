package com.efitops.basesetup.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efitops.basesetup.ResponseDTO.CostRateMasterResponseDTO;
import com.efitops.basesetup.ResponseDTO.CustomerResponse1DTO;
import com.efitops.basesetup.ResponseDTO.DepartmentResponseDTO;
import com.efitops.basesetup.ResponseDTO.ItemResponse1DTO;
import com.efitops.basesetup.ResponseDTO.LCConsumedRMDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDeliverySchPlannedQtyResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDeliveryScheduleBOMResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDeliveryScheduleDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDeliveryScheduleResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDespatchDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCDespatchResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCInvoiceDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCInvoiceResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCInvoiceTaxDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCMaterialReturnDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCMaterialReturnResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCMaterialReturnTaxDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCPurchaseOrderShortCDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.LCPurchaseOrderShortResponseDTO;
import com.efitops.basesetup.ResponseDTO.LocationMasterResponseDTO;
import com.efitops.basesetup.ResponseDTO.UnitResponseDTO;
import com.efitops.basesetup.dto.BranchResponseDTO;
import com.efitops.basesetup.dto.CostRateMasterDTO;
import com.efitops.basesetup.dto.CurrencyResponseDTO;
import com.efitops.basesetup.dto.LCConsumedRMDetailsDTO;
import com.efitops.basesetup.dto.LCDeliverySchPlannedQtyDetailsDTO;
import com.efitops.basesetup.dto.LCDeliveryScheduleBOMDetailsDTO;
import com.efitops.basesetup.dto.LCDeliveryScheduleDTO;
import com.efitops.basesetup.dto.LCDeliveryScheduleDetailsDTO;
import com.efitops.basesetup.dto.LCDespatchDetailsDTO;
import com.efitops.basesetup.dto.LCInvoiceDTO;
import com.efitops.basesetup.dto.LCInvoiceDetailsDTO;
import com.efitops.basesetup.dto.LCInvoiceTaxDetailsDTO;
import com.efitops.basesetup.dto.LCMaterialReturnDTO;
import com.efitops.basesetup.dto.LCMaterialReturnDetailsDTO;
import com.efitops.basesetup.dto.LCMaterialReturnTaxDetailsDTO;
import com.efitops.basesetup.dto.LCPurchaseOrderShortCDTO;
import com.efitops.basesetup.dto.LCPurchaseOrderShortCDetailsDTO;
import com.efitops.basesetup.entity.BranchVO;
import com.efitops.basesetup.entity.CostRateMasterVO;
import com.efitops.basesetup.entity.CurrencyVO;
import com.efitops.basesetup.entity.CustomerVO;
import com.efitops.basesetup.entity.DepartmentVO;
import com.efitops.basesetup.entity.DocumentTypeMappingDetailsVO;
import com.efitops.basesetup.entity.GSTRateMasterVO;
import com.efitops.basesetup.entity.ItemMasterVO;
import com.efitops.basesetup.entity.LCConsumedRMDetailsVO;
import com.efitops.basesetup.entity.LCDeliveryBOMDetailsVO;
import com.efitops.basesetup.entity.LCDeliverySchPlannedQtyDetailsVO;
import com.efitops.basesetup.entity.LCDeliveryScheduleDetailsVO;
import com.efitops.basesetup.entity.LCDeliveryScheduleVO;
import com.efitops.basesetup.entity.LCDespatchDetailsVO;
import com.efitops.basesetup.entity.LCDespatchInstructionDTO;
import com.efitops.basesetup.entity.LCDespatchInstructionVO;
import com.efitops.basesetup.entity.LCInvoiceDetailsVO;
import com.efitops.basesetup.entity.LCInvoiceTaxDetailsVO;
import com.efitops.basesetup.entity.LCInvoiceVO;
import com.efitops.basesetup.entity.LCMaterialReturnDetailsVO;
import com.efitops.basesetup.entity.LCMaterialReturnTaxDetailsVO;
import com.efitops.basesetup.entity.LCMaterialReturnVo;
import com.efitops.basesetup.entity.LCPurchaseOrderCDetailsVO;
import com.efitops.basesetup.entity.LCPurchaseOrderShortCVO;
import com.efitops.basesetup.entity.LocationVO;
import com.efitops.basesetup.entity.UnitMasterVO;
import com.efitops.basesetup.exception.ApplicationException;
import com.efitops.basesetup.repository.BranchRepo;
import com.efitops.basesetup.repository.CostRateMasterRepo;
import com.efitops.basesetup.repository.CurrencyRepo;
import com.efitops.basesetup.repository.CustomerRepo;
import com.efitops.basesetup.repository.DepartmentRepo;
import com.efitops.basesetup.repository.DocumentTypeMappingDetailsRepo;
import com.efitops.basesetup.repository.GstRateMasterRepo;
import com.efitops.basesetup.repository.ItemMasterRepo;
import com.efitops.basesetup.repository.LCConsumedRMRepo;
import com.efitops.basesetup.repository.LCDeliverySchPlannedQtyRepo;
import com.efitops.basesetup.repository.LCDeliveryScheduleBOMDetailsRepo;
import com.efitops.basesetup.repository.LCDeliveryScheduleDetailsRepo;
import com.efitops.basesetup.repository.LCDeliveryScheduleRepo;
import com.efitops.basesetup.repository.LCDespatchDetailsRepo;
import com.efitops.basesetup.repository.LCDespatchRepo;
import com.efitops.basesetup.repository.LCInvoiceDetailsRepo;
import com.efitops.basesetup.repository.LCInvoiceRepo;
import com.efitops.basesetup.repository.LCInvoiceTaxDetailsRepo;
import com.efitops.basesetup.repository.LCMaterialReturnDetailsRepo;
import com.efitops.basesetup.repository.LCMaterialReturnRepo;
import com.efitops.basesetup.repository.LCMaterialReturnTaxDetailsRepo;
import com.efitops.basesetup.repository.LCPurchaseOrderShortCDetailsRepo;
import com.efitops.basesetup.repository.LCPurchaseOrderShortCRepo;
import com.efitops.basesetup.repository.LocationRepo;
import com.efitops.basesetup.repository.UnitMasterRepo;

@Service
public class LCInvoiceServiceImpl implements LCInvoiceService {

	@Autowired
	private LCInvoiceRepo lcInvoiceRepo;

	@Autowired
	private LCInvoiceDetailsRepo lcInvoiceDetailsRepo;

	@Autowired
	private LCConsumedRMRepo lcConsumedRMRepo;

	@Autowired
	private LCInvoiceTaxDetailsRepo lcInvoiceTaxDetailsRepo;

	@Autowired
	private DepartmentRepo departmentRepo;

	@Autowired
	private LocationRepo locationRepo;

	@Autowired
	private CustomerRepo customerRepo;

	@Autowired
	private BranchRepo branchRepo;

	@Autowired
	private ItemMasterRepo itemMasterRepo;

	@Autowired
	private UnitMasterRepo unitMasterRepo;

	@Autowired
	private GstRateMasterRepo gstRateRepo;

	@Autowired
	private DocumentTypeMappingDetailsRepo documentTypeMappingDetailsRepo;

	@Autowired
	private LCDeliveryScheduleRepo lcDeliveryScheduleRepo;

	@Autowired
	private LCDeliveryScheduleDetailsRepo lcDeliveryScheduleDetailsRepo;

	@Autowired
	private LCDeliveryScheduleBOMDetailsRepo lcDeliveryScheduleBOMDetailsRepo;

	@Autowired
	private LCDeliverySchPlannedQtyRepo lcDeliverySchPlannedQtyRepo;

	@Autowired
	private LCDespatchRepo lcDespatchRepo;

	@Autowired
	private LCDespatchDetailsRepo lcDespatchDetailsRepo;

	@Autowired
	private LCPurchaseOrderShortCRepo lcPurchaseOrderShortCRepo;

	@Autowired
	private LCPurchaseOrderShortCDetailsRepo lcPurchaseOrderShortCDetailsRepo;

	@Autowired
	private LCMaterialReturnRepo lcMaterialReturnRepo;

	@Autowired
	private LCMaterialReturnDetailsRepo lcMaterialReturnDetailsRepo;

	@Autowired
	private LCMaterialReturnTaxDetailsRepo lcMaterialReturnTaxDetailsRepo;

	@Autowired
	private CurrencyRepo currencyRepo;

	@Autowired
	private CostRateMasterRepo costRateMasterRepo;

	@Override
	@Transactional
	public Map<String, Object> createUpdateLCInvoice(LCInvoiceDTO lcInvoiceDTO) throws ApplicationException {

		String screenCode = "LCI";

		LCInvoiceVO lcInvoiceVO;
		String message;

		if (ObjectUtils.isNotEmpty(lcInvoiceDTO.getId())) {

			lcInvoiceVO = lcInvoiceRepo.findById(lcInvoiceDTO.getId())
					.orElseThrow(() -> new ApplicationException("LC Invoice Not Found"));

			lcInvoiceVO.setUpdatedBy(lcInvoiceDTO.getCreatedBy());

			message = "LC Invoice Updated Successfully";

			List<LCInvoiceDetailsVO> detailsList = lcInvoiceDetailsRepo.findByLcInvoiceVO(lcInvoiceVO);

			lcInvoiceDetailsRepo.deleteAll(detailsList);

			List<LCConsumedRMDetailsVO> consumedList = lcConsumedRMRepo.findByLcInvoiceVO(lcInvoiceVO);

			lcConsumedRMRepo.deleteAll(consumedList);

			List<LCInvoiceTaxDetailsVO> taxList = lcInvoiceTaxDetailsRepo.findByLcInvoiceVO(lcInvoiceVO);

			lcInvoiceTaxDetailsRepo.deleteAll(taxList);

		} else {

			lcInvoiceVO = new LCInvoiceVO();

			String docId = lcInvoiceRepo.getLCInvoiceDocId(lcInvoiceDTO.getOrgId(), lcInvoiceDTO.getFinancialYear(),
					screenCode);

			lcInvoiceVO.setDocId(docId);

			DocumentTypeMappingDetailsVO documentTypeMappingDetailsVO = documentTypeMappingDetailsRepo
					.findByOrgIdAndFinYearAndScreenCode(lcInvoiceDTO.getOrgId(), lcInvoiceDTO.getFinancialYear(),
							screenCode);

			if (documentTypeMappingDetailsVO == null) {
				throw new ApplicationException("Document Type Mapping Not Found");
			}

			documentTypeMappingDetailsVO.setLastNo(documentTypeMappingDetailsVO.getLastNo() + 1);

			documentTypeMappingDetailsRepo.save(documentTypeMappingDetailsVO);

			lcInvoiceVO.setCreatedBy(lcInvoiceDTO.getCreatedBy());
			lcInvoiceVO.setUpdatedBy(lcInvoiceDTO.getCreatedBy());

			message = "LC Invoice Created Successfully";
		}

		createUpdateLCInvoiceVOByLCInvoiceDTO(lcInvoiceDTO, lcInvoiceVO);

		lcInvoiceVO = lcInvoiceRepo.save(lcInvoiceVO);

		// Response

		LCInvoiceResponseDTO responseDTO = buildLCInvoiceResponse(lcInvoiceVO);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("lcInvoiceVO", responseDTO);

		return response;
	}

	private void createUpdateLCInvoiceVOByLCInvoiceDTO(LCInvoiceDTO lcInvoiceDTO, LCInvoiceVO lcInvoiceVO)
			throws ApplicationException {

		lcInvoiceVO.setBelongsTo(lcInvoiceDTO.getBelongsTo());

		lcInvoiceVO.setIndentNo(lcInvoiceDTO.getIndentNo());

		lcInvoiceVO.setScheduleNo(lcInvoiceDTO.getScheduleNo());

		lcInvoiceVO.setStockPosting(lcInvoiceDTO.getStockPosting());

		lcInvoiceVO.setLcpoNo(lcInvoiceDTO.getLcpoNo());

		lcInvoiceVO.setPdiNo(lcInvoiceDTO.getPdiNo());

		lcInvoiceVO.setTimeOfIssue(lcInvoiceDTO.getTimeOfIssue());

		lcInvoiceVO.setTimeOfRemoval(lcInvoiceDTO.getTimeOfRemoval());

		lcInvoiceVO.setFright(lcInvoiceDTO.getFright());

		lcInvoiceVO.setPaymentTerms(lcInvoiceDTO.getPaymentTerms());

		lcInvoiceVO.setModeOfTransport(lcInvoiceDTO.getModeOfTransport());

		lcInvoiceVO.setPackagesType(lcInvoiceDTO.getPackagesType());

		lcInvoiceVO.setAmountInWords(lcInvoiceDTO.getAmountInWords());

		lcInvoiceVO.setCreatedBy(lcInvoiceDTO.getCreatedBy());

		lcInvoiceVO.setUpdatedBy(ObjectUtils.isEmpty(lcInvoiceDTO.getCreatedBy()) ? lcInvoiceDTO.getCreatedBy()
				: lcInvoiceDTO.getCreatedBy());

		lcInvoiceVO.setActive(lcInvoiceDTO.isActive());

//	        lcInvoiceVO.setCancel(lcInvoiceDTO.isCancel());
//
//	        lcInvoiceVO.setCancelRemarks(lcInvoiceDTO.getCancelRemarks());

		lcInvoiceVO.setOrgId(lcInvoiceDTO.getOrgId());

		lcInvoiceVO.setFinancialYear(lcInvoiceDTO.getFinancialYear());

		lcInvoiceVO.setScreenCode("LCI");

		lcInvoiceVO.setScreenName("LCINVOICETAXINVOICE");

		// Department

		if (lcInvoiceDTO.getDepartment() != null && lcInvoiceDTO.getDepartment() > 0) {

			DepartmentVO department = departmentRepo.findById(lcInvoiceDTO.getDepartment())
					.orElseThrow(() -> new ApplicationException("Department Not Found"));

			lcInvoiceVO.setDepartment(department);
		}

		// Location

		if (lcInvoiceDTO.getLocation() != null && lcInvoiceDTO.getLocation() > 0) {

			LocationVO location = locationRepo.findById(lcInvoiceDTO.getLocation())
					.orElseThrow(() -> new ApplicationException("Location Not Found"));

			lcInvoiceVO.setLocation(location);
		}

		// Customer

		if (lcInvoiceDTO.getCustomerId() != null && lcInvoiceDTO.getCustomerId() > 0) {

			CustomerVO customer = customerRepo.findById(lcInvoiceDTO.getCustomerId())
					.orElseThrow(() -> new ApplicationException("Customer Not Found"));

			lcInvoiceVO.setCustomerId(customer);
		}

		// Branch

		if (lcInvoiceDTO.getBranch() != null && lcInvoiceDTO.getBranch() > 0) {

			BranchVO branch = branchRepo.findById(lcInvoiceDTO.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			lcInvoiceVO.setBranch(branch);
		}

		// LC Invoice Details

		List<LCInvoiceDetailsVO> itemDetailsList = new ArrayList<>();

		BigDecimal totalAmount = BigDecimal.ZERO;

		if (lcInvoiceDTO.getLcInvoiceDetailsDTO() != null) {

			for (LCInvoiceDetailsDTO dto : lcInvoiceDTO.getLcInvoiceDetailsDTO()) {

				LCInvoiceDetailsVO detailsVO = new LCInvoiceDetailsVO();

				if (dto.getOutGoingItemCode() != null && dto.getOutGoingItemCode() > 0) {

					ItemMasterVO item = itemMasterRepo.findById(dto.getOutGoingItemCode())
							.orElseThrow(() -> new ApplicationException("Outgoing Item Not Found"));

					detailsVO.setOutGoingItemCode(item);
				}

				if (dto.getUnit() != null && dto.getUnit() > 0) {

					UnitMasterVO unit = unitMasterRepo.findById(dto.getUnit())
							.orElseThrow(() -> new ApplicationException("Unit Not Found"));

					detailsVO.setUnit(unit);
				}

				if (dto.getTaxPercentage() != null && dto.getTaxPercentage() > 0) {

					GSTRateMasterVO gstRateVO = gstRateRepo.findById(dto.getTaxPercentage())
							.orElseThrow(() -> new ApplicationException("GST Rate Not Found"));

					detailsVO.setTaxPercentage(gstRateVO);
				}

				detailsVO.setTaxType(dto.getTaxType());

				detailsVO.setRate(dto.getRate());

				detailsVO.setAvailableQty(dto.getAvailableQty());

				detailsVO.setQty(dto.getQty());

				detailsVO.setNoOfPackage(dto.getNoOfPackage());

				detailsVO.setPackageType(dto.getPackageType());

				detailsVO.setAmount(dto.getAmount());

				detailsVO.setSgstRate(dto.getSgstRate());

				detailsVO.setSgstAmount(dto.getSgstAmount());

				detailsVO.setCgstRate(dto.getCgstRate());

				detailsVO.setCgstAmount(dto.getCgstAmount());

				detailsVO.setIgstRate(dto.getIgstRate());

				detailsVO.setIgstAmount(dto.getIgstAmount());

				BigDecimal amount = dto.getAmount() == null ? BigDecimal.ZERO : dto.getAmount();

				BigDecimal sgstAmount = dto.getSgstAmount() == null ? BigDecimal.ZERO : dto.getSgstAmount();

				BigDecimal cgstAmount = dto.getCgstAmount() == null ? BigDecimal.ZERO : dto.getCgstAmount();

				BigDecimal igstAmount = dto.getIgstAmount() == null ? BigDecimal.ZERO : dto.getIgstAmount();

				BigDecimal taxAmount = sgstAmount.add(cgstAmount).add(igstAmount);

				totalAmount = totalAmount.add(amount).add(taxAmount);

				detailsVO.setLcInvoiceVO(lcInvoiceVO);

				itemDetailsList.add(detailsVO);
			}
		}

		lcInvoiceVO.setLcInvoiceDetailsVO(itemDetailsList);

		// LC Consumed RM Details

		List<LCConsumedRMDetailsVO> consumedRMList = new ArrayList<>();

		if (lcInvoiceDTO.getLcConsumedRMDetailsDTO() != null) {

			for (LCConsumedRMDetailsDTO dto : lcInvoiceDTO.getLcConsumedRMDetailsDTO()) {

				LCConsumedRMDetailsVO consumedRMVO = new LCConsumedRMDetailsVO();

				if (dto.getItem() != null && dto.getItem() > 0) {

					ItemMasterVO item = itemMasterRepo.findById(dto.getItem())
							.orElseThrow(() -> new ApplicationException("Consumed RM Item Not Found"));

					consumedRMVO.setItem(item);
				}

				consumedRMVO.setConsumedQty(dto.getConsumedQty());

				consumedRMVO.setLcInvoiceVO(lcInvoiceVO);

				consumedRMList.add(consumedRMVO);
			}
		}

		lcInvoiceVO.setLcConsumedRMDetailsVO(consumedRMList);

		// LC Invoice Tax Details

		List<LCInvoiceTaxDetailsVO> taxDetailsList = new ArrayList<>();

		if (lcInvoiceDTO.getLcInvoiceTaxDetailsDTO() != null) {

			for (LCInvoiceTaxDetailsDTO dto : lcInvoiceDTO.getLcInvoiceTaxDetailsDTO()) {

				LCInvoiceTaxDetailsVO taxVO = new LCInvoiceTaxDetailsVO();

				taxVO.setParticulars(dto.getParticulars());

				taxVO.setAmount(dto.getAmount());

				taxVO.setGlAccountName(dto.getGlAccountName());

				taxVO.setLcInvoiceVO(lcInvoiceVO);

				taxDetailsList.add(taxVO);

				if (dto.getAmount() != null) {
					totalAmount = totalAmount.add(dto.getAmount());
				}
			}
		}

		lcInvoiceVO.setLcInvoiceTaxDetailsVO(taxDetailsList);

		lcInvoiceVO.setTotalAmount(totalAmount);
	}

	private LCInvoiceResponseDTO buildLCInvoiceResponse(LCInvoiceVO lcInvoiceVO) {

		LCInvoiceResponseDTO responseDTO = new LCInvoiceResponseDTO();

//		responseDTO.setId(lcInvoiceVO.getId());

		responseDTO.setDocId(lcInvoiceVO.getDocId());

		responseDTO.setDocDate(lcInvoiceVO.getDocDate());

		responseDTO.setBelongsTo(lcInvoiceVO.getBelongsTo());

		responseDTO.setIndentNo(lcInvoiceVO.getIndentNo());

		responseDTO.setScheduleNo(lcInvoiceVO.getScheduleNo());

		responseDTO.setStockPosting(lcInvoiceVO.getStockPosting());

		responseDTO.setLcpoNo(lcInvoiceVO.getLcpoNo());

		responseDTO.setPdiNo(lcInvoiceVO.getPdiNo());

		responseDTO.setTimeOfIssue(lcInvoiceVO.getTimeOfIssue());

		responseDTO.setTimeOfRemoval(lcInvoiceVO.getTimeOfRemoval());

		responseDTO.setFright(lcInvoiceVO.getFright());

		responseDTO.setPaymentTerms(lcInvoiceVO.getPaymentTerms());

		responseDTO.setModeOfTransport(lcInvoiceVO.getModeOfTransport());

		responseDTO.setPackagesType(lcInvoiceVO.getPackagesType());

		responseDTO.setTotalAmount(lcInvoiceVO.getTotalAmount());

		responseDTO.setAmountInWords(lcInvoiceVO.getAmountInWords());

		responseDTO.setCreatedBy(lcInvoiceVO.getCreatedBy());

//		responseDTO.setUpdatedBy(lcInvoiceVO.getUpdatedBy());

		responseDTO.setActive(lcInvoiceVO.isActive());

//		responseDTO.setCancel(lcInvoiceVO.isCancel());

//		responseDTO.setCancelRemarks(lcInvoiceVO.getCancelRemarks());

		responseDTO.setOrgId(lcInvoiceVO.getOrgId());

		responseDTO.setFinancialYear(lcInvoiceVO.getFinancialYear());

		// Department

		if (lcInvoiceVO.getDepartment() != null) {

			DepartmentResponseDTO departmentDTO = new DepartmentResponseDTO();

			BeanUtils.copyProperties(lcInvoiceVO.getDepartment(), departmentDTO);

			responseDTO.setDepartment(departmentDTO);
		}

		// Location

		if (lcInvoiceVO.getLocation() != null) {

			LocationMasterResponseDTO locationDTO = new LocationMasterResponseDTO();

			BeanUtils.copyProperties(lcInvoiceVO.getLocation(), locationDTO);

			responseDTO.setLocation(locationDTO);
		}

		// Customer

		if (lcInvoiceVO.getCustomerId() != null) {

			CustomerResponse1DTO customerDTO = new CustomerResponse1DTO();

			BeanUtils.copyProperties(lcInvoiceVO.getCustomerId(), customerDTO);

			responseDTO.setCustomerId(customerDTO);
		}

		// Branch

		if (lcInvoiceVO.getBranch() != null) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();

			branchDTO.setId(lcInvoiceVO.getBranch().getId());

			branchDTO.setBranchCode(lcInvoiceVO.getBranch().getBranchCode());

			branchDTO.setBranchName(lcInvoiceVO.getBranch().getBranchName());

			responseDTO.setBranch(branchDTO);
		}

		// LC Invoice Details

		List<LCInvoiceDetailsResponseDTO> detailsList = new ArrayList<>();

		if (lcInvoiceVO.getLcInvoiceDetailsVO() != null) {

			for (LCInvoiceDetailsVO detailsVO : lcInvoiceVO.getLcInvoiceDetailsVO()) {

				LCInvoiceDetailsResponseDTO detailsDTO = new LCInvoiceDetailsResponseDTO();

				if (detailsVO.getOutGoingItemCode() != null) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(detailsVO.getOutGoingItemCode(), itemDTO);

					detailsDTO.setOutGoingItemCode(itemDTO);
				}

				detailsDTO.setTaxType(detailsVO.getTaxType());

				if (detailsVO.getTaxPercentage() != null) {
					detailsDTO.setTaxPercentage(detailsVO.getTaxPercentage().getId());
				}

				if (detailsVO.getUnit() != null) {
					detailsDTO.setUnit(detailsVO.getUnit().getId());
				}

				detailsDTO.setRate(detailsVO.getRate());

				detailsDTO.setAvailableQty(detailsVO.getAvailableQty());

				detailsDTO.setQty(detailsVO.getQty());

				detailsDTO.setNoOfPackage(detailsVO.getNoOfPackage());

				detailsDTO.setPackageType(detailsVO.getPackageType());

				detailsDTO.setAmount(detailsVO.getAmount());

				detailsDTO.setSgstRate(detailsVO.getSgstRate());

				detailsDTO.setSgstAmount(detailsVO.getSgstAmount());

				detailsDTO.setCgstRate(detailsVO.getCgstRate());

				detailsDTO.setCgstAmount(detailsVO.getCgstAmount());

				detailsDTO.setIgstRate(detailsVO.getIgstRate());

				detailsDTO.setIgstAmount(detailsVO.getIgstAmount());

				detailsList.add(detailsDTO);
			}
		}

		responseDTO.setLcInvoiceDetailsResponseDTO(detailsList);

		// LC Consumed RM Details

		List<LCConsumedRMDetailsResponseDTO> consumedRMList = new ArrayList<>();

		if (lcInvoiceVO.getLcConsumedRMDetailsVO() != null) {

			for (LCConsumedRMDetailsVO consumedRMVO : lcInvoiceVO.getLcConsumedRMDetailsVO()) {

				LCConsumedRMDetailsResponseDTO consumedRMDTO = new LCConsumedRMDetailsResponseDTO();

				if (consumedRMVO.getItem() != null) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(consumedRMVO.getItem(), itemDTO);

					consumedRMDTO.setItem(itemDTO);
				}

				consumedRMDTO.setConsumedQty(consumedRMVO.getConsumedQty());

				consumedRMList.add(consumedRMDTO);
			}
		}

		responseDTO.setLcConsumedRMDetailsResponseDTO(consumedRMList);

		// LC Invoice Tax Details

		List<LCInvoiceTaxDetailsResponseDTO> taxList = new ArrayList<>();

		if (lcInvoiceVO.getLcInvoiceTaxDetailsVO() != null) {

			for (LCInvoiceTaxDetailsVO taxVO : lcInvoiceVO.getLcInvoiceTaxDetailsVO()) {

				LCInvoiceTaxDetailsResponseDTO taxDTO = new LCInvoiceTaxDetailsResponseDTO();

				taxDTO.setParticulars(taxVO.getParticulars());

				taxDTO.setAmount(taxVO.getAmount());

				taxDTO.setGlAccountName(taxVO.getGlAccountName());

				taxList.add(taxDTO);
			}
		}

		responseDTO.setLcInvoiceTaxDetailsResponseDTO(taxList);

		return responseDTO;
	}

	@Override
	public LCInvoiceResponseDTO getLCInvoiceById(Long id) throws ApplicationException {

		LCInvoiceVO lcInvoiceVO = lcInvoiceRepo.getLCInvoiceById(id);

		if (lcInvoiceVO == null) {
			throw new ApplicationException("LC Invoice Not Found");
		}

		return buildLCInvoiceResponse(lcInvoiceVO);
	}

	@Override
	public List<LCInvoiceResponseDTO> getLCInvoiceByOrgId(Long orgId, Long branch) throws ApplicationException {

		List<LCInvoiceVO> lcInvoiceList = lcInvoiceRepo.getLCInvoiceByOrgId(orgId, branch);

		if (lcInvoiceList == null || lcInvoiceList.isEmpty()) {
			throw new ApplicationException("LC Invoice Not Found");
		}

		List<LCInvoiceResponseDTO> responseList = new ArrayList<>();

		for (LCInvoiceVO lcInvoiceVO : lcInvoiceList) {
			responseList.add(buildLCInvoiceResponse(lcInvoiceVO));
		}

		return responseList;
	}

//	lcdeliverySchedule

	@Override
	@Transactional
	public Map<String, Object> createUpdateLCDeliverySchedule(LCDeliveryScheduleDTO lcDeliveryScheduleDTO)
			throws ApplicationException {

		String screenCode = "LCDLVS";

		LCDeliveryScheduleVO lcDeliveryScheduleVO;
		String message;

		if (ObjectUtils.isNotEmpty(lcDeliveryScheduleDTO.getId())) {

			lcDeliveryScheduleVO = lcDeliveryScheduleRepo.findById(lcDeliveryScheduleDTO.getId())
					.orElseThrow(() -> new ApplicationException("LC Delivery Schedule Not Found"));

			lcDeliveryScheduleVO.setUpdatedBy(lcDeliveryScheduleDTO.getCreatedBy());

			// Delete existing planned quantity details
			List<LCDeliveryScheduleDetailsVO> existingDetails = lcDeliveryScheduleDetailsRepo
					.findByLcDeliveryScheduleVO(lcDeliveryScheduleVO);

			for (LCDeliveryScheduleDetailsVO detailsVO : existingDetails) {

				List<LCDeliverySchPlannedQtyDetailsVO> plannedQtyList = lcDeliverySchPlannedQtyRepo
						.findByLcDeliveryScheduleDetailsVO(detailsVO);

				lcDeliverySchPlannedQtyRepo.deleteAll(plannedQtyList);
			}

			// Delete existing schedule details
			lcDeliveryScheduleDetailsRepo.deleteAll(existingDetails);

			// Delete existing BOM details
			List<LCDeliveryBOMDetailsVO> existingBOM = lcDeliveryScheduleBOMDetailsRepo
					.findByLcDeliveryScheduleVO(lcDeliveryScheduleVO);

			lcDeliveryScheduleBOMDetailsRepo.deleteAll(existingBOM);

			message = "LC Delivery Schedule Updated Successfully";

		} else {

			lcDeliveryScheduleVO = new LCDeliveryScheduleVO();

			String docId = lcDeliveryScheduleRepo.getLCDeliveryScheduleDocId(lcDeliveryScheduleDTO.getOrgId(),
					lcDeliveryScheduleDTO.getFinancialYear(), screenCode);

			lcDeliveryScheduleVO.setDocId(docId);

			lcDeliveryScheduleVO.setDocDate(LocalDate.now());

			DocumentTypeMappingDetailsVO documentTypeMappingDetailsVO = documentTypeMappingDetailsRepo
					.findByOrgIdAndFinYearAndScreenCode(lcDeliveryScheduleDTO.getOrgId(),
							lcDeliveryScheduleDTO.getFinancialYear(), screenCode);

			if (documentTypeMappingDetailsVO == null) {
				throw new ApplicationException("Document Type Mapping Not Found");
			}

			documentTypeMappingDetailsVO.setLastNo(documentTypeMappingDetailsVO.getLastNo() + 1);

			documentTypeMappingDetailsRepo.save(documentTypeMappingDetailsVO);

			lcDeliveryScheduleVO.setCreatedBy(lcDeliveryScheduleDTO.getCreatedBy());

			lcDeliveryScheduleVO.setUpdatedBy(lcDeliveryScheduleDTO.getCreatedBy());

			message = "LC Delivery Schedule Created Successfully";
		}

		// Map DTO to VO
		createUpdateLCDeliveryScheduleVOByDTO(lcDeliveryScheduleDTO, lcDeliveryScheduleVO);

		// Save parent and child records
		lcDeliveryScheduleVO = lcDeliveryScheduleRepo.save(lcDeliveryScheduleVO);

		// Build response
		LCDeliveryScheduleResponseDTO responseDTO = buildLCDeliveryScheduleResponse(lcDeliveryScheduleVO);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("lcDeliveryScheduleVO", responseDTO);

		return response;
	}

	private void createUpdateLCDeliveryScheduleVOByDTO(LCDeliveryScheduleDTO dto, LCDeliveryScheduleVO vo)
			throws ApplicationException {

		vo.setCreatedBy(dto.getCreatedBy());
		vo.setUpdatedBy(dto.getCreatedBy());

		vo.setActive(dto.isActive());
		vo.setCancel(dto.isCancel());

		vo.setOrgId(dto.getOrgId());
		vo.setFinancialYear(dto.getFinancialYear());

		vo.setScreenCode("LCDS");
		vo.setScreenName("LC DELIVERY SCHEDULE");

		vo.setMonthOfSchedule(dto.getMonthOfSchedule());
		vo.setMonthYear(dto.getMonthYear());
		vo.setRemarks(dto.getRemarks());

		// Branch
		if (dto.getBranch() != null && dto.getBranch() > 0) {

			BranchVO branch = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			vo.setBranch(branch);
		}

		// Customer
		if (dto.getCustomerId() != null && dto.getCustomerId() > 0) {

			CustomerVO customer = customerRepo.findById(dto.getCustomerId())
					.orElseThrow(() -> new ApplicationException("Customer Not Found"));

			vo.setCustomerId(customer);
		}

		// Schedule Details
		List<LCDeliveryScheduleDetailsVO> detailsList = new ArrayList<>();

		if (dto.getLcDeliveryScheduleDetailsDTO() != null) {

			for (LCDeliveryScheduleDetailsDTO detailsDTO : dto.getLcDeliveryScheduleDetailsDTO()) {

				LCDeliveryScheduleDetailsVO detailsVO = new LCDeliveryScheduleDetailsVO();

				detailsVO.setLcPONO(detailsDTO.getLcPONO());
				detailsVO.setPoQty(detailsDTO.getPoQty());
				detailsVO.setPendingQty(detailsDTO.getPendingQty());
				detailsVO.setPlannedQty(detailsDTO.getPlannedQty());

				// Item
				if (detailsDTO.getItem() != null && detailsDTO.getItem() > 0) {

					ItemMasterVO item = itemMasterRepo.findById(detailsDTO.getItem())
							.orElseThrow(() -> new ApplicationException("Item Not Found"));

					detailsVO.setItem(item);
				}

				// Unit
				if (detailsDTO.getUnit() != null && detailsDTO.getUnit() > 0) {

					UnitMasterVO unit = unitMasterRepo.findById(detailsDTO.getUnit())
							.orElseThrow(() -> new ApplicationException("Unit Not Found"));

					detailsVO.setUnit(unit);
				}

				// Planned Qty Details
				List<LCDeliverySchPlannedQtyDetailsVO> plannedQtyList = new ArrayList<>();

				if (detailsDTO.getLcDeliverySchPlannedQtyDetailsDTO() != null) {

					for (LCDeliverySchPlannedQtyDetailsDTO plannedDTO : detailsDTO
							.getLcDeliverySchPlannedQtyDetailsDTO()) {

						LCDeliverySchPlannedQtyDetailsVO plannedVO = new LCDeliverySchPlannedQtyDetailsVO();

						plannedVO.setDayNo(plannedDTO.getDayNo());
						plannedVO.setDeliveryQty(plannedDTO.getDeliveryQty());

						plannedVO.setLcDeliveryScheduleDetailsVO(detailsVO);

						plannedQtyList.add(plannedVO);
					}
				}

				detailsVO.setLcDeliverySchPlannedQtyDetailsVO(plannedQtyList);

				detailsVO.setLcDeliveryScheduleVO(vo);

				detailsList.add(detailsVO);
			}
		}

		vo.setLcDeliveryScheduleDetailsVO(detailsList);

		// BOM Details
		List<LCDeliveryBOMDetailsVO> bomList = new ArrayList<>();

		if (dto.getLcDeliveryScheduleBOMDetailsDTO() != null) {

			for (LCDeliveryScheduleBOMDetailsDTO bomDTO : dto.getLcDeliveryScheduleBOMDetailsDTO()) {

				LCDeliveryBOMDetailsVO bomVO = new LCDeliveryBOMDetailsVO();

				if (bomDTO.getItem() != null && bomDTO.getItem() > 0) {

					ItemMasterVO item = itemMasterRepo.findById(bomDTO.getItem())
							.orElseThrow(() -> new ApplicationException("BOM Item Not Found"));

					bomVO.setItem(item);
				}

				bomVO.setLcDeliveryScheduleVO(vo);

				bomList.add(bomVO);
			}
		}

		vo.setLcDeliveryBOMDetailsVO(bomList);
	}

	private LCDeliveryScheduleResponseDTO buildLCDeliveryScheduleResponse(LCDeliveryScheduleVO vo) {

		LCDeliveryScheduleResponseDTO responseDTO = new LCDeliveryScheduleResponseDTO();

		responseDTO.setId(vo.getId());
		responseDTO.setDocId(vo.getDocId());
		responseDTO.setDocDate(vo.getDocDate());

		responseDTO.setCreatedBy(vo.getCreatedBy());
//		responseDTO.setUpdatedBy(vo.getUpdatedBy());

		responseDTO.setActive(vo.isActive());
//		responseDTO.setCancel(vo.isCancel());
		responseDTO.setCancelRemarks(vo.getCancelRemarks());

		responseDTO.setOrgId(vo.getOrgId());
		responseDTO.setFinancialYear(vo.getFinancialYear());

		responseDTO.setMonthOfSchedule(vo.getMonthOfSchedule());
		responseDTO.setMonthYear(vo.getMonthYear());
		responseDTO.setRemarks(vo.getRemarks());

		// Branch
		if (vo.getBranch() != null) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();

			branchDTO.setId(vo.getBranch().getId());
			branchDTO.setBranchCode(vo.getBranch().getBranchCode());
			branchDTO.setBranchName(vo.getBranch().getBranchName());

			responseDTO.setBranch(branchDTO);
		}

		// Customer
		if (vo.getCustomerId() != null) {

			CustomerResponse1DTO customerDTO = new CustomerResponse1DTO();

			BeanUtils.copyProperties(vo.getCustomerId(), customerDTO);

			responseDTO.setCustomerId(customerDTO);
		}

		// Schedule Details
		List<LCDeliveryScheduleDetailsResponseDTO> detailsResponseList = new ArrayList<>();

		if (vo.getLcDeliveryScheduleDetailsVO() != null) {

			for (LCDeliveryScheduleDetailsVO detailsVO : vo.getLcDeliveryScheduleDetailsVO()) {

				LCDeliveryScheduleDetailsResponseDTO detailsDTO = new LCDeliveryScheduleDetailsResponseDTO();

				detailsDTO.setId(detailsVO.getId());
				detailsDTO.setLcPONO(detailsVO.getLcPONO());

				detailsDTO.setPoQty(detailsVO.getPoQty());
				detailsDTO.setPendingQty(detailsVO.getPendingQty());
				detailsDTO.setPlannedQty(detailsVO.getPlannedQty());

				// Item
				if (detailsVO.getItem() != null) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(detailsVO.getItem(), itemDTO);

					detailsDTO.setItem(itemDTO);
				}

				// Unit
				if (detailsVO.getUnit() != null) {

					UnitResponseDTO unitDTO = new UnitResponseDTO();

					BeanUtils.copyProperties(detailsVO.getUnit(), unitDTO);

					detailsDTO.setUnit(unitDTO);
				}

				// Planned Qty Details
				List<LCDeliverySchPlannedQtyResponseDTO> plannedQtyResponseList = new ArrayList<>();

				if (detailsVO.getLcDeliverySchPlannedQtyDetailsVO() != null) {

					for (LCDeliverySchPlannedQtyDetailsVO plannedVO : detailsVO.getLcDeliverySchPlannedQtyDetailsVO()) {

						LCDeliverySchPlannedQtyResponseDTO plannedDTO = new LCDeliverySchPlannedQtyResponseDTO();

						plannedDTO.setId(plannedVO.getId());
						plannedDTO.setDayNo(plannedVO.getDayNo());
						plannedDTO.setDeliveryQty(plannedVO.getDeliveryQty());

						plannedQtyResponseList.add(plannedDTO);
					}
				}

				detailsDTO.setLCDeliverySchPlannedQtyResponseDTO(plannedQtyResponseList);

				detailsResponseList.add(detailsDTO);
			}
		}

		responseDTO.setLcDeliveryScheduleDetailsResponseDTO(detailsResponseList);

		// BOM Details
		List<LCDeliveryScheduleBOMResponseDTO> bomResponseList = new ArrayList<>();

		if (vo.getLcDeliveryBOMDetailsVO() != null) {

			for (LCDeliveryBOMDetailsVO bomVO : vo.getLcDeliveryBOMDetailsVO()) {

				LCDeliveryScheduleBOMResponseDTO bomDTO = new LCDeliveryScheduleBOMResponseDTO();

				bomDTO.setId(bomVO.getId());

				if (bomVO.getItem() != null) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(bomVO.getItem(), itemDTO);

					bomDTO.setItem(itemDTO);
				}

				bomResponseList.add(bomDTO);
			}
		}

		responseDTO.setLcDeliveryScheduleBOMResponseDTO(bomResponseList);

		return responseDTO;
	}

	@Override
	public LCDeliveryScheduleResponseDTO getLCDeliveryScheduleById(Long id) throws ApplicationException {

		LCDeliveryScheduleVO vo = lcDeliveryScheduleRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("LC Delivery Schedule Not Found"));

		return buildLCDeliveryScheduleResponse(vo);
	}

	@Override
	public List<LCDeliveryScheduleResponseDTO> getLCDeliveryScheduleByOrgId(Long orgId, Long branch)
			throws ApplicationException {

		List<LCDeliveryScheduleVO> scheduleList = lcDeliveryScheduleRepo.getLCDeliveryScheduleByOrgId(orgId, branch);

		List<LCDeliveryScheduleResponseDTO> responseList = new ArrayList<>();

		for (LCDeliveryScheduleVO vo : scheduleList) {

			LCDeliveryScheduleResponseDTO responseDTO = buildLCDeliveryScheduleResponse(vo);

			responseList.add(responseDTO);
		}

		return responseList;
	}

	@Override
	public Map<String, Object> getLCDeliveryScheduleDocId(Long orgId, String financialYear)
			throws ApplicationException {

		String screenCode = "LCDS";

		String docId = lcDeliveryScheduleRepo.getLCDeliveryScheduleDocId(orgId, financialYear, screenCode);

		if (StringUtils.isBlank(docId)) {
			throw new ApplicationException("LC Delivery Schedule DocId Not Found");
		}

		Map<String, Object> responseObjectsMap = new HashMap<>();

		responseObjectsMap.put("docId", docId);

		return responseObjectsMap;
	}
//	despatch instruction

	@Override
	@Transactional
	public Map<String, Object> createUpdateLCDespatchInstruction(LCDespatchInstructionDTO lcDespatchInstructionDTO)
			throws ApplicationException {

		String screenCode = "LCDI";

		LCDespatchInstructionVO lcDespatchInstructionVO;
		String message;

		if (ObjectUtils.isNotEmpty(lcDespatchInstructionDTO.getId())) {

			lcDespatchInstructionVO = lcDespatchRepo.findById(lcDespatchInstructionDTO.getId())
					.orElseThrow(() -> new ApplicationException("LC Despatch Instruction Not Found"));

			lcDespatchInstructionVO.setUpdatedBy(lcDespatchInstructionDTO.getCreatedBy());

			// Delete existing details
			List<LCDespatchDetailsVO> existingDetails = lcDespatchDetailsRepo
					.findByLcDespatchInstructionVO(lcDespatchInstructionVO);

			lcDespatchDetailsRepo.deleteAll(existingDetails);

			message = "LC Despatch Instruction Updated Successfully";

		} else {

			lcDespatchInstructionVO = new LCDespatchInstructionVO();

			String docId = lcDespatchRepo.getLCDespatchDocId(lcDespatchInstructionDTO.getOrgId(),
					lcDespatchInstructionDTO.getFinancialYear(), screenCode);

			lcDespatchInstructionVO.setDocId(docId);
			lcDespatchInstructionVO.setDocDate(LocalDate.now());

			DocumentTypeMappingDetailsVO documentTypeMappingDetailsVO = documentTypeMappingDetailsRepo
					.findByOrgIdAndFinYearAndScreenCode(lcDespatchInstructionDTO.getOrgId(),
							lcDespatchInstructionDTO.getFinancialYear(), screenCode);

			if (documentTypeMappingDetailsVO == null) {
				throw new ApplicationException("Document Type Mapping Not Found");
			}

			documentTypeMappingDetailsVO.setLastNo(documentTypeMappingDetailsVO.getLastNo() + 1);

			documentTypeMappingDetailsRepo.save(documentTypeMappingDetailsVO);

			lcDespatchInstructionVO.setCreatedBy(lcDespatchInstructionDTO.getCreatedBy());
			lcDespatchInstructionVO.setUpdatedBy(lcDespatchInstructionDTO.getCreatedBy());

			message = "LC Despatch Instruction Created Successfully";
		}

		// Map DTO to VO
		createUpdateLCDespatchInstructionVOByDTO(lcDespatchInstructionDTO, lcDespatchInstructionVO);

		// Save parent and child records
		lcDespatchInstructionVO = lcDespatchRepo.save(lcDespatchInstructionVO);

		// Build response
		LCDespatchResponseDTO responseDTO = buildLCDespatchInstructionResponse(lcDespatchInstructionVO);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("lcDespatchInstructionVO", responseDTO);

		return response;
	}

	private void createUpdateLCDespatchInstructionVOByDTO(LCDespatchInstructionDTO dto, LCDespatchInstructionVO vo)
			throws ApplicationException {

		vo.setCreatedBy(dto.getCreatedBy());
		vo.setUpdatedBy(dto.getCreatedBy());

		vo.setActive(dto.isActive());

		vo.setCancelRemarks(dto.getCancelRemarks());

		vo.setOrgId(dto.getOrgId());
		vo.setFinancialYear(dto.getFinancialYear());

		vo.setScreenCode("LCDI");
		vo.setScreenName("LC DESPATCH INSTRUCTION");

		vo.setScheduleNo(dto.getScheduleNo());
		vo.setPaymentTerms(dto.getPaymentTerms());
		vo.setModeOfTransport(dto.getModeOfTransport());
		vo.setDeliveryInstructions(dto.getDeliveryInstructions());
		vo.setFreight(dto.getFreight());
		vo.setInsurance(dto.getInsurance());
		vo.setConsignee(dto.getConsignee());

		// Branch
		if (dto.getBranch() != null && dto.getBranch() > 0) {

			BranchVO branch = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			vo.setBranch(branch);
		}

		// Customer
		if (dto.getCustomer() != null && dto.getCustomer() > 0) {

			CustomerVO customer = customerRepo.findById(dto.getCustomer())
					.orElseThrow(() -> new ApplicationException("Customer Not Found"));

			vo.setCustomer(customer);
		}

		// Despatch Details
		List<LCDespatchDetailsVO> detailsList = new ArrayList<>();

		if (dto.getLcDespatchDetailsDTO() != null) {

			for (LCDespatchDetailsDTO detailsDTO : dto.getLcDespatchDetailsDTO()) {

				LCDespatchDetailsVO detailsVO = new LCDespatchDetailsVO();

				detailsVO.setPdiNo(detailsDTO.getPdiNo());
				detailsVO.setDate(detailsDTO.getDate());
				detailsVO.setScheduleMonth(detailsDTO.getScheduleMonth());
				detailsVO.setPlannedQty(detailsDTO.getPlannedQty());
				detailsVO.setPendingQty(detailsDTO.getPendingQty());
				detailsVO.setAvailableQty(detailsDTO.getAvailableQty());
				detailsVO.setDespQty(detailsDTO.getDespQty());
				detailsVO.setNoOfPackage(detailsDTO.getNoOfPackage());
				detailsVO.setPackageType(detailsDTO.getPackageType());

				// Item
				if (detailsDTO.getItem() != null && detailsDTO.getItem() > 0) {

					ItemMasterVO item = itemMasterRepo.findById(detailsDTO.getItem())
							.orElseThrow(() -> new ApplicationException("Item Not Found"));

					detailsVO.setItem(item);
				}

				// Unit
				if (detailsDTO.getUnit() != null && detailsDTO.getUnit() > 0) {

					UnitMasterVO unit = unitMasterRepo.findById(detailsDTO.getUnit())
							.orElseThrow(() -> new ApplicationException("Unit Not Found"));

					detailsVO.setUnit(unit);
				}

				// From Location
				if (detailsDTO.getFromLocation() != null && detailsDTO.getFromLocation() > 0) {

					LocationVO location = locationRepo.findById(detailsDTO.getFromLocation())
							.orElseThrow(() -> new ApplicationException("Location Not Found"));

					detailsVO.setFromLocation(location);
				}

				detailsVO.setLcDespatchInstructionVO(vo);

				detailsList.add(detailsVO);
			}
		}

		vo.setLcDespatchDetailsVO(detailsList);
	}

	private LCDespatchResponseDTO buildLCDespatchInstructionResponse(LCDespatchInstructionVO vo) {

		LCDespatchResponseDTO responseDTO = new LCDespatchResponseDTO();

		responseDTO.setId(vo.getId());
		responseDTO.setDocId(vo.getDocId());
		responseDTO.setDocDate(vo.getDocDate());

		responseDTO.setCreatedBy(vo.getCreatedBy());
		responseDTO.setActive(vo.isActive());
		responseDTO.setCancelRemarks(vo.getCancelRemarks());

		responseDTO.setOrgId(vo.getOrgId());
		responseDTO.setFinancialYear(vo.getFinancialYear());

		responseDTO.setScheduleNo(vo.getScheduleNo());
		responseDTO.setPaymentTerms(vo.getPaymentTerms());
		responseDTO.setModeOfTransport(vo.getModeOfTransport());
		responseDTO.setDeliveryInstructions(vo.getDeliveryInstructions());
		responseDTO.setFreight(vo.getFreight());
		responseDTO.setInsurance(vo.getInsurance());
		responseDTO.setConsignee(vo.getConsignee());

		// Branch
		if (vo.getBranch() != null) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();

			branchDTO.setId(vo.getBranch().getId());
			branchDTO.setBranchCode(vo.getBranch().getBranchCode());
			branchDTO.setBranchName(vo.getBranch().getBranchName());

			responseDTO.setBranch(branchDTO);
		}

		// Customer
		if (vo.getCustomer() != null) {

			CustomerResponse1DTO customerDTO = new CustomerResponse1DTO();

			BeanUtils.copyProperties(vo.getCustomer(), customerDTO);

			responseDTO.setCustomer(customerDTO);
		}

		// Despatch Details
		List<LCDespatchDetailsResponseDTO> detailsResponseList = new ArrayList<>();

		if (vo.getLcDespatchDetailsVO() != null) {

			for (LCDespatchDetailsVO detailsVO : vo.getLcDespatchDetailsVO()) {

				LCDespatchDetailsResponseDTO detailsDTO = new LCDespatchDetailsResponseDTO();

				detailsDTO.setPdiNo(detailsVO.getPdiNo());
				detailsDTO.setDate(detailsVO.getDate());
				detailsDTO.setScheduleMonth(detailsVO.getScheduleMonth());

				detailsDTO.setPlannedQty(detailsVO.getPlannedQty());
				detailsDTO.setPendingQty(detailsVO.getPendingQty());
				detailsDTO.setAvailableQty(detailsVO.getAvailableQty());
				detailsDTO.setDespQty(detailsVO.getDespQty());
				detailsDTO.setNoOfPackage(detailsVO.getNoOfPackage());
				detailsDTO.setPackageType(detailsVO.getPackageType());

				// Item
				if (detailsVO.getItem() != null) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(detailsVO.getItem(), itemDTO);

					detailsDTO.setItem(itemDTO);
				}

				// Unit
				if (detailsVO.getUnit() != null) {

					UnitResponseDTO unitDTO = new UnitResponseDTO();

					BeanUtils.copyProperties(detailsVO.getUnit(), unitDTO);

					detailsDTO.setUnit(unitDTO);
				}

				// From Location
				if (detailsVO.getFromLocation() != null) {

					LocationMasterResponseDTO locationDTO = new LocationMasterResponseDTO();

					BeanUtils.copyProperties(detailsVO.getFromLocation(), locationDTO);

					detailsDTO.setFromLocation(locationDTO);
				}

				detailsResponseList.add(detailsDTO);
			}
		}

		responseDTO.setLcDespatchDetailsResponseDTO(detailsResponseList);

		return responseDTO;
	}

	@Override
	public Map<String, Object> getLCDespatchDocId(Long orgId, String financialYear) throws ApplicationException {

		String screenCode = "LCDI";

		String docId = lcDespatchRepo.getLCDespatchDocId(orgId, financialYear, screenCode);

		if (StringUtils.isBlank(docId)) {
			throw new ApplicationException("LC Despatch Instruction DocId Not Found");
		}

		Map<String, Object> responseObjectsMap = new HashMap<>();

		responseObjectsMap.put("docId", docId);

		return responseObjectsMap;
	}

	@Override
	public LCDespatchResponseDTO getLCDespatchById(Long id) throws ApplicationException {

		LCDespatchInstructionVO lcDespatchInstructionVO = lcDespatchRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("LC Despatch Instruction Not Found"));

		LCDespatchResponseDTO responseDTO = buildLCDespatchInstructionResponse(lcDespatchInstructionVO);

		return responseDTO;
	}

	@Override
	public List<LCDespatchResponseDTO> getLCDespatchByOrgId(Long orgId, Long branch) throws ApplicationException {

		List<LCDespatchInstructionVO> lcDespatchInstructionVOList = lcDespatchRepo.getLCDespatchByOrgId(orgId, branch);

		List<LCDespatchResponseDTO> responseDTOList = new ArrayList<>();

		for (LCDespatchInstructionVO lcDespatchInstructionVO : lcDespatchInstructionVOList) {

			LCDespatchResponseDTO responseDTO = buildLCDespatchInstructionResponse(lcDespatchInstructionVO);

			responseDTOList.add(responseDTO);
		}

		return responseDTOList;
	}

	@Override
	public List<Map<String, Object>> getScheduleNoDropdownForLCDI(Long partyId, String monthYear, Long branch,
			Long orgId) throws ApplicationException {

		List<Object[]> scheduleList = lcDespatchRepo.getScheduleNoDropdownForLCDI(partyId, monthYear, branch, orgId);

		List<Map<String, Object>> responseList = new ArrayList<>();

		for (Object[] obj : scheduleList) {

			Map<String, Object> responseMap = new HashMap<>();

			responseMap.put("lcdvbasicID", obj[0]);
			responseMap.put("divno", obj[1]);
			responseMap.put("divdt", obj[2]);

			responseList.add(responseMap);
		}

		return responseList;
	}

//	LCPurchaseOrderShortC
	@Override
	@Transactional
	public Map<String, Object> createUpdateLCPurchaseOrderShortC(LCPurchaseOrderShortCDTO dto)
			throws ApplicationException {

		String screenCode = "LCPOSC";

		LCPurchaseOrderShortCVO vo;
		String message;

		if (ObjectUtils.isNotEmpty(dto.getId())) {

			vo = lcPurchaseOrderShortCRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("LC Purchase Order Short Close Not Found"));

			vo.setUpdatedBy(dto.getCreatedBy());

			List<LCPurchaseOrderCDetailsVO> existingDetails = lcPurchaseOrderShortCDetailsRepo
					.findByLcPurchaseOrderShortCVO(vo);

			lcPurchaseOrderShortCDetailsRepo.deleteAll(existingDetails);

			message = "LC Purchase Order Short Close Updated Successfully";

		} else {

			vo = new LCPurchaseOrderShortCVO();

			String docId = lcPurchaseOrderShortCRepo.getLCPurchaseOrderShortCDocId(dto.getOrgId(),
					dto.getFinancialYear(), screenCode);

			vo.setDocId(docId);
			vo.setDocDate(LocalDate.now());

			DocumentTypeMappingDetailsVO mapping = documentTypeMappingDetailsRepo
					.findByOrgIdAndFinYearAndScreenCode(dto.getOrgId(), dto.getFinancialYear(), screenCode);

			if (mapping == null) {
				throw new ApplicationException("Document Type Mapping Not Found");
			}

			mapping.setLastNo(mapping.getLastNo() + 1);
			documentTypeMappingDetailsRepo.save(mapping);

			vo.setCreatedBy(dto.getCreatedBy());
			vo.setUpdatedBy(dto.getCreatedBy());

			message = "LC Purchase Order Short Close Created Successfully";
		}

		createUpdateLCPurchaseOrderShortCVOByDTO(dto, vo);

		vo = lcPurchaseOrderShortCRepo.save(vo);

		LCPurchaseOrderShortResponseDTO responseDTO = buildLCPurchaseOrderShortCResponse(vo);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("lcPurchaseOrderShortCVO", responseDTO);

		return response;
	}

	private void createUpdateLCPurchaseOrderShortCVOByDTO(LCPurchaseOrderShortCDTO dto, LCPurchaseOrderShortCVO vo)
			throws ApplicationException {

		vo.setCreatedBy(dto.getCreatedBy());
		vo.setUpdatedBy(dto.getCreatedBy());
		vo.setActive(dto.isActive());
		vo.setCancelRemarks(dto.getCancelRemarks());
		vo.setOrgId(dto.getOrgId());
		vo.setFinancialYear(dto.getFinancialYear());

		vo.setSaNo(dto.getSaNo());
		vo.setReferenceForShortClose(dto.getReferenceForShortClose());

		vo.setScreenCode("LCPOSC");
		vo.setScreenName("LC PURCHASE ORDER SHORT C");

		// Branch
		if (ObjectUtils.isNotEmpty(dto.getBranch())) {

			BranchVO branchVO = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			vo.setBranch(branchVO);
		}

		// Customer
		if (ObjectUtils.isNotEmpty(dto.getCustomer())) {

			CustomerVO customerVO = customerRepo.findById(dto.getCustomer())
					.orElseThrow(() -> new ApplicationException("Customer Not Found"));

			vo.setCustomer(customerVO);
		}

		// Details
		List<LCPurchaseOrderCDetailsVO> detailsList = new ArrayList<>();

		if (ObjectUtils.isNotEmpty(dto.getLcPurchaseOrderShortCDetailsDTO())) {

			for (LCPurchaseOrderShortCDetailsDTO detailsDTO : dto.getLcPurchaseOrderShortCDetailsDTO()) {

				LCPurchaseOrderCDetailsVO detailsVO = new LCPurchaseOrderCDetailsVO();

				detailsVO.setOrderQty(detailsDTO.getOrderQty());
				detailsVO.setSuppliedQty(detailsDTO.getSuppliedQty());
				detailsVO.setPendingQty(detailsDTO.getPendingQty());
				detailsVO.setQtyReqd(detailsDTO.getQtyReqd());
				detailsVO.setShortCloseQty(detailsDTO.getShortCloseQty());

				// Item
				if (ObjectUtils.isNotEmpty(detailsDTO.getItem())) {

					ItemMasterVO itemVO = itemMasterRepo.findById(detailsDTO.getItem())
							.orElseThrow(() -> new ApplicationException("Item Not Found"));

					detailsVO.setItem(itemVO);
				}

				detailsVO.setLcPurchaseOrderShortCVO(vo);

				detailsList.add(detailsVO);
			}
		}

		vo.setLcPurchaseOrderCDetailsVO(detailsList);
	}

	private LCPurchaseOrderShortResponseDTO buildLCPurchaseOrderShortCResponse(LCPurchaseOrderShortCVO vo) {

		LCPurchaseOrderShortResponseDTO responseDTO = new LCPurchaseOrderShortResponseDTO();

		responseDTO.setId(vo.getId());
		responseDTO.setDocId(vo.getDocId());
		responseDTO.setDocDate(vo.getDocDate());
		responseDTO.setCreatedBy(vo.getCreatedBy());
		responseDTO.setActive(vo.isActive());
		responseDTO.setCancelRemarks(vo.getCancelRemarks());
		responseDTO.setOrgId(vo.getOrgId());
		responseDTO.setFinancialYear(vo.getFinancialYear());

		responseDTO.setSaNo(vo.getSaNo());
		responseDTO.setReferenceForShortClose(vo.getReferenceForShortClose());

// Branch
		if (ObjectUtils.isNotEmpty(vo.getBranch())) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();

			branchDTO.setId(vo.getBranch().getId());
			branchDTO.setBranchCode(vo.getBranch().getBranchCode());
			branchDTO.setBranchName(vo.getBranch().getBranchName());

			responseDTO.setBranch(branchDTO);
		}

// Customer
		if (ObjectUtils.isNotEmpty(vo.getCustomer())) {

			CustomerResponse1DTO customerDTO = new CustomerResponse1DTO();

			BeanUtils.copyProperties(vo.getCustomer(), customerDTO);

			responseDTO.setCustomer(customerDTO);
		}

// Details
		List<LCPurchaseOrderShortCDetailsResponseDTO> detailsResponseList = new ArrayList<>();

		if (ObjectUtils.isNotEmpty(vo.getLcPurchaseOrderCDetailsVO())) {

			for (LCPurchaseOrderCDetailsVO detailsVO : vo.getLcPurchaseOrderCDetailsVO()) {

				LCPurchaseOrderShortCDetailsResponseDTO detailsResponseDTO = new LCPurchaseOrderShortCDetailsResponseDTO();

				detailsResponseDTO.setId(detailsVO.getId());
				detailsResponseDTO.setOrderQty(detailsVO.getOrderQty());
				detailsResponseDTO.setSuppliedQty(detailsVO.getSuppliedQty());
				detailsResponseDTO.setPendingQty(detailsVO.getPendingQty());
				detailsResponseDTO.setQtyReqd(detailsVO.getQtyReqd());
				detailsResponseDTO.setShortCloseQty(detailsVO.getShortCloseQty());

				// Item
				if (ObjectUtils.isNotEmpty(detailsVO.getItem())) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(detailsVO.getItem(), itemDTO);

					detailsResponseDTO.setItem(itemDTO);
				}

				detailsResponseList.add(detailsResponseDTO);
			}
		}

		responseDTO.setLcPurchaseOrderShortCDetailsResponseDTO(detailsResponseList);

		return responseDTO;
	}

	@Override
	@Transactional
	public Map<String, Object> getLCPurchaseOrderShortCById(Long id) throws ApplicationException {

		LCPurchaseOrderShortCVO vo = lcPurchaseOrderShortCRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("LC Purchase Order Short Close Not Found"));

		LCPurchaseOrderShortResponseDTO responseDTO = buildLCPurchaseOrderShortCResponse(vo);

		Map<String, Object> response = new HashMap<>();

		response.put("message", "LC Purchase Order Short Close Fetched Successfully");

		response.put("lcPurchaseOrderShortCVO", responseDTO);

		return response;
	}

	@Override
	public List<LCPurchaseOrderShortResponseDTO> getLCPurchaseOrderShortCByOrgId(Long orgId, Long branch)
			throws ApplicationException {

		List<LCPurchaseOrderShortCVO> lcPurchaseOrderShortCList = lcPurchaseOrderShortCRepo
				.getLCPurchaseOrderShortCByOrgId(orgId, branch);

		if (lcPurchaseOrderShortCList == null || lcPurchaseOrderShortCList.isEmpty()) {
			throw new ApplicationException("LC Purchase Order Short Close Not Found");
		}

		List<LCPurchaseOrderShortResponseDTO> responseList = new ArrayList<>();

		for (LCPurchaseOrderShortCVO lcPurchaseOrderShortCVO : lcPurchaseOrderShortCList) {
			responseList.add(buildLCPurchaseOrderShortCResponse(lcPurchaseOrderShortCVO));
		}

		return responseList;
	}

	@Override
	@Transactional
	public Map<String, Object> getLCPurchaseOrderShortCDocId(Long orgId, String financialYear)
			throws ApplicationException {

		String screenCode = "LCPOSC";

		String docId = lcPurchaseOrderShortCRepo.getLCPurchaseOrderShortCDocId(orgId, financialYear, screenCode);

		if (docId == null || docId.isEmpty()) {
			throw new ApplicationException("LC Purchase Order Short Close DocId Not Found");
		}

		Map<String, Object> response = new HashMap<>();
		response.put("docId", docId);

		return response;
	}

	// LCMaterialReturn

	@Override
	@Transactional
	public Map<String, Object> createUpdateLCMaterialReturn(LCMaterialReturnDTO dto) throws ApplicationException {

		String screenCode = "LCMR";

		LCMaterialReturnVo vo;
		String message;

		if (ObjectUtils.isNotEmpty(dto.getId())) {

			vo = lcMaterialReturnRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("LC Material Return Not Found"));

			vo.setUpdatedBy(dto.getCreatedBy());

			List<LCMaterialReturnDetailsVO> existingDetails = lcMaterialReturnDetailsRepo.findByLcMaterialReturnVo(vo);

			lcMaterialReturnDetailsRepo.deleteAll(existingDetails);

			List<LCMaterialReturnTaxDetailsVO> existingTaxDetails = lcMaterialReturnTaxDetailsRepo
					.findByLcMaterialReturnVo(vo);

			lcMaterialReturnTaxDetailsRepo.deleteAll(existingTaxDetails);

			message = "LC Material Return Updated Successfully";

		} else {

			vo = new LCMaterialReturnVo();

			String docId = lcMaterialReturnRepo.getLCMaterialReturnDocId(dto.getOrgId(), dto.getFinancialYear(),
					screenCode);

			vo.setDocId(docId);
			vo.setDocDate(LocalDate.now());

			DocumentTypeMappingDetailsVO mapping = documentTypeMappingDetailsRepo
					.findByOrgIdAndFinYearAndScreenCode(dto.getOrgId(), dto.getFinancialYear(), screenCode);

			if (mapping == null) {
				throw new ApplicationException("Document Type Mapping Not Found");
			}

			mapping.setLastNo(mapping.getLastNo() + 1);
			documentTypeMappingDetailsRepo.save(mapping);

			vo.setCreatedBy(dto.getCreatedBy());
			vo.setUpdatedBy(dto.getCreatedBy());

			message = "LC Material Return Created Successfully";
		}

		createUpdateLCMaterialReturnVOByDTO(dto, vo);

		vo = lcMaterialReturnRepo.save(vo);

		LCMaterialReturnResponseDTO responseDTO = buildLCMaterialReturnResponse(vo);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("lcMaterialReturnVO", responseDTO);

		return response;
	}

	private void createUpdateLCMaterialReturnVOByDTO(LCMaterialReturnDTO dto, LCMaterialReturnVo vo)
			throws ApplicationException {

		vo.setCreatedBy(dto.getCreatedBy());
		vo.setUpdatedBy(dto.getCreatedBy());
		vo.setActive(dto.isActive());
		vo.setCancelRemarks(dto.getCancelRemarks());
		vo.setOrgId(dto.getOrgId());
		vo.setFinancialYear(dto.getFinancialYear());
		vo.setBelongsTo(dto.getBelongsTo());
		vo.setRefNo(dto.getRefNo());
		vo.setRefDate(dto.getRefDate());
		vo.setInvoiceType(dto.getInvoiceType());
		vo.setInvoiceNo(dto.getInvoiceNo());
		vo.setInvoiceDate(dto.getInvoiceDate());
		vo.setReturnType(dto.getReturnType());
		vo.setExchangeRate(dto.getExchangeRate());
		vo.setNetAmount(dto.getNetAmount());
		vo.setInWords(dto.getInWords());
		vo.setNarration(dto.getNarration());

		vo.setScreenCode("LCMR");
		vo.setScreenName("LC MATERIAL RETURN");

		// Branch

		if (ObjectUtils.isNotEmpty(dto.getBranch())) {

			BranchVO branchVO = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			vo.setBranch(branchVO);
		}

		// Customer

		if (ObjectUtils.isNotEmpty(dto.getCustomer())) {

			CustomerVO customerVO = customerRepo.findById(dto.getCustomer())
					.orElseThrow(() -> new ApplicationException("Customer Not Found"));

			vo.setCustomer(customerVO);
		}

		// Location

		if (ObjectUtils.isNotEmpty(dto.getLocation())) {

			LocationVO locationVO = locationRepo.findById(dto.getLocation())
					.orElseThrow(() -> new ApplicationException("Location Not Found"));

			vo.setLocation(locationVO);
		}

		// Currency

		if (ObjectUtils.isNotEmpty(dto.getCurrency())) {

			CurrencyVO currencyVO = currencyRepo.findById(dto.getCurrency())
					.orElseThrow(() -> new ApplicationException("Currency Not Found"));

			vo.setCurrency(currencyVO);
		}

		// Details

		List<LCMaterialReturnDetailsVO> detailsList = new ArrayList<>();

		if (ObjectUtils.isNotEmpty(dto.getLcMaterialReturnDetailsDTO())) {

			for (LCMaterialReturnDetailsDTO detailsDTO : dto.getLcMaterialReturnDetailsDTO()) {

				LCMaterialReturnDetailsVO detailsVO = new LCMaterialReturnDetailsVO();

				detailsVO.setQtySold(detailsDTO.getQtySold());
				detailsVO.setRecdQty(detailsDTO.getRecdQty());
				detailsVO.setRate(detailsDTO.getRate());
				detailsVO.setRateInSelectedCurrency(detailsDTO.getRateInSelectedCurrency());
				detailsVO.setAmountInSelectedCurrency(detailsDTO.getAmountInSelectedCurrency());
				detailsVO.setTaxType(detailsDTO.getTaxType());
				detailsVO.setAmount(detailsDTO.getAmount());
				detailsVO.setAmountWithED(detailsDTO.getAmountWithED());

				// Item

				if (ObjectUtils.isNotEmpty(detailsDTO.getItem())) {

					ItemMasterVO itemVO = itemMasterRepo.findById(detailsDTO.getItem())
							.orElseThrow(() -> new ApplicationException("Item Not Found"));

					detailsVO.setItem(itemVO);
				}

				// Unit

				if (ObjectUtils.isNotEmpty(detailsDTO.getUnit())) {

					UnitMasterVO unitVO = unitMasterRepo.findById(detailsDTO.getUnit())
							.orElseThrow(() -> new ApplicationException("Unit Not Found"));

					detailsVO.setUnit(unitVO);
				}

				detailsVO.setLcMaterialReturnVo(vo);

				detailsList.add(detailsVO);
			}
		}

		vo.setLcMaterialReturnDetailsVO(detailsList);

		// Tax Details

		List<LCMaterialReturnTaxDetailsVO> taxDetailsList = new ArrayList<>();

		if (ObjectUtils.isNotEmpty(dto.getLcMaterialReturnTaxDetailsDTO())) {

			for (LCMaterialReturnTaxDetailsDTO taxDTO : dto.getLcMaterialReturnTaxDetailsDTO()) {

				LCMaterialReturnTaxDetailsVO taxVO = new LCMaterialReturnTaxDetailsVO();

				taxVO.setParticulars(taxDTO.getParticulars());
				taxVO.setAmount(taxDTO.getAmount());

				taxVO.setLcMaterialReturnVo(vo);

				taxDetailsList.add(taxVO);
			}
		}

		vo.setLcMaterialReturnTaxDetailsVO(taxDetailsList);
	}

	private LCMaterialReturnResponseDTO buildLCMaterialReturnResponse(LCMaterialReturnVo vo) {

		LCMaterialReturnResponseDTO responseDTO = new LCMaterialReturnResponseDTO();

		responseDTO.setId(vo.getId());
		responseDTO.setDocId(vo.getDocId());
		responseDTO.setDocDate(vo.getDocDate());
		responseDTO.setCreatedBy(vo.getCreatedBy());
		responseDTO.setActive(vo.isActive());
		responseDTO.setCancelRemarks(vo.getCancelRemarks());
		responseDTO.setOrgId(vo.getOrgId());
		responseDTO.setFinancialYear(vo.getFinancialYear());
		responseDTO.setBelongsTo(vo.getBelongsTo());
		responseDTO.setRefNo(vo.getRefNo());
		responseDTO.setRefDate(vo.getRefDate());
		responseDTO.setInvoiceType(vo.getInvoiceType());
		responseDTO.setInvoiceNo(vo.getInvoiceNo());
		responseDTO.setInvoiceDate(vo.getInvoiceDate());
		responseDTO.setReturnType(vo.getReturnType());
		responseDTO.setExchangeRate(vo.getExchangeRate());
		responseDTO.setNetAmount(vo.getNetAmount());
		responseDTO.setInWords(vo.getInWords());
		responseDTO.setNarration(vo.getNarration());

		// Branch

		if (ObjectUtils.isNotEmpty(vo.getBranch())) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();

			branchDTO.setId(vo.getBranch().getId());
			branchDTO.setBranchCode(vo.getBranch().getBranchCode());
			branchDTO.setBranchName(vo.getBranch().getBranchName());

			responseDTO.setBranch(branchDTO);
		}

		// Customer

		if (ObjectUtils.isNotEmpty(vo.getCustomer())) {

			CustomerResponse1DTO customerDTO = new CustomerResponse1DTO();

			BeanUtils.copyProperties(vo.getCustomer(), customerDTO);

			responseDTO.setCustomer(customerDTO);
		}

		// Location

		if (ObjectUtils.isNotEmpty(vo.getLocation())) {

			LocationMasterResponseDTO locationDTO = new LocationMasterResponseDTO();

			BeanUtils.copyProperties(vo.getLocation(), locationDTO);

			responseDTO.setLocation(locationDTO);
		}

		// Currency

		if (ObjectUtils.isNotEmpty(vo.getCurrency())) {

			CurrencyResponseDTO currencyDTO = new CurrencyResponseDTO();

			BeanUtils.copyProperties(vo.getCurrency(), currencyDTO);

			responseDTO.setCurrency(currencyDTO);
		}

		// Details

		List<LCMaterialReturnDetailsResponseDTO> detailsResponseList = new ArrayList<>();

		if (ObjectUtils.isNotEmpty(vo.getLcMaterialReturnDetailsVO())) {

			for (LCMaterialReturnDetailsVO detailsVO : vo.getLcMaterialReturnDetailsVO()) {

				LCMaterialReturnDetailsResponseDTO detailsResponseDTO = new LCMaterialReturnDetailsResponseDTO();

				detailsResponseDTO.setQtySold(detailsVO.getQtySold());
				detailsResponseDTO.setRecdQty(detailsVO.getRecdQty());
				detailsResponseDTO.setRate(detailsVO.getRate());
				detailsResponseDTO.setRateInSelectedCurrency(detailsVO.getRateInSelectedCurrency());
				detailsResponseDTO.setAmountInSelectedCurrency(detailsVO.getAmountInSelectedCurrency());
				detailsResponseDTO.setTaxType(detailsVO.getTaxType());
				detailsResponseDTO.setAmount(detailsVO.getAmount());
				detailsResponseDTO.setAmountWithED(detailsVO.getAmountWithED());

				// Item

				if (ObjectUtils.isNotEmpty(detailsVO.getItem())) {

					ItemResponse1DTO itemDTO = new ItemResponse1DTO();

					BeanUtils.copyProperties(detailsVO.getItem(), itemDTO);

					detailsResponseDTO.setItem(itemDTO);
				}

				// Unit

				if (ObjectUtils.isNotEmpty(detailsVO.getUnit())) {

					UnitResponseDTO unitDTO = new UnitResponseDTO();

					BeanUtils.copyProperties(detailsVO.getUnit(), unitDTO);

					detailsResponseDTO.setUnit(unitDTO);
				}

				detailsResponseList.add(detailsResponseDTO);
			}
		}

		responseDTO.setLCMaterialReturnDetailsResponseDTO(detailsResponseList);

		// Tax Details

		List<LCMaterialReturnTaxDetailsResponseDTO> taxResponseList = new ArrayList<>();

		if (ObjectUtils.isNotEmpty(vo.getLcMaterialReturnTaxDetailsVO())) {

			for (LCMaterialReturnTaxDetailsVO taxVO : vo.getLcMaterialReturnTaxDetailsVO()) {

				LCMaterialReturnTaxDetailsResponseDTO taxResponseDTO = new LCMaterialReturnTaxDetailsResponseDTO();

				taxResponseDTO.setParticulars(taxVO.getParticulars());
				taxResponseDTO.setAmount(taxVO.getAmount());

				taxResponseList.add(taxResponseDTO);
			}
		}

		responseDTO.setLcMaterialReturnTaxDetailsResponseDTO(taxResponseList);

		return responseDTO;
	}

	@Override
	@Transactional
	public Map<String, Object> getLCMaterialReturnById(Long id) throws ApplicationException {

		LCMaterialReturnVo vo = lcMaterialReturnRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("LC Material Return Not Found"));

		LCMaterialReturnResponseDTO responseDTO = buildLCMaterialReturnResponse(vo);

		Map<String, Object> response = new HashMap<>();

		response.put("message", "LC Material Return Fetched Successfully");
		response.put("lcMaterialReturnVO", responseDTO);

		return response;
	}

	@Override
	@Transactional
	public List<LCMaterialReturnResponseDTO> getLCMaterialReturnByOrgId(Long orgId, Long branch)
			throws ApplicationException {

		List<LCMaterialReturnVo> materialReturnList = lcMaterialReturnRepo.getLCMaterialReturnByOrgId(orgId, branch);

		if (ObjectUtils.isEmpty(materialReturnList)) {
			throw new ApplicationException("LC Material Return Not Found");
		}

		List<LCMaterialReturnResponseDTO> responseList = new ArrayList<>();

		for (LCMaterialReturnVo vo : materialReturnList) {

			responseList.add(buildLCMaterialReturnResponse(vo));
		}

		return responseList;
	}

	@Override
	@Transactional
	public Map<String, Object> getLCMaterialReturnDocId(Long orgId, String financialYear) throws ApplicationException {

		String screenCode = "LCMR";

		String docId = lcMaterialReturnRepo.getLCMaterialReturnDocId(orgId, financialYear, screenCode);

		if (ObjectUtils.isEmpty(docId)) {
			throw new ApplicationException("LC Material Return DocId Not Found");
		}

		Map<String, Object> response = new HashMap<>();

		response.put("docId", docId);

		return response;
	}

	// Cost Rate Master

	@Override
	@Transactional
	public Map<String, Object> createUpdateCostRateMaster(CostRateMasterDTO dto) throws ApplicationException {

		String screenCode = "CRM";

		CostRateMasterVO vo;
		String message;

		if (ObjectUtils.isEmpty(dto.getId())) {

			vo = new CostRateMasterVO();

			String docId = costRateMasterRepo.getCostRateMasterDocId(dto.getOrgId(), dto.getFinancialYear(),
					screenCode);

			vo.setDocId(docId);
			vo.setDocDate(LocalDate.now());

			DocumentTypeMappingDetailsVO mapping = documentTypeMappingDetailsRepo
					.findByOrgIdAndFinYearAndScreenCode(dto.getOrgId(), dto.getFinancialYear(), screenCode);

			if (mapping == null) {
				throw new ApplicationException("Document Type Mapping Not Found");
			}

			mapping.setLastNo(mapping.getLastNo() + 1);
			documentTypeMappingDetailsRepo.save(mapping);

			vo.setCreatedBy(dto.getCreatedBy());
			vo.setUpdatedBy(dto.getCreatedBy());

			message = "Cost Rate Master Created Successfully";

		} else {

			vo = costRateMasterRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("Cost Rate Master Not Found"));

			vo.setUpdatedBy(dto.getCreatedBy());

			message = "Cost Rate Master Updated Successfully";
		}

		createUpdateCostRateMasterVOByDTO(dto, vo);

		vo = costRateMasterRepo.save(vo);

		CostRateMasterResponseDTO responseDTO = buildCostRateMasterResponse(vo);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("costRateMasterVO", responseDTO);

		return response;
	}

	private void createUpdateCostRateMasterVOByDTO(CostRateMasterDTO dto, CostRateMasterVO vo) {

		vo.setCostDescription(dto.getCostDescription());
		vo.setAdminOverHead(dto.getAdminOverHead());
		vo.setBuildingDepreciationRate(dto.getBuildingDepreciationRate());
		vo.setCommissionPercentage(dto.getCommissionPercentage());
		vo.setCostOfEnergy(dto.getCostOfEnergy());
		vo.setDirectSpecialManufacturingCost(dto.getDirectSpecialManufacturingCost());
		vo.setConsumablesCost(dto.getConsumablesCost());
		vo.setDistributionOverHead(dto.getDistributionOverHead());
		vo.setHandling_charges(dto.getHandling_charges());
		vo.setImputedInterest(dto.getImputedInterest());
		vo.setImputedMaintenanceCost(dto.getImputedMaintenanceCost());
		vo.setImputedSurcharge(dto.getImputedSurcharge());
		vo.setIndirectProductionCost(dto.getIndirectProductionCost());
		vo.setInsuranceRate(dto.getInsuranceRate());

		vo.setActive(dto.isActive());
		vo.setOrgId(dto.getOrgId());
		vo.setFinancialYear(dto.getFinancialYear());
		vo.setCreatedBy(dto.getCreatedBy());
		vo.setUpdatedBy(dto.getCreatedBy());

		vo.setScreenCode("CP");
		vo.setScreenName("CONTROLPLAN");
	}

	private CostRateMasterResponseDTO buildCostRateMasterResponse(CostRateMasterVO vo) {

		CostRateMasterResponseDTO responseDTO = new CostRateMasterResponseDTO();

		responseDTO.setCostDescription(vo.getCostDescription());
		responseDTO.setAdminOverHead(vo.getAdminOverHead());
		responseDTO.setBuildingDepreciationRate(vo.getBuildingDepreciationRate());
		responseDTO.setCommissionPercentage(vo.getCommissionPercentage());
		responseDTO.setCostOfEnergy(vo.getCostOfEnergy());
		responseDTO.setDirectSpecialManufacturingCost(vo.getDirectSpecialManufacturingCost());
		responseDTO.setConsumablesCost(vo.getConsumablesCost());
		responseDTO.setDistributionOverHead(vo.getDistributionOverHead());
		responseDTO.setHandling_charges(vo.getHandling_charges());
		responseDTO.setImputedInterest(vo.getImputedInterest());
		responseDTO.setImputedMaintenanceCost(vo.getImputedMaintenanceCost());
		responseDTO.setImputedSurcharge(vo.getImputedSurcharge());
		responseDTO.setIndirectProductionCost(vo.getIndirectProductionCost());
		responseDTO.setInsuranceRate(vo.getInsuranceRate());

		responseDTO.setActive(vo.isActive());
		responseDTO.setOrgId(vo.getOrgId());
		responseDTO.setFinancialYear(vo.getFinancialYear());
		responseDTO.setCreatedBy(vo.getCreatedBy());
		responseDTO.setDocId(vo.getDocId());
		responseDTO.setDocDate(vo.getDocDate());

		return responseDTO;
	}
	
    // Get Cost Rate Master By ID

    @Override
    @Transactional
    public Map<String, Object> getCostRateMasterById(Long id)
            throws ApplicationException {

        CostRateMasterVO vo = costRateMasterRepo.findById(id)
                .orElseThrow(() -> new ApplicationException("Cost Rate Master Not Found"));

        CostRateMasterResponseDTO responseDTO = buildCostRateMasterResponse(vo);

        Map<String, Object> response = new HashMap<>();

        response.put("message", "Cost Rate Master Fetched Successfully");
        response.put("costRateMasterVO", responseDTO);

        return response;
    }

    // Get Cost Rate Master By Org ID

    @Override
    @Transactional
    public List<CostRateMasterResponseDTO> getCostRateMasterByOrgId(Long orgId)
            throws ApplicationException {

        List<CostRateMasterVO> costRateMasterList =
                costRateMasterRepo.findByOrgId(orgId);

        if (ObjectUtils.isEmpty(costRateMasterList)) {
            throw new ApplicationException("Cost Rate Master Not Found");
        }

        List<CostRateMasterResponseDTO> responseList = new ArrayList<>();

        for (CostRateMasterVO vo : costRateMasterList) {

            responseList.add(buildCostRateMasterResponse(vo));
        }

        return responseList;
    }

    // Get Cost Rate Master Doc ID

    @Override
    @Transactional
    public Map<String, Object> getCostRateMasterDocId(
            Long orgId, String financialYear) throws ApplicationException {

        String screenCode = "CRM";

        String docId = costRateMasterRepo.getCostRateMasterDocId(
                orgId, financialYear, screenCode);

        if (ObjectUtils.isEmpty(docId)) {
            throw new ApplicationException("Cost Rate Master DocId Not Found");
        }

        Map<String, Object> response = new HashMap<>();

        response.put("docId", docId);

        return response;
    }
}
	
	

