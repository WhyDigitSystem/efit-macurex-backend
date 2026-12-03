package com.efitops.basesetup.service;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import javax.validation.Valid;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.efitops.basesetup.ResponseDTO.CategoryResponseDTO;
import com.efitops.basesetup.ResponseDTO.CompanyResponseDTO;
import com.efitops.basesetup.ResponseDTO.DocumentTypeMappingBranchResponseDTO;
import com.efitops.basesetup.ResponseDTO.DocumentTypeMappingDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.DocumentTypeMappingResponseDTO;
import com.efitops.basesetup.ResponseDTO.FinancialYearResponseDTO;
import com.efitops.basesetup.ResponseDTO.GSTRateMasterResponseDTO;
import com.efitops.basesetup.ResponseDTO.HsnResponseDTO;
import com.efitops.basesetup.ResponseDTO.MappingBranchResponseDTO;
import com.efitops.basesetup.ResponseDTO.MappingCategoryResponseDTO;
import com.efitops.basesetup.ResponseDTO.MappingDetailsResponseDTO;
import com.efitops.basesetup.ResponseDTO.MappingOfPartyToAccResponseDTO;
import com.efitops.basesetup.common.CommonConstant;
import com.efitops.basesetup.common.UserConstants;
import com.efitops.basesetup.dto.BankDetailsDTO;
import com.efitops.basesetup.dto.BranchDTO;
import com.efitops.basesetup.dto.BranchResponseDTO;
import com.efitops.basesetup.dto.CityDTO;
import com.efitops.basesetup.dto.CompanyDTO;
import com.efitops.basesetup.dto.CountryDTO;
import com.efitops.basesetup.dto.CurrencyDTO;
import com.efitops.basesetup.dto.DailyExchangeRateDTO;
import com.efitops.basesetup.dto.DocumentTypeMappingDTO;
import com.efitops.basesetup.dto.DocumentTypeMappingDetailsDTO;
import com.efitops.basesetup.dto.DocumentTypeMasterDTO;
import com.efitops.basesetup.dto.EmployeeMasterDetailsReponseDTO;
import com.efitops.basesetup.dto.FinScreenDTO;
import com.efitops.basesetup.dto.FinancialYearDTO;
import com.efitops.basesetup.dto.GSTRateMasterDTO;
import com.efitops.basesetup.dto.GSTStateMasterDTO;
import com.efitops.basesetup.dto.GradeMasterDTO;
import com.efitops.basesetup.dto.HolidayMasterDTO;
import com.efitops.basesetup.dto.HsnDTO;
import com.efitops.basesetup.dto.HsnResponseImageDTO;
import com.efitops.basesetup.dto.LMEDTO;
import com.efitops.basesetup.dto.ListOfValuesDTO;
import com.efitops.basesetup.dto.ListOfValuesDetailsDTO;
import com.efitops.basesetup.dto.ListOfVlauesDetailsResponseDTO;
import com.efitops.basesetup.dto.LocationDTO;
import com.efitops.basesetup.dto.LocationResponseDTO;
import com.efitops.basesetup.dto.MappingDetailsDTO;
import com.efitops.basesetup.dto.MappingOfPartyToAccDTO;
import com.efitops.basesetup.dto.PartyResponseDTO;
import com.efitops.basesetup.dto.RegionDTO;
import com.efitops.basesetup.dto.Role;
import com.efitops.basesetup.dto.SalesZoneMasterDTO;
import com.efitops.basesetup.dto.ScreenNamesDTO;
import com.efitops.basesetup.dto.ServiceAccMasterDTO;
import com.efitops.basesetup.dto.ServiceAccMasterResponseDTO;
import com.efitops.basesetup.dto.ShiftBreakTimingDetailsDTO;
import com.efitops.basesetup.dto.ShiftDTO;
import com.efitops.basesetup.dto.ShiftDetailsDTO;
import com.efitops.basesetup.dto.StateDTO;
import com.efitops.basesetup.dto.TSBankDTO;
import com.efitops.basesetup.dto.TaxDefinitionDTO;
import com.efitops.basesetup.dto.TaxDefinitionDetailsDTO;
import com.efitops.basesetup.dto.TaxDefinitionDetailsResponseDTO;
import com.efitops.basesetup.dto.TaxDefinitionMasterResponseDTO;
import com.efitops.basesetup.dto.TransportMasterDTO;
import com.efitops.basesetup.dto.UnitMasterDTO;
import com.efitops.basesetup.dto.UnitMasterResponseDTO;
import com.efitops.basesetup.dto.UomConversionDTO;
import com.efitops.basesetup.dto.UomConversionResponseDTO;
import com.efitops.basesetup.entity.BankDetailsVO;
import com.efitops.basesetup.entity.BranchVO;
import com.efitops.basesetup.entity.CityVO;
import com.efitops.basesetup.entity.CompanyVO;
import com.efitops.basesetup.entity.CountryVO;
import com.efitops.basesetup.entity.CurrencyVO;
import com.efitops.basesetup.entity.CustomerVO;
import com.efitops.basesetup.entity.DailyExchangeRateVO;
import com.efitops.basesetup.entity.DocumentTypeMappingDetailsVO;
import com.efitops.basesetup.entity.DocumentTypeMappingVO;
import com.efitops.basesetup.entity.DocumentTypeMasterVO;
import com.efitops.basesetup.entity.EmployeeMasterVO;
import com.efitops.basesetup.entity.FinancialYearVO;
import com.efitops.basesetup.entity.GSTRateMasterVO;
import com.efitops.basesetup.entity.GSTStateMasterVO;
import com.efitops.basesetup.entity.GradeMasterVO;
import com.efitops.basesetup.entity.HolidayMasterVO;
import com.efitops.basesetup.entity.HsnVO;
import com.efitops.basesetup.entity.LMEVO;
import com.efitops.basesetup.entity.ListOfValuesDetailsVO;
import com.efitops.basesetup.entity.ListOfValuesVO;
import com.efitops.basesetup.entity.LocationVO;
import com.efitops.basesetup.entity.MappingDetailsVO;
import com.efitops.basesetup.entity.MappingOfPartyToAccVO;
import com.efitops.basesetup.entity.RegionVO;
import com.efitops.basesetup.entity.SalesZoneMasterVO;
import com.efitops.basesetup.entity.ScreenNamesVO;
import com.efitops.basesetup.entity.ServiceAccMasterVO;
import com.efitops.basesetup.entity.ShiftBreakTimingDetailsVO;
import com.efitops.basesetup.entity.ShiftDetailsVO;
import com.efitops.basesetup.entity.ShiftVO;
import com.efitops.basesetup.entity.StateVO;
import com.efitops.basesetup.entity.TSBankVO;
import com.efitops.basesetup.entity.TaxDefinitionDetailsVO;
import com.efitops.basesetup.entity.TaxDefinitionVO;
import com.efitops.basesetup.entity.TransportMasterVO;
import com.efitops.basesetup.entity.UnitMasterVO;
import com.efitops.basesetup.entity.UomConversionVO;
import com.efitops.basesetup.entity.UserVO;
import com.efitops.basesetup.exception.ApplicationException;
import com.efitops.basesetup.repository.BankDetailsRepo;
import com.efitops.basesetup.repository.BranchRepo;
import com.efitops.basesetup.repository.CityRepo;
import com.efitops.basesetup.repository.CompanyRepo;
import com.efitops.basesetup.repository.CountryRepo;
import com.efitops.basesetup.repository.CurrencyRepo;
import com.efitops.basesetup.repository.CustomerRepo;
import com.efitops.basesetup.repository.DailyExchangeRateRepo;
import com.efitops.basesetup.repository.DocumentTypeMappingDetailsRepo;
import com.efitops.basesetup.repository.DocumentTypeMappingRepo;
import com.efitops.basesetup.repository.DocumentTypeMasterRepo;
import com.efitops.basesetup.repository.EmployeeMasterRepo;
import com.efitops.basesetup.repository.FinScreenRepo;
import com.efitops.basesetup.repository.FinancialYearRepo;
import com.efitops.basesetup.repository.GSTStateMasterRepo;
import com.efitops.basesetup.repository.GradeMasterRepo;
import com.efitops.basesetup.repository.GstRateMasterRepo;
import com.efitops.basesetup.repository.HolidayMasterRepo;
import com.efitops.basesetup.repository.HsnRepo;
import com.efitops.basesetup.repository.LMERepo;
import com.efitops.basesetup.repository.ListOfValuesDetailsRepo;
import com.efitops.basesetup.repository.ListOfValuesRepo;
import com.efitops.basesetup.repository.LocationRepo;
import com.efitops.basesetup.repository.MappingDetailsRepo;
import com.efitops.basesetup.repository.MappingPartyToAccRepo;
import com.efitops.basesetup.repository.RegionRepo;
import com.efitops.basesetup.repository.ResponsibilitiesRepo;
import com.efitops.basesetup.repository.SalesZoneMasterRepo;
import com.efitops.basesetup.repository.ScreenNamesRepo;
import com.efitops.basesetup.repository.ServiceAccMasterRepo;
import com.efitops.basesetup.repository.ShiftBreakTimingDetailsRepo;
import com.efitops.basesetup.repository.ShiftDetailsRepo;
import com.efitops.basesetup.repository.ShiftRepo;
import com.efitops.basesetup.repository.StateRepo;
import com.efitops.basesetup.repository.TSBankRepo;
import com.efitops.basesetup.repository.TaxDefinitionDetailsRepo;
import com.efitops.basesetup.repository.TaxDefinitionRepo;
import com.efitops.basesetup.repository.TransportRepo;
import com.efitops.basesetup.repository.UnitMasterRepo;
import com.efitops.basesetup.repository.UomConversionRepo;
import com.efitops.basesetup.repository.UserRepo;
import com.efitops.basesetup.util.CryptoUtils;

@Service
public class CommonMasterServiceImpl implements CommonMasterService {

	public static final Logger LOGGER = LoggerFactory.getLogger(CommonMasterServiceImpl.class);

	@Autowired
	CountryRepo countryRepo;

	@Autowired
	CurrencyRepo currencyRepo;

	@Autowired
	StateRepo stateRepo;

	@Autowired
	PasswordEncoder encoder;

	@Autowired
	CityRepo cityRepo;

	@Autowired
	RegionRepo regionRepo;

	@Autowired
	CompanyRepo companyRepo;

	@Autowired
	UserRepo userRepo;

	@Autowired
	FinancialYearRepo financialYearRepo;

	@Autowired
	ResponsibilitiesRepo responsibilitiesRepo;

	@Autowired
	FinScreenRepo finScreenRepo;

	@Autowired
	ScreenNamesRepo screenNamesRepo;

	@Autowired
	BankDetailsRepo bankDetailsRepo;

	@Autowired
	EmployeeMasterRepo employeeRepo;

	@Autowired
	BranchRepo branchRepo;

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	TransportRepo transportRepo;

	@Autowired
	ListOfValuesRepo listOfValuesRepo;

	@Autowired
	ListOfValuesDetailsRepo listOfValuesDetailsRepo;

	@Autowired
	GstRateMasterRepo gstRateMasterRepo;

	@Autowired
	ServiceAccMasterRepo serviceAccMasterRepo;

	@Autowired
	LocationRepo locationRepo;

	@Autowired
	LMERepo lMERepo;

	@Autowired
	private HsnRepo hsnRepo;

	@Autowired
	private UnitMasterRepo unitMasterRepo;

	@Autowired
	private UomConversionRepo uomConversionRepo;

	@Autowired
	private GradeMasterRepo gradeMasterRepo;

	@Autowired
	private GSTStateMasterRepo gstStateMasterRepo;

	@Autowired
	private DocumentTypeMasterRepo documentTypeMasterRepo;

	@Autowired
	private DocumentTypeMappingDetailsRepo documentTypeMappingDetailsRepo;

	@Autowired
	TSBankRepo tSBankRepo;

	@Autowired
	TaxDefinitionRepo taxDefinitionRepo;

	@Autowired
	TaxDefinitionDetailsRepo taxDefinitionDetailsRepo;

	@Autowired
	HolidayMasterRepo holidayMasterRepo;

	@Autowired
	MappingPartyToAccRepo mappingPartyToAccRepo;

	@Autowired
	MappingDetailsRepo mappingDetailsRepo;

	@Autowired
	CustomerRepo customerRepo;

	@Autowired
	DailyExchangeRateRepo dailyExchangeRateRepo;

	@Autowired
	private DocumentTypeMappingRepo documentTypeMappingRepo;

	@Autowired
	private SalesZoneMasterRepo salesZoneMasterRepo;

	@Autowired
	ShiftRepo shiftrepo;
	
	@Autowired
	ShiftDetailsRepo shiftDetailsRepo;
	
	@Autowired
	ShiftBreakTimingDetailsRepo shiftBreakTimingDetailsRepo;
	
	// Company

	@Override
	public List<CompanyVO> getAllCompany() {
		return companyRepo.findAll();
	}

	@Override
	public List<CompanyVO> getCompanyById(Long companyid) {
		return companyRepo.findByCompany(companyid);
	}

	@Override
	@Transactional
	public CompanyResponseDTO createCompany(CompanyDTO companyDTO) throws Exception {

		validateCreateCompany(companyDTO);

		CompanyVO companyVO = new CompanyVO();
		mapCreateCompanyDTOToVO(companyVO, companyDTO);
		companyRepo.save(companyVO);

		EmployeeMasterVO employeeVO = new EmployeeMasterVO();
		employeeVO.setEmployeeName(companyVO.getAdminName());
//		employeeVO.setEmployeeCode(companyVO.getCompanyCode());
		employeeVO.setActive(true);
		employeeVO.setOrgId(companyVO.getId());
		employeeRepo.save(employeeVO);

		UserVO userVO = new UserVO();
		userVO.setUserName(companyVO.getAdminName());
		userVO.setEmployeeMaster(employeeVO);
		// userVO.setEmployeeCode(companyVO.getCompanyCode());
		userVO.setEmail(companyVO.getAdminEmail());
		userVO.setMobileNo(companyVO.getAdminMobileNo());
		userVO.setRole(Role.ROLE_USER);
		userVO.setUserType("ADMIN");
		userVO.setOrgId(companyVO.getId());
		userVO.setCreatedby(companyVO.getCreatedBy());
		userVO.setUpdatedby(companyVO.getCreatedBy());
		userVO.setActive(true);
		userVO.setLoginStatus(false);
		userVO.setCompanyVO(companyVO);

		try {
			userVO.setPassword(encoder.encode(CryptoUtils.getDecrypt(companyDTO.getPassword())));
		} catch (Exception e) {
			throw new ApplicationContextException("Unable To Encode Password");
		}

		userRepo.save(userVO);

		return mapCompanyVOToResponseDTO(companyVO);
	}

	private void validateCreateCompany(CompanyDTO dto) throws ApplicationException {

		if (companyRepo.existsByCompanyCode(dto.getCompanyCode())) {
			throw new ApplicationException("Company Code : " + dto.getCompanyCode() + " already exists.");
		}

		if (companyRepo.existsByCompanyName(dto.getCompanyName())) {
			throw new ApplicationException("Company Name : " + dto.getCompanyName() + " already exists.");
		}

		if (companyRepo.existsByEmail(dto.getAdminEmail())) {
			throw new ApplicationException("Email : " + dto.getAdminEmail() + " already exists.");
		}

		if (companyRepo.existsByPhoneNo(dto.getAdminMobileNo())) {
			throw new ApplicationException("Phone Number : " + dto.getAdminMobileNo() + " already exists.");
		}
	}

	private void mapCreateCompanyDTOToVO(CompanyVO companyVO, CompanyDTO dto) throws ApplicationException {

		companyVO.setCompanyCode(dto.getCompanyCode());
		companyVO.setCompanyName(dto.getCompanyName());
		companyVO.setEmail(dto.getEmail());
		companyVO.setPhoneNo(dto.getPhoneNo());
		companyVO.setPanNo(dto.getPanNo());
		companyVO.setGst(dto.getGst());
		companyVO.setCin(dto.getCin());
		companyVO.setOfficialWebsite(dto.getOfficialWebsite());
		companyVO.setIndustryType(dto.getIndustryType());
		companyVO.setCompanySize(dto.getCompanySize());

		companyVO.setPincode(dto.getPincode());
		companyVO.setCeo(dto.getCeo());
		companyVO.setRegisteredAddress(dto.getRegisteredAddress());

		companyVO.setSelectPlan(dto.getSelectPlan());
		companyVO.setTrialPeriod(dto.getTrialPeriod());
		companyVO.setMaxUsers(dto.getMaxUsers());
		companyVO.setStorageLimit(dto.getStorageLimit());

		companyVO.setAdminName(dto.getAdminName());
		companyVO.setAdminEmail(dto.getAdminEmail());
		companyVO.setAdminMobileNo(dto.getAdminMobileNo());

		companyVO.setCreatedBy(dto.getCreatedBy());
		companyVO.setUpdatedBy(dto.getCreatedBy());

		companyVO.setActive(dto.isActive());

		companyVO.setTermsAndConditions(dto.getTermsAndConditions());

		if (dto.getCountryId() != null && dto.getCountryId() != 0) {
			CountryVO country = countryRepo.findById(dto.getCountryId())
					.orElseThrow(() -> new ApplicationException("Country Not Found"));
			companyVO.setCountry(country);
		}

		if (dto.getStateId() != null && dto.getStateId() != 0) {
			StateVO state = stateRepo.findById(dto.getStateId())
					.orElseThrow(() -> new ApplicationException("State Not Found"));
			companyVO.setState(state);
		}

		if (dto.getCityId() != null && dto.getCityId() != 0) {
			CityVO city = cityRepo.findById(dto.getCityId())
					.orElseThrow(() -> new ApplicationException("City Not Found"));
			companyVO.setCity(city);
		}

		try {
			companyVO.setPassword(encoder.encode(CryptoUtils.getDecrypt(dto.getPassword())));
		} catch (Exception e) {
			throw new ApplicationException("Unable To Encode Password");
		}
	}

	private CompanyResponseDTO mapCompanyVOToResponseDTO(CompanyVO companyVO) {

		CompanyResponseDTO dto = new CompanyResponseDTO();

		dto.setId(companyVO.getId());
		dto.setCompanyCode(companyVO.getCompanyCode());
		dto.setCompanyName(companyVO.getCompanyName());
		dto.setEmail(companyVO.getEmail());
		dto.setPhoneNo(companyVO.getPhoneNo());
		dto.setPanNo(companyVO.getPanNo());
		dto.setGst(companyVO.getGst());
		dto.setCin(companyVO.getCin());
		dto.setOfficialWebsite(companyVO.getOfficialWebsite());
		dto.setIndustryType(companyVO.getIndustryType());
		dto.setCompanySize(companyVO.getCompanySize());

		if (companyVO.getCountry() != null) {
			dto.setCountryId(companyVO.getCountry().getId());
			dto.setCountryName(companyVO.getCountry().getCountryName());
		}

		if (companyVO.getState() != null) {
			dto.setStateId(companyVO.getState().getId());
			dto.setStateName(companyVO.getState().getStateName());
		}

		if (companyVO.getCity() != null) {
			dto.setCityId(companyVO.getCity().getId());
			dto.setCityName(companyVO.getCity().getCityName());
		}

		dto.setPincode(companyVO.getPincode());
		dto.setCeo(companyVO.getCeo());
		dto.setRegisteredAddress(companyVO.getRegisteredAddress());

		dto.setSelectPlan(companyVO.getSelectPlan());
		dto.setTrialPeriod(companyVO.getTrialPeriod());
		dto.setMaxUsers(companyVO.getMaxUsers());
		dto.setStorageLimit(companyVO.getStorageLimit());

		dto.setAdminName(companyVO.getAdminName());
		dto.setAdminEmail(companyVO.getAdminEmail());
		dto.setAdminMobileNo(companyVO.getAdminMobileNo());

		dto.setCompanyLogo(companyVO.getCompanyLogo());

		dto.setCreatedBy(companyVO.getCreatedBy());
		dto.setUpdatedBy(companyVO.getUpdatedBy());

		dto.setTermsAndConditions(companyVO.getTermsAndConditions());
		dto.setCancelRemarks(companyVO.getCancelRemarks());

		dto.setScreenCode(companyVO.getScreenCode());
		dto.setScreenName(companyVO.getScreenName());

		dto.setActive(companyVO.getActive());
		dto.setCancel(companyVO.getCancel());

		dto.setCommonDate(companyVO.getCommonDate());

		return dto;
	}

	@Transactional
	@Override
	public CompanyResponseDTO updateCompany(CompanyDTO companyDTO) throws Exception {

		CompanyVO companyVO = companyRepo.findById(companyDTO.getId())
				.orElseThrow(() -> new ApplicationException("Company Not Found"));

		validateUpdateCompany(companyDTO);

		mapUpdateCompanyDTOToVO(companyVO, companyDTO);

		CompanyVO updatedCompany = companyRepo.saveAndFlush(companyVO);
//		CompanyVO updatedCompany = companyRepo.save(companyVO);
		return mapCompanyVOToResponseDTO(updatedCompany);
	}

	private void validateUpdateCompany(CompanyDTO dto) throws ApplicationException {

		if (companyRepo.existsByCompanyCodeAndIdNot(dto.getCompanyCode(), dto.getId())) {
			throw new ApplicationException("Company Code : " + dto.getCompanyCode() + " already exists.");
		}

		if (companyRepo.existsByCompanyNameAndIdNot(dto.getCompanyName(), dto.getId())) {
			throw new ApplicationException("Company Name : " + dto.getCompanyName() + " already exists.");
		}

		if (companyRepo.existsByAdminEmailAndIdNot(dto.getAdminEmail(), dto.getId())) {
			throw new ApplicationException("Email : " + dto.getAdminEmail() + " already exists.");
		}

		if (companyRepo.existsByAdminMobileNoAndIdNot(dto.getAdminMobileNo(), dto.getId())) {
			throw new ApplicationException("Phone Number : " + dto.getAdminMobileNo() + " already exists.");
		}
	}

	private void mapUpdateCompanyDTOToVO(CompanyVO companyVO, CompanyDTO dto) throws ApplicationException {

		companyVO.setCompanyCode(dto.getCompanyCode());
		companyVO.setCompanyName(dto.getCompanyName());

		companyVO.setEmail(dto.getEmail());
		companyVO.setPhoneNo(dto.getPhoneNo());

		companyVO.setPanNo(dto.getPanNo());
		companyVO.setGst(dto.getGst());
		companyVO.setCin(dto.getCin());

		companyVO.setOfficialWebsite(dto.getOfficialWebsite());
		companyVO.setIndustryType(dto.getIndustryType());
		companyVO.setCompanySize(dto.getCompanySize());

		companyVO.setPincode(dto.getPincode());
		companyVO.setCeo(dto.getCeo());
		companyVO.setRegisteredAddress(dto.getRegisteredAddress());

		companyVO.setSelectPlan(dto.getSelectPlan());
		companyVO.setTrialPeriod(dto.getTrialPeriod());
		companyVO.setMaxUsers(dto.getMaxUsers());
		companyVO.setStorageLimit(dto.getStorageLimit());

		companyVO.setAdminName(dto.getAdminName());
		companyVO.setAdminEmail(dto.getAdminEmail());
		companyVO.setAdminMobileNo(dto.getAdminMobileNo());

		companyVO.setUpdatedBy(dto.getCreatedBy());

		companyVO.setActive(dto.isActive());

		companyVO.setTermsAndConditions(dto.getTermsAndConditions());

		if (dto.getCountryId() != null && dto.getCountryId() != 0) {
			CountryVO country = countryRepo.findById(dto.getCountryId())
					.orElseThrow(() -> new ApplicationException("Country Not Found"));
			companyVO.setCountry(country);
		}

		if (dto.getStateId() != null && dto.getStateId() != 0) {
			StateVO state = stateRepo.findById(dto.getStateId())
					.orElseThrow(() -> new ApplicationException("State Not Found"));
			companyVO.setState(state);
		}

		if (dto.getCityId() != null && dto.getCityId() != 0) {
			CityVO city = cityRepo.findById(dto.getCityId())
					.orElseThrow(() -> new ApplicationException("City Not Found"));
			companyVO.setCity(city);
		}

		if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
			try {
				companyVO.setPassword(encoder.encode(CryptoUtils.getDecrypt(dto.getPassword())));
			} catch (Exception e) {
				throw new ApplicationException("Unable To Encode Password");
			}
		}
	}

	@Override
	public void deleteCompany(Long companyid) {
		companyRepo.deleteById(companyid);
	}

//	@Override
//	public CompanyVO saveImage(MultipartFile file, @RequestParam Long id)
//			throws ApplicationException, java.io.IOException {
//
//		CompanyVO image = companyRepo.findById(id)
//				.orElseThrow(() -> new ApplicationException("Invalid company id" + id));
//
//		image.setImageName(file.getOriginalFilename());
//		image.setData(file.getBytes());
//		return companyRepo.save(image);
//
//	}

	// FinScreen-----------------------------------------------------------------------------------
	@Override
	public List<ScreenNamesVO> getFinScreenById(Long id) {
		List<ScreenNamesVO> finScreenVO = new ArrayList<>();
		if (ObjectUtils.isNotEmpty(id)) {
			LOGGER.info("Successfully Received FinScreen BY Id : {}", id);
			finScreenVO = screenNamesRepo.findFinScreenById(id);
		} else {
			LOGGER.info("Successfully Received FinScreen For All Id.");
			finScreenVO = screenNamesRepo.findAll();
		}
		return finScreenVO;
	}

	@Override
	public ScreenNamesVO updateCreateFinScreen(@Valid FinScreenDTO finScreenDTO) throws ApplicationException {
		ScreenNamesVO finScreenVO = new ScreenNamesVO();
		boolean isUpdate = false;
		if (ObjectUtils.isNotEmpty(finScreenDTO.getId())) {
			isUpdate = true;
			finScreenVO = screenNamesRepo.findById(finScreenDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid FinScreen Details"));
			finScreenVO.setUpdatedBy(finScreenDTO.getCreatedBy());

		} else {
			if (screenNamesRepo.existsByScreenName(finScreenDTO.getScreenName())) {
				throw new ApplicationException("The given Screen name already exists.");
			}
			if (screenNamesRepo.existsByScreenCode(finScreenDTO.getScreenCode())) {
				throw new ApplicationException("The given Screen code already exists.");
			}
			finScreenVO.setUpdatedBy(finScreenDTO.getCreatedBy());
			finScreenVO.setCreatedBy(finScreenDTO.getCreatedBy());
		}

		// update check
		if (isUpdate) {
			ScreenNamesVO finScreen = screenNamesRepo.findById(finScreenDTO.getId()).orElse(null);
			if (!finScreen.getScreenName().equalsIgnoreCase(finScreenDTO.getScreenName())) {
				if (screenNamesRepo.existsByScreenName(finScreenDTO.getScreenName())) {
					throw new ApplicationException("The given Screen name already exists.");
				}
			}
			if (!finScreen.getScreenCode().equals(finScreenDTO.getScreenCode())) {
				if (screenNamesRepo.existsByScreenCode(finScreenDTO.getScreenCode())) {
					throw new ApplicationException("The given Screen code already exists");
				}
			}
		}
		getFinScreenVOFromFinScreenDTO(finScreenDTO, finScreenVO);
		return screenNamesRepo.save(finScreenVO);
	}

	private void getFinScreenVOFromFinScreenDTO(@Valid FinScreenDTO finScreenDTO, ScreenNamesVO finScreenVO)
			throws ApplicationException {

		finScreenVO.setActive(finScreenDTO.isActive());
		finScreenVO.setScreenCode(finScreenDTO.getScreenCode());
		finScreenVO.setScreenName(finScreenDTO.getScreenName());
	}

	@Override
	public List<Map<String, Object>> getAllScreenCode(Long orgId) {
		Set<Object[]> getFinScreen = screenNamesRepo.findAllScreenCode(orgId);
		return getScreen(getFinScreen);
	}

	private List<Map<String, Object>> getScreen(Set<Object[]> getFinScreen) {
		List<Map<String, Object>> finScreenList = new ArrayList<>();

		for (Object[] finScreen : getFinScreen) {
			Map<String, Object> branchMap = new HashMap<>();
			branchMap.put("screenCode", finScreen[0] != null ? finScreen[0].toString() : "");
			branchMap.put("screenName", finScreen[1] != null ? finScreen[1].toString() : "");
			finScreenList.add(branchMap);
		}
		return finScreenList;
	}

	// Country

	@Override
	public List<CountryVO> getAllCountry(Long orgid) {
		return countryRepo.findAll(orgid);
	}

	@Override
	public Optional<CountryVO> getCountryById(Long countryid) {
		return countryRepo.findById(countryid);
	}

	@Override
	public Map<String, Object> createUpdateCountry(CountryDTO countryDTO) throws ApplicationException {

		CountryVO countryVO;
		String message = null;

		if (ObjectUtils.isEmpty(countryDTO.getId())) {
			if (countryRepo.existsByCountryNameAndCountryCodeAndOrgId(countryDTO.getCountryName(),
					countryDTO.getCountryCode(), countryDTO.getOrgId())) {
				String errorMessage = String.format(
						"The CountryName: %s and CountryCode: %s already exists This Organization.",
						countryDTO.getCountryName(), countryDTO.getCountryCode());
				throw new ApplicationException(errorMessage);
			}

			if (countryRepo.existsByCountryNameAndOrgId(countryDTO.getCountryName(), countryDTO.getOrgId())) {
				String errorMessage = String.format("The CountryName: %s already exists This Organization.",
						countryDTO.getCountryName());
				throw new ApplicationException(errorMessage);
			}

			if (countryRepo.existsByCountryCodeAndOrgId(countryDTO.getCountryCode(), countryDTO.getOrgId())) {
				String errorMessage = String.format("The CountryCode: %s already exists This Organization.",
						countryDTO.getCountryCode());
				throw new ApplicationException(errorMessage);
			}
			// Create new branch
			countryVO = new CountryVO();
			countryVO.setCreatedBy(countryDTO.getCreatedBy());
			countryVO.setUpdatedBy(countryDTO.getCreatedBy());
			message = "Country Creation SuccessFully";
		} else {
			// Update existing branch
			countryVO = countryRepo.findById(countryDTO.getId())
					.orElseThrow(() -> new ApplicationException("Branch not found with id: " + countryDTO.getId()));
			countryVO.setUpdatedBy(countryDTO.getCreatedBy());
			if (countryDTO.getCountryCode() != null
					&& !countryVO.getCountryCode().equalsIgnoreCase(countryDTO.getCountryCode())) {

				if (countryRepo.existsByCountryCodeIgnoreCaseAndOrgIdAndIdNot(countryDTO.getCountryCode(),
						countryDTO.getOrgId(), countryVO.getId())) {

					throw new ApplicationException(String.format(
							"The CountryCode: %s already exists in this Organization.", countryDTO.getCountryCode()));
				}

				countryVO.setCountryCode(countryDTO.getCountryCode().toUpperCase());
			}

			if (countryDTO.getCountryName() != null
					&& !countryVO.getCountryName().equalsIgnoreCase(countryDTO.getCountryName())) {

				if (countryRepo.existsByCountryNameIgnoreCaseAndOrgIdAndIdNot(countryDTO.getCountryName(),
						countryDTO.getOrgId(), countryVO.getId())) {

					throw new ApplicationException(String.format(
							"The CountryName: %s already exists in this Organization.", countryDTO.getCountryName()));
				}

				countryVO.setCountryName(countryDTO.getCountryName().toUpperCase());
			}
			message = "Country Update Successfully";
		}

		getCountryVOFromCounytryDTO(countryVO, countryDTO);
		countryRepo.save(countryVO);
		Map<String, Object> response = new HashMap<String, Object>();
		response.put("message", message);
		response.put("countryVO", countryVO);
		return response;

	}

	private void getCountryVOFromCounytryDTO(CountryVO countryVO, CountryDTO countryDTO) {
		countryVO.setCountryName(countryDTO.getCountryName().toUpperCase());
		countryVO.setCountryCode(countryDTO.getCountryCode().toUpperCase());
		countryVO.setActive(countryDTO.isActive());
		countryVO.setOrgId(countryDTO.getOrgId());
		countryVO.setCancel(countryDTO.isCancel());

	}

	@Override
	public void deleteCountry(Long countryid) {

		countryRepo.deleteById(countryid);
	}

	// State

	@Override
	public List<StateVO> getAllgetAllStates(Long orgid) {
		return stateRepo.findAllByOrgId(orgid);
	}

	@Override
	public Optional<StateVO> getStateById(Long stateid) {
		return stateRepo.findById(stateid);
	}

	@Override
	public List<StateVO> getStatesByCountry(Long orgid, Long country) {

		return stateRepo.findByCountry(orgid, country);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateState(StateDTO stateDTO) throws ApplicationException {
		StateVO stateVO;
		String message = null;

		if (ObjectUtils.isEmpty(stateDTO.getId())) {
			// Check for existing state by state code, state number, and state name
			if (stateRepo.existsByStateCodeAndOrgId(stateDTO.getStateCode(), stateDTO.getOrgId())) {
				String errorMessage = String.format("The StateCode: %s already exists in This Organization.",
						stateDTO.getStateCode());
				throw new ApplicationException(errorMessage);
			}
			if (stateRepo.existsByStateNumberAndOrgId(stateDTO.getStateNumber(), stateDTO.getOrgId())) {
				String errorMessage = String.format("The StateNumber: %s already exists in This Organization.",
						stateDTO.getStateNumber());
				throw new ApplicationException(errorMessage);
			}
			if (stateRepo.existsByStateNameAndOrgId(stateDTO.getStateName(), stateDTO.getOrgId())) {
				String errorMessage = String.format("The StateName: %s already exists in This Organization.",
						stateDTO.getStateName());
				throw new ApplicationException(errorMessage);
			}

			// Create new state
			stateVO = new StateVO();
			stateVO.setCreatedBy(stateDTO.getCreatedBy());
			stateVO.setUpdatedBy(stateDTO.getCreatedBy());
			message = "State Creation Successfully";
		} else {
			// Update existing state
			stateVO = stateRepo.findById(stateDTO.getId())
					.orElseThrow(() -> new ApplicationException("State not found with id: " + stateDTO.getId()));

			stateVO.setUpdatedBy(stateDTO.getCreatedBy());

			if (!stateVO.getStateCode().equalsIgnoreCase(stateDTO.getStateCode())) {
				if (stateRepo.existsByStateCodeAndOrgId(stateDTO.getStateCode(), stateDTO.getOrgId())) {
					String errorMessage = String.format("The StateCode: %s already exists in This Organization.",
							stateDTO.getStateCode());
					throw new ApplicationException(errorMessage);
				}
				stateVO.setStateCode(stateDTO.getStateCode().toUpperCase());
			}

			if (!stateVO.getStateName().equalsIgnoreCase(stateDTO.getStateName())) {
				if (stateRepo.existsByStateNameAndOrgId(stateDTO.getStateName(), stateDTO.getOrgId())) {
					String errorMessage = String.format("The StateName: %s already exists in This Organization.",
							stateDTO.getStateName());
					throw new ApplicationException(errorMessage);
				}
				stateVO.setStateName(stateDTO.getStateName().toUpperCase());
			}

			if (!stateVO.getStateNumber().equalsIgnoreCase(stateDTO.getStateNumber())) {
				if (stateRepo.existsByStateNumberAndOrgId(stateDTO.getStateNumber(), stateDTO.getOrgId())) {
					String errorMessage = String.format("The StateNumber: %s already exists in This Organization.",
							stateDTO.getStateNumber());
					throw new ApplicationException(errorMessage);
				}
				stateVO.setStateNumber(stateDTO.getStateNumber().toUpperCase());
			}

			message = "State Update Successfully";
		}

		// Map the remaining fields
		getStateVOFromStateDTO(stateVO, stateDTO);

		// Save the entity
		stateRepo.save(stateVO);

		// Prepare the response
		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("stateVO", stateVO);
		return response;
	}

	private void getStateVOFromStateDTO(StateVO stateVO, StateDTO stateDTO) throws ApplicationException {
		stateVO.setStateCode(stateDTO.getStateCode().toUpperCase());
		stateVO.setStateName(stateDTO.getStateName().toUpperCase());
		stateVO.setStateNumber(stateDTO.getStateNumber().toUpperCase());

		if (stateDTO.getCountry() != null && stateDTO.getCountry() != 0) {

			CountryVO countryVO = countryRepo.findById(stateDTO.getCountry()).orElseThrow(
					() -> new ApplicationException("Country not found with id : " + stateDTO.getCountry()));

			stateVO.setCountry(countryVO);
		}
		stateVO.setRegion(stateDTO.getRegion().toUpperCase());
		stateVO.setActive(stateDTO.isActive());
		stateVO.setCancelRemarks(stateDTO.getCancelRemarks());
		stateVO.setOrgId(stateDTO.getOrgId());
		// stateVO.setDupchk(stateDTO.getOrgId() + stateDTO.getStateCode() +
		// stateDTO.getStateName());
	}

	@Override
	public void deleteState(Long countryid) {
		stateRepo.deleteById(countryid);
	}

	// City

	@Override
	public List<CityVO> getAllgetAllCities(Long orgid) {
		return cityRepo.findAll(orgid);
	}

	@Override
	public List<CityVO> getAllCitiesByState(Long orgid, Long state) {

		return cityRepo.getAllCitiesByState(orgid, state);
	}

	@Override
	public Optional<CityVO> getCityById(Long cityid) {
		return cityRepo.findById(cityid);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateCity(CityDTO cityDTO) throws ApplicationException {
		CityVO cityVO;
		String message;

		if (ObjectUtils.isEmpty(cityDTO.getId())) {
			if (cityRepo.existsByCityCodeAndOrgId(cityDTO.getCityCode(), cityDTO.getOrgId())) {
				String errorMessage = String.format("The CityCode: %s already exists in this organization.",
						cityDTO.getCityCode());
				throw new ApplicationException(errorMessage);
			}
			if (cityRepo.existsByCityNameAndOrgId(cityDTO.getCityName(), cityDTO.getOrgId())) {
				String errorMessage = String.format("The CityName: %s already exists in this organization.",
						cityDTO.getCityName());
				throw new ApplicationException(errorMessage);
			}
			// Create new city
			cityVO = new CityVO();
			cityVO.setCreatedBy(cityDTO.getCreatedBy());
			cityVO.setUpdatedBy(cityDTO.getCreatedBy());
			message = "City Created Successfully";
		} else {
			// Update existing city
			cityVO = cityRepo.findById(cityDTO.getId())
					.orElseThrow(() -> new ApplicationException("City not found with id: " + cityDTO.getId()));
			cityVO.setUpdatedBy(cityDTO.getCreatedBy());

			if (!cityVO.getCityCode().equalsIgnoreCase(cityDTO.getCityCode())) {
				if (cityRepo.existsByCityCodeAndOrgId(cityDTO.getCityCode(), cityDTO.getOrgId())) {
					String errorMessage = String.format("The CityCode: %s already exists in this organization.",
							cityDTO.getCityCode());
					throw new ApplicationException(errorMessage);
				}
				cityVO.setCityCode(cityDTO.getCityCode().toUpperCase());
			}

			if (!cityVO.getCityName().equalsIgnoreCase(cityDTO.getCityName())) {
				if (cityRepo.existsByCityNameAndOrgId(cityDTO.getCityName(), cityDTO.getOrgId())) {
					String errorMessage = String.format("The CityName: %s already exists in this organization.",
							cityDTO.getCityName());
					throw new ApplicationException(errorMessage);
				}
				cityVO.setCityName(cityDTO.getCityName().toUpperCase());
			}
			message = "City Updated Successfully";
		}

		getCityVOFromCityDTO(cityVO, cityDTO);
		cityRepo.save(cityVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("cityVO", cityVO);
		return response;
	}

	private void getCityVOFromCityDTO(CityVO cityVO, CityDTO cityDTO) throws ApplicationException {
		cityVO.setCityCode(cityDTO.getCityCode().toUpperCase());
		cityVO.setCityName(cityDTO.getCityName().toUpperCase());
		if (cityDTO.getCountry() != null && cityDTO.getCountry() != 0) {

			CountryVO countryVO = countryRepo.findById(cityDTO.getCountry())
					.orElseThrow(() -> new ApplicationException("Country not found with id : " + cityDTO.getCountry()));

			cityVO.setCountry(countryVO);
		}

		if (cityDTO.getState() != null && cityDTO.getState() != 0) {

			StateVO stateVO = stateRepo.findById(cityDTO.getState())
					.orElseThrow(() -> new ApplicationException("State not found with id : " + cityDTO.getState()));

			cityVO.setState(stateVO);
		}

		cityVO.setActive(cityDTO.isActive());
		cityVO.setOrgId(cityDTO.getOrgId());
		cityVO.setCancelRemarks(cityDTO.getCancelRemarks());

	}

	@Override
	public void deleteCity(Long cityid) {
		cityRepo.deleteById(cityid);
	}

	// Region

	@Override
	public List<RegionVO> getAllRegios() {

		return regionRepo.findAll();
	}

	@Override
	public List<RegionVO> getAllRegionsByOrgId(Long orgId) {
		return regionRepo.findAll(orgId);
	}

	@Override
	public Optional<RegionVO> getRegionById(Long Regionid) {
		return regionRepo.findById(Regionid);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateRegion(RegionDTO regionDTO) throws ApplicationException {
		RegionVO regionVO;
		String message;

		if (ObjectUtils.isEmpty(regionDTO.getId())) {
			if (regionRepo.existsByRegionNameAndOrgId(regionDTO.getRegionName(), regionDTO.getOrgId())) {
				String errorMessage = String.format("This RegionName:%s Already Exists in This Organization",
						regionDTO.getRegionName().toUpperCase());
				throw new ApplicationException(errorMessage);
			}
			if (regionRepo.existsByRegionCodeAndOrgId(regionDTO.getRegionCode(), regionDTO.getOrgId())) {
				String errorMessage = String.format("This RegionCode:%s Already Exists in This Organization",
						regionDTO.getRegionCode().toUpperCase());
				throw new ApplicationException(errorMessage);
			}
			// Create new region
			regionVO = new RegionVO();
			regionVO.setCreatedBy(regionDTO.getCreatedBy());
			regionVO.setUpdatedBy(regionDTO.getCreatedBy());
			message = "Region Created Successfully";
		} else {
			// Update existing region
			regionVO = regionRepo.findById(regionDTO.getId()).orElseThrow(
					() -> new ApplicationException("This Id Is Not Found Any Information: " + regionDTO.getId()));
			regionVO.setUpdatedBy(regionDTO.getCreatedBy());

			if (!regionVO.getRegionName().equalsIgnoreCase(regionDTO.getRegionName())) {
				if (regionRepo.existsByRegionNameAndOrgId(regionDTO.getRegionName(), regionDTO.getOrgId())) {
					String errorMessage = String.format("This RegionName:%s Already Exists in This Organization",
							regionDTO.getRegionName());
					throw new ApplicationException(errorMessage);
				}
				regionVO.setRegionName(regionDTO.getRegionName().toUpperCase());
			}

			if (!regionVO.getRegionCode().equalsIgnoreCase(regionDTO.getRegionCode())) {
				if (regionRepo.existsByRegionCodeAndOrgId(regionDTO.getRegionCode(), regionDTO.getOrgId())) {
					String errorMessage = String.format("This RegionCode:%s Already Exists in This Organization",
							regionDTO.getRegionCode());
					throw new ApplicationException(errorMessage);
				}
				regionVO.setRegionCode(regionDTO.getRegionCode().toUpperCase());
			}
			message = "Region Updated Successfully";
		}

		getRegionVOFromRegionDTO(regionVO, regionDTO);
		regionRepo.save(regionVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("regionVO", regionVO);
		return response;
	}

	private void getRegionVOFromRegionDTO(RegionVO regionVO, RegionDTO regionDTO) {
		regionVO.setActive(regionDTO.isActive());
		regionVO.setOrgId(regionDTO.getOrgId());
		regionVO.setCancel(regionDTO.isCancel());
		regionVO.setRegionCode(regionDTO.getRegionCode().toUpperCase());
		regionVO.setRegionName(regionDTO.getRegionName().toUpperCase());
	}

	@Override
	public void deleteRegion(Long regionid) {
		regionRepo.deleteById(regionid);
	}

	// Currency
	@Override
	public List<CurrencyVO> getAllCurrency(Long orgid) {

		return currencyRepo.findAll(orgid);
	}

	@Override
	public Optional<CurrencyVO> getCurrencyById(Long currencyid) {

		return currencyRepo.findById(currencyid);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateCurrency(CurrencyDTO currencyDTO) throws ApplicationException {

		CurrencyVO currencyVO;
		String message = null;
		CurrencyVO oldCurrency = null;
		CountryVO countryVO = countryRepo.findById(currencyDTO.getCountryId()).orElseThrow(
				() -> new ApplicationException("Country not found with id : " + currencyDTO.getCountryId()));
		if (ObjectUtils.isEmpty(currencyDTO.getId())) {

			if (currencyRepo.existsByOrgIdAndCountryAndCurrencyIgnoreCase(currencyDTO.getOrgId(), countryVO,
					currencyDTO.getCurrency())) {
				String errorMessage = String.format("This Currency:%s Already Exists in This Organization.",
						currencyDTO.getCurrency());
				throw new ApplicationException(errorMessage);
			}
			if (currencyRepo.existsByOrgIdAndCountryAndCurrencyDescriptionIgnoreCase(currencyDTO.getOrgId(), countryVO,
					currencyDTO.getCurrencyDescription())) {
				String errorMessage = String.format("This CurrencyDescription:%s Already Exists in This Organization.",
						currencyDTO.getCurrencyDescription());
				throw new ApplicationException(errorMessage);
			}
			if (currencyRepo.existsByOrgIdAndCountryAndSubCurrencyIgnoreCase(currencyDTO.getOrgId(), countryVO,
					currencyDTO.getSubCurrency())) {
				String errorMessage = String.format("This SubCurrency:%s Already Exists in This Organization.",
						currencyDTO.getSubCurrency());
				throw new ApplicationException(errorMessage);
			}

			// Create new currency
			currencyVO = new CurrencyVO();
			currencyVO.setCreatedBy(currencyDTO.getCreatedBy());
			currencyVO.setUpdatedBy(currencyDTO.getCreatedBy());
			message = "Currency Created Successfully";
		} else {
			// Update existing currency

			oldCurrency = currencyRepo.findById(currencyDTO.getId())
					.orElseThrow(() -> new ApplicationException("Currency master not found"));

			entityManager.detach(oldCurrency); // detach snapshot

			currencyVO = currencyRepo.findById(currencyDTO.getId()).orElseThrow(
					() -> new ApplicationException("This Id Is Not Found Any Information: " + currencyDTO.getId()));
			currencyVO.setUpdatedBy(currencyDTO.getCreatedBy());

			if (!currencyVO.getCurrency().equalsIgnoreCase(currencyDTO.getCurrency())) {
				if (currencyRepo.existsByOrgIdAndCountryAndCurrencyIgnoreCase(currencyDTO.getOrgId(), countryVO,
						currencyDTO.getCurrency())) {
					String errorMessage = String.format("This Currency:%s Already Exists in This Organization.",
							currencyDTO.getCurrency());
					throw new ApplicationException(errorMessage);
				}
				currencyVO.setCurrency(currencyDTO.getCurrency().toUpperCase());
			}
			if (!currencyVO.getSubCurrency().equalsIgnoreCase(currencyDTO.getSubCurrency())) {
				if (currencyRepo.existsByOrgIdAndCountryAndSubCurrencyIgnoreCase(currencyDTO.getOrgId(), countryVO,
						currencyDTO.getSubCurrency())) {
					String errorMessage = String.format("This SubCurrency:%s Already Exists in This Organization.",
							currencyDTO.getSubCurrency());
					throw new ApplicationException(errorMessage);
				}
				if (currencyDTO.getSubCurrency() != null) {
					currencyVO.setSubCurrency(currencyDTO.getSubCurrency().toUpperCase());
				}
			}
			if (!currencyVO.getCurrencyDescription().equalsIgnoreCase(currencyDTO.getCurrencyDescription())) {
				if (currencyRepo.existsByOrgIdAndCountryAndCurrencyDescriptionIgnoreCase(currencyDTO.getOrgId(),
						countryVO, currencyDTO.getCurrencyDescription())) {
					String errorMessage = String.format(
							"This CurrencyDescription:%s Already Exists in This Organization.",
							currencyDTO.getCurrencyDescription());
					throw new ApplicationException(errorMessage);
				}
				if (currencyDTO.getCurrencyDescription() != null) {
					currencyVO.setCurrencyDescription(currencyDTO.getCurrencyDescription().toUpperCase());
				}
			}
			message = "Currency Updated Successfully";
		}

		getCurrencyVOFromCurrencyDTO(currencyVO, currencyDTO);

		currencyRepo.save(currencyVO);
//		commonNotificationService.generateNotification(currencyVO.getScreenCode(), currencyVO.getId(), oldCurrency, currencyVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("currencyVO", currencyVO);
		return response;
	}

	private void getCurrencyVOFromCurrencyDTO(CurrencyVO currencyVO, CurrencyDTO currencyDTO)
			throws ApplicationException {
		currencyVO.setCurrency(currencyDTO.getCurrency().toUpperCase());
		if (currencyDTO.getSubCurrency() != null) {
			currencyVO.setSubCurrency(currencyDTO.getSubCurrency().toUpperCase());
		}
		if (currencyDTO.getCurrencyDescription() != null) {
			currencyVO.setCurrencyDescription(currencyDTO.getCurrencyDescription().toUpperCase());
		}
		currencyVO.setActive(currencyDTO.isActive());

		CountryVO countryVO = countryRepo.findById(currencyDTO.getCountryId()).orElseThrow(
				() -> new ApplicationException("Country not found with id : " + currencyDTO.getCountryId()));

		currencyVO.setCountry(countryVO);
		currencyVO.setOrgId(currencyDTO.getOrgId());

		currencyVO.setMainCurrency(currencyDTO.getMainCurrency().toUpperCase());
		currencyVO.setMainCurrencySymbol(currencyDTO.getMainCurrencySymbol());
		currencyVO.setSubSymbol(currencyDTO.getSubSymbol());
		currencyVO.setCurrencyRepresentation(currencyDTO.getCurrencyRepresentation());
		currencyVO.setCurrencyInteger(currencyDTO.getCurrencyInteger());
		currencyVO.setCurrencyDecimal(currencyDTO.getCurrencyDecimal());
		currencyVO.setCancelRemarks(currencyDTO.getCancelRemarks());

	}

	@Override
	public void deleteCurrency(Long currencyid) {
		currencyRepo.deleteById(currencyid);

	}

	@Override
	public Map<String, Object> createUpdateScreenNames(ScreenNamesDTO screenNamesDTO) throws ApplicationException {
		ScreenNamesVO screenNamesVO = new ScreenNamesVO();
		String message = null;

		if (ObjectUtils.isEmpty(screenNamesDTO.getId())) {

			// Validate if responsibility already exists by responsibility name
			if (screenNamesRepo.existsByScreenName(screenNamesDTO.getScreenName())) {
				throw new ApplicationException("Screen Name already exists");
			}
			if (screenNamesRepo.existsByScreenCode(screenNamesDTO.getScreenCode())) {
				throw new ApplicationException("Screen Code already exists");
			}

			screenNamesVO.setCreatedBy(screenNamesDTO.getCreatedBy());
			screenNamesVO.setUpdatedBy(screenNamesDTO.getCreatedBy());
			screenNamesVO.setActive(screenNamesDTO.isActive());
			screenNamesVO.setScreenCode(screenNamesDTO.getScreenCode());
			screenNamesVO.setScreenName(screenNamesDTO.getScreenName());
			// Set the values from screenNamesDTO to responsibilityVO
			message = "ScreenName Created successfully";

		} else {

			// Retrieve the existing ResponsibilityVO from the repository
			screenNamesVO = screenNamesRepo.findById(screenNamesDTO.getId())
					.orElseThrow(() -> new ApplicationException("Screen Name not found"));

			// Validate and update unique fields if changed
			if (!screenNamesVO.getScreenName().equalsIgnoreCase(screenNamesDTO.getScreenName())) {
				if (screenNamesRepo.existsByScreenName(screenNamesDTO.getScreenName())) {
					throw new ApplicationException("Screen Name already exists");
				}
				screenNamesVO.setScreenName(screenNamesDTO.getScreenName());
			}
			if (!screenNamesVO.getScreenCode().equalsIgnoreCase(screenNamesDTO.getScreenCode())) {
				if (screenNamesRepo.existsByScreenCode(screenNamesDTO.getScreenCode())) {
					throw new ApplicationException("Screen Code already exists");
				}
				screenNamesVO.setScreenCode(screenNamesDTO.getScreenCode());
			}
			screenNamesVO.setActive(screenNamesDTO.isActive());
			screenNamesVO.setUpdatedBy(screenNamesDTO.getCreatedBy());
			// Update the remaining fields from screenNamesDTO to responsibilityVO
			message = "ScreenName Updated successfully";
		}

		screenNamesRepo.save(screenNamesVO);
		Map<String, Object> response = new HashMap<>();
		response.put("screenNamesVO", screenNamesVO);
		response.put("message", message);
		return response;
	}

	@Override
	public List<ScreenNamesVO> getAllScreenNames() {

		return screenNamesRepo.findAll();
	}

	@Override
	public ScreenNamesVO getScreenNamesById(Long id) throws ApplicationException {

		if (ObjectUtils.isEmpty(id)) {
			throw new ApplicationException("Invalid Id");
		}

		ScreenNamesVO screenNamesVO = screenNamesRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Screen Name not found for Id: " + id));

		return screenNamesVO;
	}

	// Financila Year
//	@Override
//	public Map<String, Object> createUpdateFinYear(FinancialYearDTO financialYearDTO) throws ApplicationException {
//		FinancialYearVO financialYearVO = null;
//		String message;
//
//		if (ObjectUtils.isEmpty(financialYearDTO.getId())) {
//			if (financialYearRepo.existsByFinYearAndOrgId(financialYearDTO.getFinYear(), financialYearDTO.getOrgId())) {
//				String errorMessage = String.format("ThiS finyear:%s Already Exists This Organization .",
//						financialYearDTO.getFinYear());
//				throw new ApplicationException(errorMessage);
//			}
//
//			if (financialYearRepo.existsByFinYearIdentifierAndOrgId(financialYearDTO.getFinYearIdentifier(),
//					financialYearDTO.getOrgId())) {
//				String errorMessage = String.format("ThiS finyearidentifier:%s Already Exists This Organization .",
//						financialYearDTO.getFinYearIdentifier());
//				throw new ApplicationException(errorMessage);
//			}
//
//			if (financialYearRepo.existsByFinYearAndOrgId(financialYearDTO.getFinYearId(),
//					financialYearDTO.getOrgId())) {
//				String errorMessage = String.format("ThiS finyearid:%s Already Exists This Organization .",
//						financialYearDTO.getFinYearId());
//				throw new ApplicationException(errorMessage);
//			}
//
//			financialYearVO = new FinancialYearVO();
//			financialYearVO.setCreatedBy(financialYearDTO.getCreatedBy());
//			financialYearVO.setUpdatedBy(financialYearDTO.getCreatedBy());
//			message = "Financial Year Creation Successfully";
//
//		} else {
//			financialYearVO = financialYearRepo.findById(financialYearDTO.getId())
//					.orElseThrow(() -> new ApplicationException(String
//							.format("This Id Is Not Found Any Information, Invalid Id: %s", financialYearDTO.getId())));
//
//			if (financialYearVO.getFinYear() != financialYearDTO.getFinYear()) {
//				if (financialYearRepo.existsByFinYearAndOrgId(financialYearDTO.getFinYear(),
//						financialYearDTO.getOrgId())) {
//					String errorMessage = String.format("This finyear: %s already exists for this organization.",
//							financialYearDTO.getFinYear());
//					throw new ApplicationException(errorMessage);
//				}
//				financialYearVO.setFinYear(financialYearDTO.getFinYear());
//			}
//
//			if (!financialYearVO.getFinYearIdentifier().equals(financialYearDTO.getFinYearIdentifier())) {
//				if (financialYearRepo.existsByFinYearIdentifierAndOrgId(financialYearDTO.getFinYearIdentifier(),
//						financialYearDTO.getOrgId())) {
//					String errorMessage = String.format(
//							"This finyearIdentifier: %s already exists for this organization.",
//							financialYearDTO.getFinYearIdentifier());
//					throw new ApplicationException(errorMessage);
//				}
//				financialYearVO.setFinYearIdentifier(financialYearDTO.getFinYearIdentifier());
//			}
//
//			if (financialYearVO.getFinYearId() != financialYearDTO.getFinYearId()) {
//				if (financialYearRepo.existsByFinYearAndOrgId(financialYearDTO.getFinYearId(),
//						financialYearDTO.getOrgId())) {
//					String errorMessage = String.format("This finyearId: %s already exists for this organization.",
//							financialYearDTO.getFinYearId());
//					throw new ApplicationException(errorMessage);
//				}
//				financialYearVO.setFinYearId(financialYearDTO.getFinYearId());
//			}
//
//			financialYearVO.setUpdatedBy(financialYearDTO.getCreatedBy());
//			message = "Financial Year Updation Successfully";
//
//		}
//		getFinancialYearVOFromFinancialYearDTO(financialYearVO, financialYearDTO);
//		financialYearRepo.save(financialYearVO);
//		Map<String, Object> response = new HashMap<String, Object>();
//		response.put("financialYearVO", financialYearVO);
//		response.put("message", response);
//		return response;
//
//	}

	private void getFinancialYearVOFromFinancialYearDTO(FinancialYearVO financialYearVO,
			FinancialYearDTO financialYearDTO) {
		financialYearVO.setFinYear(financialYearDTO.getFinYear());
//		financialYearVO.setFinYearId(financialYearDTO.getFinYearId());
//		financialYearVO.setFinYearIdentifier(financialYearDTO.getFinYearIdentifier());
		financialYearVO.setStartDate(financialYearDTO.getStartDate());
		financialYearVO.setEndDate(financialYearDTO.getEndDate());
//		financialYearVO.setCurrentFinYear(financialYearDTO.isCurrentFinYear());
//		financialYearVO.setClosed(financialYearDTO.isClosed());
		financialYearVO.setOrgId(financialYearDTO.getOrgId());
		financialYearVO.setActive(financialYearDTO.isActive());
	}

	@Override
	public List<FinancialYearVO> getAllActiveFInYear(Long orgId) {
		return financialYearRepo.findAllActiveFinYear(orgId);
	}

	@Override
	public List<FinancialYearVO> getAllFInYearByOrgId(Long orgId) {
		return financialYearRepo.findFinancialYearByOrgId(orgId);
	}

	@Override
	public Optional<FinancialYearVO> getAllFInYearById(Long id) {
		return financialYearRepo.findById(id);
	}

	@Override
	public List<Map<String, Object>> getAllCurrencyForExRate(Long orgId) {
		Set<Object[]> getFullGridCurrency = currencyRepo.findCurrencyForFullGrid(orgId);
		return getCurrency(getFullGridCurrency); // Returning a list of Map<String, Object>
	}

	private List<Map<String, Object>> getCurrency(Set<Object[]> getFullGridCurrency) {
		List<Map<String, Object>> currencyList = new ArrayList<>(); // Correct variable name

		for (Object[] currency : getFullGridCurrency) { // Iterating over getFullGridCurrency
			Map<String, Object> currencyMap = new HashMap<>();
			currencyMap.put("id", currency[0] != null ? Integer.parseInt(currency[0].toString()) : 0);
			currencyMap.put("currency", currency[1] != null ? currency[1].toString() : "");
			currencyMap.put("currencyDescription", currency[2] != null ? currency[2].toString() : "");

			currencyList.add(currencyMap); // Add the Map to the list
		}
		return currencyList;
	}

//	@Override
//	public List<Map<String, Object>> getCompanyByOrgId(Long orgId) {
//
//		Set<Object[]> getCompanyBankDetails = companyRepo.findCompanyBankDetails(orgId);
//		return getBank(getCompanyBankDetails); // Returning a list of Map<String, Object>
//	}
//
//	private List<Map<String, Object>> getBank(Set<Object[]> getCompanyBankDetails) {
//		List<Map<String, Object>> bankDetailsList = new ArrayList<>(); // Correct variable name
//
//		for (Object[] bank : getCompanyBankDetails) { // Iterating over getFullGridCurrency
//			Map<String, Object> bankMap = new HashMap<>();
//			bankMap.put("bankName", bank[0] != null ? bank[0].toString() : "");
//			bankMap.put("accountCode", bank[1] != null ? bank[1].toString() : "");
//			bankMap.put("accountNo", bank[2] != null ? bank[2].toString() : "");
//			bankMap.put("ifsc", bank[3] != null ? bank[3].toString() : "");
//			bankMap.put("accountType", bank[4] != null ? bank[4].toString() : "");
//			bankMap.put("beneficiaryName", bank[5] != null ? bank[5].toString() : "");
//			bankMap.put("branch", bank[6] != null ? bank[6].toString() : "");
//
//			bankDetailsList.add(bankMap); // Add the Map to the list
//		}
//		return bankDetailsList;
//	}

	public CompanyVO uploadCompanyLogoInBloob(MultipartFile file, Long id) throws IOException {
		CompanyVO companyVO = companyRepo.findById(id).orElseThrow(() -> new RuntimeException("Company not found"));
		companyVO.setCompanyLogo(file.getBytes()); // Store image as byte array
		return companyRepo.save(companyVO);
	}

	// branch

	@Override
	@Transactional
	public Map<String, Object> createUpdateBranch(BranchDTO branchDTO) throws ApplicationException {

		BranchVO branchVO = new BranchVO();
		String message;

		if (branchDTO.getId() != null) {

			branchVO = branchRepo.findById(branchDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Branch Details"));

			branchVO.setUpdatedBy(branchDTO.getCreatedBy());

			if (!branchVO.getBranchName().equalsIgnoreCase(branchDTO.getBranchName())) {

				if (branchRepo.existsByBranchNameAndOrgId(branchDTO.getBranchName(), branchDTO.getOrgId())) {
					throw new ApplicationException("Branch Name : " + branchDTO.getBranchName() + " already exists.");
				}
			}

			if (!branchVO.getBranchCode().equalsIgnoreCase(branchDTO.getBranchCode())) {

				if (branchRepo.existsByBranchCodeAndOrgId(branchDTO.getBranchCode(), branchDTO.getOrgId())) {
					throw new ApplicationException("Branch Code : " + branchDTO.getBranchCode() + " already exists.");
				}
			}

			message = "Branch Updated Successfully";

		} else {

			if (branchRepo.existsByBranchNameAndOrgId(branchDTO.getBranchName(), branchDTO.getOrgId())) {
				throw new ApplicationException("Branch Name : " + branchDTO.getBranchName() + " already exists.");
			}

			if (branchRepo.existsByBranchCodeAndOrgId(branchDTO.getBranchCode(), branchDTO.getOrgId())) {
				throw new ApplicationException("Branch Code : " + branchDTO.getBranchCode() + " already exists.");
			}

			branchVO.setCreatedBy(branchDTO.getCreatedBy());
			branchVO.setUpdatedBy(branchDTO.getCreatedBy());

			message = "Branch Created Successfully";
		}

		createUpdateBranchVO(branchDTO, branchVO);

		branchRepo.save(branchVO);
		Map<String, Object> response = new HashMap<>();
		response.put("branchVO", branchVO);
		response.put("message", message);

		return response;
	}

	private void createUpdateBranchVO(BranchDTO dto, BranchVO branchVO) throws ApplicationException {

		branchVO.setBranchCode(dto.getBranchCode().toUpperCase());
		branchVO.setBranchName(dto.getBranchName().toUpperCase());
		branchVO.setBranchIncharge(dto.getBranchIncharge());
		branchVO.setPhoneNo(dto.getPhoneNo());
		branchVO.setEmail(dto.getEmail());
		branchVO.setAddress(dto.getAddress());
		branchVO.setEccNo(dto.getEccNo());
		branchVO.setDivision(dto.getDivision());
		branchVO.setPincode(dto.getPincode());

		branchVO.setGstinNo(dto.getGstinNo());
		branchVO.setPanNo(dto.getPanNo());
		branchVO.setCinNo(dto.getCinNo());
		branchVO.setDunsNo(dto.getDunsNo());

		branchVO.setOrgId(dto.getOrgId());

		branchVO.setActive(dto.isActive());
		branchVO.setCancelRemarks(dto.getCancelRemarks());

		if (dto.getStateId() != null && dto.getStateId() != 0) {

			StateVO state = stateRepo.findById(dto.getStateId())
					.orElseThrow(() -> new ApplicationException("State Not Found"));

			branchVO.setState(state);
		}

		if (dto.getCityId() != null && dto.getCityId() != 0) {

			CityVO city = cityRepo.findById(dto.getCityId())
					.orElseThrow(() -> new ApplicationException("City Not Found"));

			branchVO.setCity(city);
		}

		// Delete old Bank Details while updating
		if (dto.getId() != null) {

			List<BankDetailsVO> bankList = bankDetailsRepo.findByBranchVO(branchVO);

			bankDetailsRepo.deleteAll(bankList);
		}

		List<BankDetailsVO> bankList = new ArrayList<>();

		if (dto.getBankDetails() != null && !dto.getBankDetails().isEmpty()) {

			for (BankDetailsDTO bankDTO : dto.getBankDetails()) {

				BankDetailsVO bankVO = new BankDetailsVO();

				bankVO.setBankName(bankDTO.getBankName());
				bankVO.setIfscCode(bankDTO.getIfscCode());
				bankVO.setAccountNo(bankDTO.getAccountNo());
				bankVO.setBankBranch(bankDTO.getBankBranch());

				// Parent Mapping
				bankVO.setBranchVO(branchVO);

				// ⭐ Add to list
				bankList.add(bankVO);
			}

			// Set child list to parent
			branchVO.setBankDetailsVO(bankList);
		}
	}

	@Override
	public BranchVO getBranchById(Long id) throws ApplicationException {

		if (ObjectUtils.isEmpty(id)) {
			throw new ApplicationException("Invalid Id");
		}

		BranchVO branchVO = branchRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Branch not found for Id: " + id));

		return branchVO;
	}

	@Override
	public List<BranchVO> getBranchByOrgId(Long orgId) throws ApplicationException {

		List<BranchVO> branchList = branchRepo.getBranchByOrgId(orgId);

		if (branchList.isEmpty()) {
			throw new ApplicationException("No branch Details Found");
		}

		return branchList;
	}

	// Transport Master

	@Override
	@Transactional
	public Map<String, Object> updateCreateTransportMaster(@Valid TransportMasterDTO transportMasterDTO)
			throws ApplicationException {

		TransportMasterVO transportMasterVO = new TransportMasterVO();
		String message;

		if (ObjectUtils.isNotEmpty(transportMasterDTO.getId())) {

			transportMasterVO = transportRepo.findById(transportMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Transport Details"));

			if (!transportMasterVO.getTransportName().equalsIgnoreCase(transportMasterDTO.getTransportName())) {

				if (transportRepo.existsByTransportNameAndOrgId(transportMasterDTO.getTransportName(),
						transportMasterDTO.getOrgId())) {

					throw new ApplicationException("The Transport : " + transportMasterDTO.getTransportName()
							+ " already exists in this Organization.");
				}
			}

			createUpdateTransportMasterVOByTransportMasterDTO(transportMasterDTO, transportMasterVO);

			transportMasterVO.setUpdated_By(transportMasterDTO.getCreatedBy());

			message = "Transport Updated Successfully";

		} else {

			if (transportRepo.existsByTransportNameAndOrgId(transportMasterDTO.getTransportName(),
					transportMasterDTO.getOrgId())) {

				throw new ApplicationException("The Transport : " + transportMasterDTO.getTransportName()
						+ " already exists in this Organization.");
			}

			createUpdateTransportMasterVOByTransportMasterDTO(transportMasterDTO, transportMasterVO);

			transportMasterVO.setCreatedBy(transportMasterDTO.getCreatedBy());
			transportMasterVO.setUpdated_By(transportMasterDTO.getCreatedBy());

			message = "Transport Created Successfully";
		}

		transportRepo.save(transportMasterVO);

		Map<String, Object> response = new HashMap<>();
		response.put("transportMasterVO", transportMasterVO);
		response.put("message", message);

		return response;
	}

	private void createUpdateTransportMasterVOByTransportMasterDTO(TransportMasterDTO transportMasterDTO,
			TransportMasterVO transportMasterVO) throws ApplicationException {

		transportMasterVO.setTransportName(transportMasterDTO.getTransportName().toUpperCase());
		transportMasterVO.setAddress(transportMasterDTO.getAddress());
		transportMasterVO.setOrgId(transportMasterDTO.getOrgId());
		transportMasterVO.setActive(transportMasterDTO.getActive());
		transportMasterVO.setCancelRemarks(transportMasterDTO.getCancelRemarks());
		if (transportMasterDTO.getBranch() != null && transportMasterDTO.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(transportMasterDTO.getBranch())
					.orElseThrow(() -> new ApplicationException("branch Not Found"));

			transportMasterVO.setBranch(branch);
		}
	}

	@Override
	public TransportMasterVO getTransportNameById(Long id) throws ApplicationException {

		return transportRepo.findById(id).orElseThrow(() -> new ApplicationException("Invalid Transport Details"));
	}

	@Override
	public List<TransportMasterVO> getTransportNameByOrgId(Long orgId, Long branchCode) throws ApplicationException {

		List<TransportMasterVO> transportList = transportRepo.findByOrgIdAndBranch(orgId, branchCode);

		if (transportList.isEmpty()) {
			throw new ApplicationException("No Transport Details Found");
		}

		return transportList;
	}

	@Override
	@Transactional
	public Map<String, Object> updateCreateListOfValues(@Valid ListOfValuesDTO dto) throws ApplicationException {

		ListOfValuesVO listVO = new ListOfValuesVO();
		String message;

		if (ObjectUtils.isNotEmpty(dto.getId())) {

			listVO = listOfValuesRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("List Of Values Not Found"));

			listVO.setUpdatedBy(dto.getCreatedBy());

			if (!listVO.getListCode().equalsIgnoreCase(dto.getListCode())) {

				if (listOfValuesRepo.existsByListCodeAndOrgId(dto.getListCode(), dto.getOrgId())) {

					throw new ApplicationException("List Code already exists.");
				}
			}

			createUpdateListVO(dto, listVO);

			message = "List Of Values Updated Successfully";

		} else {

			if (listOfValuesRepo.existsByListCodeAndOrgId(dto.getListCode(), dto.getOrgId())) {

				throw new ApplicationException("List Code already exists.");
			}

			listVO.setCreatedBy(dto.getCreatedBy());
			listVO.setUpdatedBy(dto.getCreatedBy());

			createUpdateListVO(dto, listVO);

			message = "List Of Values Created Successfully";
		}

		listVO = listOfValuesRepo.save(listVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("listOfValuesVO", listVO);

		return response;
	}

	private void createUpdateListVO(ListOfValuesDTO dto, ListOfValuesVO listVO) throws ApplicationException {

		listVO.setListCode(dto.getListCode().toUpperCase());
		listVO.setListDescription(dto.getListDescription().toUpperCase());
		listVO.setOrgId(dto.getOrgId());
		listVO.setActive(dto.isActive());
		listVO.setCancelRemarks(dto.getCancelRemarks());

		if (dto.getBranch() != null && dto.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			listVO.setBranch(branch);
		}

		List<ListOfValuesDetailsVO> detailList = new ArrayList<>();

		for (ListOfValuesDetailsDTO detailDTO : dto.getDetails()) {

			ListOfValuesDetailsVO detailVO = null;

			if (detailDTO.getId() != null) {

				detailVO = listOfValuesDetailsRepo.findById(detailDTO.getId()).orElse(null);
			}

			if (detailVO == null) {

				detailVO = new ListOfValuesDetailsVO();
			}

			detailVO.setValueCode(detailDTO.getValueCode());
			detailVO.setValueDescription(detailDTO.getValueDescription());
			detailVO.setActive(detailDTO.isActive());
			detailVO.setListOfValuesVO(listVO);

			detailList.add(detailVO);
		}

		listVO.setListOfValuesDetailsVO(detailList);
	}

	@Override
	public ListOfValuesVO getListOfValuesById(Long id) {

		return listOfValuesRepo.getListOfValuesById(id);

	}

	@Override
	public List<ListOfValuesVO> getListOfValuesByOrgId(Long orgId, Long branchId) {

		return listOfValuesRepo.getListOfValuesByOrgId(orgId, branchId);
	}

	@Override
	public List<Map<String, Object>> getBudgetGroup(Long orgId, String name) throws ApplicationException {

		Set<Object[]> obj = listOfValuesRepo.getListValuesDetailsForBudget(orgId, name);
		return ListofValue(obj);
	}

	private List<Map<String, Object>> ListofValue(Set<Object[]> obj) {
		List<Map<String, Object>> details = new ArrayList<>();
		for (Object[] det : obj) {
			Map<String, Object> mp = new HashMap<>();
			mp.put("id", det[0] != null ? det[0].toString() : "");
			mp.put("valuesDescription", det[1] != null ? det[1].toString() : "");
			details.add(mp);
		}
		return details;
	}

	// GST Rate Master

	@Override
	@Transactional
	public Map<String, Object> updateCreateGSTRateMaster(@Valid GSTRateMasterDTO dto) throws ApplicationException {

		GSTRateMasterVO vo = new GSTRateMasterVO();
		String message;

		if (ObjectUtils.isNotEmpty(dto.getId())) {

			vo = gstRateMasterRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("Invalid GST Rate Master"));

			// Duplicate Check
//			if (!vo.getCategory().getId().equals(dto.getCategory())) {
//
//				if (gstRateMasterRepo.existsByCategoryIdAndOrgId(dto.getCategory(), dto.getOrgId())) {
//
//					throw new ApplicationException("GST Rate Master already exists.");
//				}
//			}

			createUpdateGSTRateMasterVOByDTO(dto, vo);

			vo.setUpdatedBy(dto.getCreatedBy());

			message = "GST Rate Master Updated Successfully";

		} else {

			// Duplicate Check
//			if (gstRateMasterRepo.existsByCategoryIdAndOrgId(dto.getCategory(), dto.getOrgId())) {
//
//				throw new ApplicationException("GST Rate Master already exists.");
//			}

			createUpdateGSTRateMasterVOByDTO(dto, vo);

			vo.setCreatedBy(dto.getCreatedBy());
			vo.setUpdatedBy(dto.getCreatedBy());

			message = "GST Rate Master Created Successfully";
		}
		// Save Entity
		GSTRateMasterVO savedVO = gstRateMasterRepo.save(vo);

		// Convert Entity to Response DTO
		GSTRateMasterResponseDTO responseDTO = convertToResponse(savedVO);

		Map<String, Object> map = new HashMap<>();
		map.put("gSTRateMasterVO", responseDTO);
		map.put("message", message);

		return map;

	}

	private void createUpdateGSTRateMasterVOByDTO(GSTRateMasterDTO dto, GSTRateMasterVO vo)
			throws ApplicationException {

		// Category
		if (dto.getCategory() != null) {

			ListOfValuesDetailsVO category = listOfValuesDetailsRepo.findById(dto.getCategory())
					.orElseThrow(() -> new ApplicationException("Category Not Found"));

			vo.setCategory(category);
		}

		// HSN SAC Code
		if (dto.getHsnSacCode() != null) {

			HsnVO hsn = hsnRepo.findById(dto.getHsnSacCode())
					.orElseThrow(() -> new ApplicationException("HSN/SAC Code Not Found"));

			vo.setHsnSacCode(hsn);
		}

//		// Branch
//		if (dto.getBranch() != null && dto.getBranch() != 0) {
//
//			BranchVO branch = branchRepo.findById(dto.getBranch())
//					.orElseThrow(() -> new ApplicationException("Branch Not Found"));
//
//			vo.setBranch(branch);
//		}

		vo.setDescription(dto.getDescription());
		vo.setWef(dto.getWef());
		vo.setTaxable(dto.isTaxable());
		vo.setRate(dto.getRate());
		vo.setIgst(dto.getIgst());
		vo.setSgst(dto.getSgst());
		vo.setCgst(dto.getCgst());
		vo.setDuplicateCheck(dto.isDuplicateCheck());
		vo.setOrgId(dto.getOrgId());
		vo.setCancelRemarks(dto.getCancelRemarks());
		vo.setActive(dto.isActive());
	}

	@Override
	public GSTRateMasterResponseDTO getGSTRateMasterById(Long id) throws ApplicationException {

		GSTRateMasterVO vo = gstRateMasterRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Invalid GST Rate Master Details"));

		return convertToResponse(vo);
	}

	@Override
	public List<GSTRateMasterResponseDTO> getGSTRateByOrgId(Long orgId) throws ApplicationException {

		List<GSTRateMasterVO> voList = gstRateMasterRepo.getGSTRateByOrgId(orgId);

		if (voList.isEmpty()) {
			throw new ApplicationException("No GST Rate Master Details Found");
		}

		List<GSTRateMasterResponseDTO> responseList = new ArrayList<>();

		for (GSTRateMasterVO vo : voList) {
			responseList.add(convertToResponse(vo));
		}

		return responseList;
	}

	private GSTRateMasterResponseDTO convertToResponse(GSTRateMasterVO vo) {

		GSTRateMasterResponseDTO dto = new GSTRateMasterResponseDTO();

		dto.setId(vo.getId());

		if (vo.getCategory() != null) {
			dto.setCategory(new CategoryResponseDTO(vo.getCategory().getId(), vo.getCategory().getValueCode(),
					vo.getCategory().getValueDescription()));
		}

		if (vo.getHsnSacCode() != null) {
			dto.setHsnSacCode(new HsnResponseDTO(vo.getHsnSacCode().getId(), vo.getHsnSacCode().getHsn(),
					vo.getHsnSacCode().getDescription()));
		}

//		if (vo.getBranch() != null) {
//			dto.setBranch(new BranchResponseDTO(vo.getBranch().getId(), vo.getBranch().getBranchCode(),
//					vo.getBranch().getBranchName()));
//		}

		dto.setDescription(vo.getDescription());
		dto.setWef(vo.getWef());
		dto.setTaxable(vo.isTaxable());
		dto.setRate(vo.getRate());
		dto.setIgst(vo.getIgst());
		dto.setSgst(vo.getSgst());
		dto.setCgst(vo.getCgst());
		dto.setDuplicateCheck(vo.isDuplicateCheck());
		dto.setOrgId(vo.getOrgId());
		dto.setCreatedBy(vo.getCreatedBy());
		dto.setUpdatedBy(vo.getUpdatedBy());
		dto.setCancelRemarks(vo.getCancelRemarks());
		dto.setActive(vo.getActive());

		return dto;
	}

	// ServiceAccMaster

	@Override
	@Transactional
	public Map<String, Object> updateCreateServiceAccMaster(ServiceAccMasterDTO serviceAccMasterDTO)
			throws ApplicationException {

		ServiceAccMasterVO serviceAccMasterVO = new ServiceAccMasterVO();
		String message;

		if (ObjectUtils.isNotEmpty(serviceAccMasterDTO.getId())) {

			serviceAccMasterVO = serviceAccMasterRepo.findById(serviceAccMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("Service Accounting Master Not Found"));

			if (!serviceAccMasterVO.getServiceName().equalsIgnoreCase(serviceAccMasterDTO.getServiceName())) {

				if (serviceAccMasterRepo.existsByServiceNameAndOrgId(serviceAccMasterDTO.getServiceName(),
						serviceAccMasterDTO.getOrgId())) {

					throw new ApplicationException("The Service Accounting Master : "
							+ serviceAccMasterDTO.getServiceName() + " already exists in this Organization.");
				}
			}

			serviceAccMasterVO.setUpdatedBy(serviceAccMasterDTO.getCreatedBy());

			createUpdateServiceAccMasterVOByServiceAccMasterDTO(serviceAccMasterDTO, serviceAccMasterVO);

			message = "Service Accounting Master Updated Successfully";

		} else {

			if (serviceAccMasterRepo.existsByServiceNameAndOrgId(serviceAccMasterDTO.getServiceName(),
					serviceAccMasterDTO.getOrgId())) {

				throw new ApplicationException("The Service Accounting Master : " + serviceAccMasterDTO.getServiceName()
						+ " already exists in this Organization.");
			}

			serviceAccMasterVO.setCreatedBy(serviceAccMasterDTO.getCreatedBy());
			serviceAccMasterVO.setUpdatedBy(serviceAccMasterDTO.getCreatedBy());

			createUpdateServiceAccMasterVOByServiceAccMasterDTO(serviceAccMasterDTO, serviceAccMasterVO);

			message = "Service Accounting Master Created Successfully";
		}

		ServiceAccMasterVO savedServiceMaster = serviceAccMasterRepo.save(serviceAccMasterVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("serviceAccMasterVO", buildServiceAccMasterResponse(savedServiceMaster));

		return response;
	}

	private ServiceAccMasterResponseDTO buildServiceAccMasterResponse(ServiceAccMasterVO serviceAccMasterVO) {

		ServiceAccMasterResponseDTO responseDTO = new ServiceAccMasterResponseDTO();

		responseDTO.setId(serviceAccMasterVO.getId());
		responseDTO.setServiceName(serviceAccMasterVO.getServiceName());
		responseDTO.setServiceDescription(serviceAccMasterVO.getServiceDescription());

		if (serviceAccMasterVO.getBranch() != null) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();
			branchDTO.setId(serviceAccMasterVO.getBranch().getId());
			branchDTO.setBranchName(serviceAccMasterVO.getBranch().getBranchName());

			responseDTO.setBranch(branchDTO);
		}

		if (serviceAccMasterVO.getHsnCode() != null) {

			HsnResponseImageDTO hsnDTO = new HsnResponseImageDTO();
			hsnDTO.setId(serviceAccMasterVO.getHsnCode().getId());
			hsnDTO.setHsnCode(serviceAccMasterVO.getHsnCode().getHsn());

			responseDTO.setItemHsn(hsnDTO);
		}

		responseDTO.setOrgId(serviceAccMasterVO.getOrgId());

		responseDTO.setCreatedBy(serviceAccMasterVO.getCreatedBy());
		responseDTO.setUpdatedBy(serviceAccMasterVO.getUpdatedBy());
		responseDTO.setActive(serviceAccMasterVO.getActive());

		responseDTO.setCancelRemarks(serviceAccMasterVO.getCancelRemarks());

		return responseDTO;
	}

	private void createUpdateServiceAccMasterVOByServiceAccMasterDTO(@Valid ServiceAccMasterDTO serviceAccMasterDTO,
			ServiceAccMasterVO serviceAccMasterVO) throws ApplicationException {

		serviceAccMasterVO.setServiceName(serviceAccMasterDTO.getServiceName().toUpperCase());
		serviceAccMasterVO.setServiceDescription(serviceAccMasterDTO.getServiceDescription());
		serviceAccMasterVO.setOrgId(serviceAccMasterDTO.getOrgId());

		serviceAccMasterVO.setActive(serviceAccMasterDTO.isActive());
		serviceAccMasterVO.setCancelRemarks(serviceAccMasterDTO.getCancelRemarks());

		if (serviceAccMasterDTO.getBranchId() != null && serviceAccMasterDTO.getBranchId() != 0) {

			BranchVO branch = branchRepo.findById(serviceAccMasterDTO.getBranchId())
					.orElseThrow(() -> new ApplicationException("branch Not Found"));

			serviceAccMasterVO.setBranch(branch);
		}

		if (serviceAccMasterDTO.getHsnId() != null && serviceAccMasterDTO.getHsnId() != 0) {

			HsnVO hsnVO = hsnRepo.findById(serviceAccMasterDTO.getHsnId())
					.orElseThrow(() -> new ApplicationException("HSN Not Found"));

			serviceAccMasterVO.setHsnCode(hsnVO);
		}

	}

	@Override
	public ServiceAccMasterResponseDTO getServiceAccMasterById(Long id) throws ApplicationException {

		ServiceAccMasterVO ServiceAccMasterVO = serviceAccMasterRepo.getServiceAccMasterById(id);

		if (ServiceAccMasterVO == null) {
			throw new ApplicationException("ServiceAccountingMaster  Not Found");
		}

		return buildServiceAccMasterResponse(ServiceAccMasterVO);
	}

	@Override
	public List<ServiceAccMasterResponseDTO> getServiceAccMasterByOrgId(Long orgId, Long branchId)
			throws ApplicationException {

		List<ServiceAccMasterVO> employeeList = serviceAccMasterRepo.getServiceAccMasterByOrgId(orgId, branchId);

		if (employeeList == null || employeeList.isEmpty()) {
			throw new ApplicationException("ServiceAccountingMaster Not Found");
		}

		List<ServiceAccMasterResponseDTO> responseList = new ArrayList<>();

		for (ServiceAccMasterVO employeeMasterVO : employeeList) {
			responseList.add(buildServiceAccMasterResponse(employeeMasterVO));
		}

		return responseList;
	}
	// locationmaster

	@Override
	@Transactional
	public Map<String, Object> updateCreateLocationMaster(@Valid LocationDTO locationDTO) throws ApplicationException {

		LocationVO locationVO = new LocationVO();
		String message;

		if (ObjectUtils.isNotEmpty(locationDTO.getId())) {

			locationVO = locationRepo.findById(locationDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Location Details"));

			if (!locationVO.getLocationId().equalsIgnoreCase(locationDTO.getLocationId())) {

				if (locationRepo.existsByLocationIdAndOrgId(locationDTO.getLocationId(), locationDTO.getOrgId())) {

					throw new ApplicationException(
							"The Location : " + locationDTO.getLocationId() + " already exists in this Organization.");
				}
			}

			createUpdateLocationVOByLocationDTO(locationDTO, locationVO);

			locationVO.setUpdatedBy(locationDTO.getCreatedBy());

			message = "Location Updated Successfully";

		} else {

			if (locationRepo.existsByLocationIdAndOrgId(locationDTO.getLocationId(), locationDTO.getOrgId())) {

				throw new ApplicationException(
						"The Location : " + locationDTO.getLocationId() + " already exists in this Organization.");
			}

			createUpdateLocationVOByLocationDTO(locationDTO, locationVO);

			locationVO.setCreatedBy(locationDTO.getCreatedBy());
			locationVO.setUpdatedBy(locationDTO.getCreatedBy());

			message = "Location Created Successfully";
		}
		LocationVO savedLocation = locationRepo.save(locationVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("locationVO", buildLocationResponse(savedLocation));

		return response;
	}

	private LocationResponseDTO buildLocationResponse(LocationVO locationVO) {

		LocationResponseDTO response = new LocationResponseDTO();

		response.setId(locationVO.getId());
		response.setOrgId(locationVO.getOrgId());
		response.setLocationId(locationVO.getLocationId());
		response.setLocationName(locationVO.getLocationName());
		response.setAddress(locationVO.getAddress());
		response.setPhoneNo(locationVO.getPhoneNo());
		response.setFaxNo(locationVO.getFaxNo());
		response.setEmail(locationVO.getEmail());
		response.setConsiderMrp(locationVO.getConsiderMrp());
		response.setCreatedBy(locationVO.getCreatedBy());
		response.setCancelRemarks(locationVO.getCancelRemarks());
		response.setActive(locationVO.getActive());

		if (locationVO.getBranch() != null) {

			BranchResponseDTO branchDTO = new BranchResponseDTO();
			branchDTO.setId(locationVO.getBranch().getId());
			branchDTO.setBranchName(locationVO.getBranch().getBranchName());

			response.setBranchId(branchDTO);
		}

//		if (locationVO.getPlantId() != null) {
//			BranchResponseDTO plantDTO = new BranchResponseDTO();
//			plantDTO.setId(locationVO.getPlantId().getId());
//			plantDTO.setBranchName(locationVO.getPlantId().getBranchName());
//			response.setPlantId(plantDTO);
//		}

		if (locationVO.getLocationType() != null) {

			ListOfVlauesDetailsResponseDTO dto = new ListOfVlauesDetailsResponseDTO();
			dto.setId(locationVO.getLocationType().getId());
			dto.setValueCode(locationVO.getLocationType().getValueCode());
			dto.setValueDescription(locationVO.getLocationType().getValueDescription());
			response.setLocationTypeId(dto);
		}

		if (locationVO.getBelongsTo() != null) {

			ListOfVlauesDetailsResponseDTO dto = new ListOfVlauesDetailsResponseDTO();
			dto.setId(locationVO.getBelongsTo().getId());
			dto.setValueCode(locationVO.getBelongsTo().getValueCode());
			dto.setValueDescription(locationVO.getBelongsTo().getValueDescription());
			response.setBelongsToId(dto);
		}

		if (locationVO.getContactPersonName() != null) {

			EmployeeMasterDetailsReponseDTO employeeDTO = new EmployeeMasterDetailsReponseDTO();
			employeeDTO.setId(locationVO.getContactPersonName().getId());
			employeeDTO.setEmployeeName(locationVO.getContactPersonName().getEmployeeName());

			response.setContactPersonNameId(employeeDTO);
		}

		if (locationVO.getPartyName() != null) {

			CustomerResponseDetailsDTO customerDTO = new CustomerResponseDetailsDTO();
			customerDTO.setId(locationVO.getPartyName().getId());
			customerDTO.setCustomerName(locationVO.getPartyName().getCustomerName());

			response.setPartyNameId(customerDTO);
		}

		return response;
	}

	private void createUpdateLocationVOByLocationDTO(LocationDTO locationDTO, LocationVO locationVO)
			throws ApplicationException {

		locationVO.setLocationId(locationDTO.getLocationId().toUpperCase());
		locationVO.setOrgId(locationDTO.getOrgId());
		locationVO.setPhoneNo(locationDTO.getPhoneNo());
		locationVO.setFaxNo(locationDTO.getFaxNo());
		locationVO.setEmail(locationDTO.getEmail());
		locationVO.setConsiderMrp(locationDTO.getConsiderMrp());
		locationVO.setAddress(locationDTO.getAddress());
		locationVO.setPhoneNo(locationDTO.getPhoneNo());
		locationVO.setLocationName(locationDTO.getLocationName());
		locationVO.setActive(locationDTO.isActive());

		locationVO.setCancelRemarks(locationDTO.getCancelRemarks());
		if (locationDTO.getBranchId() != null && locationDTO.getBranchId() != 0) {

			BranchVO branch = branchRepo.findById(locationDTO.getBranchId())
					.orElseThrow(() -> new ApplicationException("branch Not Found"));

			locationVO.setBranch(branch);
		}
		if (locationDTO.getLocationTypeId() != null && locationDTO.getLocationTypeId() != 0) {

			ListOfValuesDetailsVO listOfValues = listOfValuesDetailsRepo.findById(locationDTO.getLocationTypeId())
					.orElseThrow(() -> new ApplicationException("location type Not Found"));

			locationVO.setLocationType(listOfValues);
		}
		if (locationDTO.getBelongsToId() != null && locationDTO.getBelongsToId() != 0) {

			ListOfValuesDetailsVO listOfValues = listOfValuesDetailsRepo.findById(locationDTO.getBelongsToId())
					.orElseThrow(() -> new ApplicationException("BelongsTo Not Found"));

			locationVO.setBelongsTo(listOfValues);
		}

//		if (locationDTO.getPlantId() != null && locationDTO.getPlantId() != 0) {
//
//			BranchVO branch = branchRepo.findById(locationDTO.getPlantId())
//					.orElseThrow(() -> new ApplicationException("branch Not Found"));
//
//			locationVO.setPlantId(branch);
//		}

		if (locationDTO.getContactPersonNameId() != null && locationDTO.getContactPersonNameId() != 0) {

			EmployeeMasterVO listOfValues = employeeRepo.findById(locationDTO.getContactPersonNameId())
					.orElseThrow(() -> new ApplicationException("ContactPersonName Not Found"));

			locationVO.setContactPersonName(listOfValues);
		}

		if (locationDTO.getPartyNameId() != null && locationDTO.getPartyNameId() != 0) {

			CustomerVO listOfValues = customerRepo.findById(locationDTO.getPartyNameId())
					.orElseThrow(() -> new ApplicationException("PartyName Not Found"));

			locationVO.setPartyName(listOfValues);
		}

	}

	@Override
	public LocationResponseDTO getLocationById(Long id) throws ApplicationException {

		LocationVO locationVO = locationRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Invalid Location Details"));

		return buildLocationResponse(locationVO);
	}

	@Override
	public List<LocationResponseDTO> getLocationByOrgId(Long orgId, Long branchCode) throws ApplicationException {

		List<LocationVO> locationList = locationRepo.findByOrgIdAndBranch(orgId, branchCode);

		if (locationList.isEmpty()) {
			throw new ApplicationException("No Location Details Found");
		}

		List<LocationResponseDTO> responseList = new ArrayList<>();

		for (LocationVO locationVO : locationList) {
			responseList.add(buildLocationResponse(locationVO));
		}

		return responseList;

	}

	// LME
	@Override
	@Transactional
	public Map<String, Object> updateCreateLMEMaster(@Valid LMEDTO lMEDTO) throws ApplicationException {

		LMEVO lMEVO = new LMEVO();
		String message;

		if (ObjectUtils.isNotEmpty(lMEDTO.getId())) {

			lMEVO = lMERepo.findById(lMEDTO.getId()).orElseThrow(() -> new ApplicationException("Invalid LME Details"));

			if (!lMEVO.getId().equals(lMEDTO.getId())) {

				if (lMERepo.existsByIdAndOrgId(lMEDTO.getId(), lMEDTO.getOrgId())) {

					throw new ApplicationException(
							"The LME : " + lMEDTO.getId() + " already exists in this Organization.");
				}
			}

			createUpdateLMEVOByLMEDTO(lMEDTO, lMEVO);

			lMEVO.setUpdatedBy(lMEDTO.getCreatedBy());

			message = "LME Updated Successfully";

		} else {

			if (lMERepo.existsByIdAndOrgId(lMEDTO.getId(), lMEDTO.getOrgId())) {

				throw new ApplicationException("The LME : " + lMEDTO.getId() + " already exists in this Organization.");
			}

			createUpdateLMEVOByLMEDTO(lMEDTO, lMEVO);

			lMEVO.setCreatedBy(lMEDTO.getCreatedBy());
			lMEVO.setUpdatedBy(lMEDTO.getCreatedBy());

			message = "LME Created Successfully";
		}

		lMERepo.save(lMEVO);

		Map<String, Object> response = new HashMap<>();
		response.put("lMEVO", lMEVO);
		response.put("message", message);

		return response;
	}

	private void createUpdateLMEVOByLMEDTO(LMEDTO lMEDTO, LMEVO lMEVO) throws ApplicationException {

		lMEVO.setOrgId(lMEDTO.getOrgId());
		lMEVO.setLmeRate(lMEDTO.getLmeRate());
		lMEVO.setLmeDateFrom(lMEDTO.getLmeDateFrom());
		lMEVO.setElmeDateTo(lMEDTO.getElmeDateTo());
		lMEVO.setFinYear(lMEDTO.getFinyear());
		lMEVO.setActive(lMEDTO.getActive());
		lMEVO.setCreatedBy(lMEDTO.getCreatedBy());

		lMEVO.setCancelRemarks(lMEDTO.getCancelRemarks());
		if (lMEDTO.getBranch() != null && lMEDTO.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(lMEDTO.getBranch())
					.orElseThrow(() -> new ApplicationException("branch Not Found"));

			lMEVO.setBranch(branch);
		}
		if (lMEDTO.getCurrencyName() != null && lMEDTO.getCurrencyName() != 0) {

			CurrencyVO currencyVO = currencyRepo.findById(lMEDTO.getCurrencyName())
					.orElseThrow(() -> new ApplicationException(" Currency Name Not Found"));

			lMEVO.setCurrencyName(currencyVO);
		}

	}

	@Override
	public LMEVO getLMEById(Long id) throws ApplicationException {

		return lMERepo.findById(id).orElseThrow(() -> new ApplicationException("Invalid LMES Details"));
	}

	@Override
	public List<LMEVO> getLMEByOrgId(Long orgId, Long branchCode) throws ApplicationException {

		List<LMEVO> transportList = lMERepo.findByOrgIdAndBranch(orgId, branchCode);

		if (transportList.isEmpty()) {
			throw new ApplicationException("No LME Details Found");
		}

		return transportList;
	}

	// Financial Year
	@Override
	@Transactional
	public Map<String, Object> createUpdateFinancialYear(@Valid FinancialYearDTO financialYearDTO)
			throws ApplicationException {

		FinancialYearVO financialYearVO = new FinancialYearVO();
		String message;

		if (ObjectUtils.isNotEmpty(financialYearDTO.getId())) {

			financialYearVO = financialYearRepo.findById(financialYearDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Financial Year Details"));

			if (!financialYearVO.getId().equals(financialYearDTO.getId())) {

				if (financialYearRepo.existsByIdAndOrgId(financialYearDTO.getId(), financialYearDTO.getOrgId())) {

					throw new ApplicationException("The Financial Year : " + financialYearDTO.getId()
							+ " already exists in this Organization.");
				}
			}

			createUpdateFinancialYearVOByFinancialYearDTO(financialYearDTO, financialYearVO);

			financialYearVO.setUpdatedBy(financialYearDTO.getCreatedBy());

			message = "Financil Year Updated Successfully";

		} else {

			if (financialYearRepo.existsByIdAndOrgId(financialYearDTO.getId(), financialYearDTO.getOrgId())) {

				throw new ApplicationException(
						"The Financil Year  : " + financialYearDTO.getId() + " already exists in this Organization.");
			}

			createUpdateFinancialYearVOByFinancialYearDTO(financialYearDTO, financialYearVO);

			financialYearVO.setCreatedBy(financialYearDTO.getCreatedBy());
			financialYearVO.setUpdatedBy(financialYearDTO.getCreatedBy());

			message = "Financil Year Created Successfully";
		}

		financialYearRepo.save(financialYearVO);

		Map<String, Object> response = new HashMap<>();
		response.put("financialYearVO", financialYearVO);
		response.put("message", message);

		return response;
	}

	private void createUpdateFinancialYearVOByFinancialYearDTO(FinancialYearDTO financialYearDTO,
			FinancialYearVO financialYearVO) throws ApplicationException {

		financialYearVO.setOrgId(financialYearDTO.getOrgId());
		financialYearVO.setFinYear(financialYearDTO.getFinYear());
		financialYearVO.setStartDate(financialYearDTO.getStartDate());
		financialYearVO.setEndDate(financialYearDTO.getEndDate());
		financialYearVO.setCreatedBy(financialYearDTO.getCreatedBy());
		financialYearVO.setActive(financialYearDTO.isActive());
		financialYearVO.setCancelRemarks(financialYearDTO.getCancelRemarks());
		financialYearVO.setFinYearId(financialYearDTO.getFinYearId());

	}

	@Override
	public FinancialYearVO getFinancialYearById(Long id) throws ApplicationException {

		return financialYearRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Invalid Financial Year Details"));
	}

	@Override
	public List<FinancialYearVO> getFinancialYearByOrgId(Long orgId) throws ApplicationException {

		List<FinancialYearVO> transportList = financialYearRepo.findFinancialYearByOrgId(orgId);

		if (transportList.isEmpty()) {
			throw new ApplicationException("No Financial Year Details Found");
		}

		return transportList;
	}

	// HSN

	@Override
	public List<HsnVO> getHsnByOrgId(Long orgId, Long branch) {
		return hsnRepo.findByOrgId(orgId, branch);
	}

	@Override
	public Optional<HsnVO> getHSNById(Long hsnId) {
		return hsnRepo.findById(hsnId);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateHSN(HsnDTO hsnDTO) throws ApplicationException {

		HsnVO hsnVO;
		String message;
		HsnVO oldHSN = null;

		ListOfValuesDetailsVO category = listOfValuesDetailsRepo.findById(hsnDTO.getCategory())
				.orElseThrow(() -> new ApplicationException("Category not found with id : " + hsnDTO.getCategory()));

		if (ObjectUtils.isEmpty(hsnDTO.getId())) {

			if (hsnRepo.existsByOrgIdAndCategoryAndHsnIgnoreCase(hsnDTO.getOrgId(), category, hsnDTO.getHsn())) {

				throw new ApplicationException(
						"This HSN : " + hsnDTO.getHsn() + " Already Exists in This Organization.");
			}

			hsnVO = new HsnVO();
			hsnVO.setCreatedBy(hsnDTO.getCreatedBy());
			hsnVO.setUpdatedBy(hsnDTO.getCreatedBy());

			message = "HSN Created Successfully";

		} else {

			oldHSN = hsnRepo.findById(hsnDTO.getId())
					.orElseThrow(() -> new ApplicationException("HSN Master not found"));

			entityManager.detach(oldHSN);

			hsnVO = hsnRepo.findById(hsnDTO.getId())
					.orElseThrow(() -> new ApplicationException("This Id Is Not Found : " + hsnDTO.getId()));

			hsnVO.setUpdatedBy(hsnDTO.getCreatedBy());

			if (!hsnVO.getHsn().equalsIgnoreCase(hsnDTO.getHsn())) {

				if (hsnRepo.existsByOrgIdAndCategoryAndHsnIgnoreCase(hsnDTO.getOrgId(), category, hsnDTO.getHsn())) {

					throw new ApplicationException(
							"This HSN : " + hsnDTO.getHsn() + " Already Exists in This Organization.");
				}

				hsnVO.setHsn(hsnDTO.getHsn().toUpperCase());
			}

			if (hsnDTO.getDescription() != null) {

				if (hsnVO.getDescription() == null
						|| !hsnVO.getDescription().equalsIgnoreCase(hsnDTO.getDescription())) {

					hsnVO.setDescription(hsnDTO.getDescription().toUpperCase());
				}
			}

			message = "HSN Updated Successfully";
		}

		getHSNVOFromDTO(hsnVO, hsnDTO);

		hsnRepo.save(hsnVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("hsnVO", hsnVO);

		return response;
	}

	private void getHSNVOFromDTO(HsnVO hsnVO, HsnDTO hsnDTO) throws ApplicationException {

		hsnVO.setHsn(hsnDTO.getHsn().toUpperCase());

		if (hsnDTO.getDescription() != null) {
			hsnVO.setDescription(hsnDTO.getDescription().toUpperCase());
		}

		hsnVO.setActive(hsnDTO.isActive());
		hsnVO.setOrgId(hsnDTO.getOrgId());
		hsnVO.setCancelRemarks(hsnDTO.getCancelRemarks());

		if (hsnDTO.getCategory() != null && hsnDTO.getCategory() != 0) {

			ListOfValuesDetailsVO category = listOfValuesDetailsRepo.findById(hsnDTO.getCategory()).orElseThrow(
					() -> new ApplicationException("Category not found with id : " + hsnDTO.getCategory()));

			hsnVO.setCategory(category);
		}
		if (hsnDTO.getBranch() != null && hsnDTO.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(hsnDTO.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			hsnVO.setBranch(branch);
		}
	}

	// Unit Master

	@Override
	public List<UnitMasterVO> getUnitMasterByOrgId(Long orgId) {
		return unitMasterRepo.findByOrgIdAndBranch(orgId);
	}

	@Override
	public Optional<UnitMasterVO> getUnitMasterById(Long id) {
		return unitMasterRepo.findById(id);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateUnitMaster(UnitMasterDTO unitMasterDTO) throws ApplicationException {

		UnitMasterVO unitMasterVO;
		String message;
		UnitMasterVO oldUnitMaster = null;

		if (ObjectUtils.isEmpty(unitMasterDTO.getId())) {

			if (unitMasterRepo.existsByOrgIdAndUnitIdIgnoreCase(unitMasterDTO.getOrgId(), unitMasterDTO.getUnitId())) {

				throw new ApplicationException(
						"This Unit Id : " + unitMasterDTO.getUnitId() + " Already Exists in This Organization.");
			}

			unitMasterVO = new UnitMasterVO();
			unitMasterVO.setCreatedBy(unitMasterDTO.getCreatedBy());
			unitMasterVO.setUpdatedBy(unitMasterDTO.getCreatedBy());

			message = "Unit Master Created Successfully";

		} else {

			oldUnitMaster = unitMasterRepo.findById(unitMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("Unit Master not found"));

			entityManager.detach(oldUnitMaster);

			unitMasterVO = unitMasterRepo.findById(unitMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("This Id Is Not Found : " + unitMasterDTO.getId()));

			unitMasterVO.setUpdatedBy(unitMasterDTO.getCreatedBy());

			if (!unitMasterVO.getUnitId().equalsIgnoreCase(unitMasterDTO.getUnitId())) {

				if (unitMasterRepo.existsByOrgIdAndUnitIdIgnoreCase(unitMasterDTO.getOrgId(),
						unitMasterDTO.getUnitId())) {

					throw new ApplicationException(
							"This Unit Id : " + unitMasterDTO.getUnitId() + " Already Exists in This Organization.");
				}

				unitMasterVO.setUnitId(unitMasterDTO.getUnitId().toUpperCase());
			}

			message = "Unit Master Updated Successfully";
		}

		getUnitMasterVOFromDTO(unitMasterVO, unitMasterDTO);

		unitMasterRepo.save(unitMasterVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("unitMasterVO", unitMasterVO);

		return response;
	}

	private void getUnitMasterVOFromDTO(UnitMasterVO unitMasterVO, UnitMasterDTO unitMasterDTO)
			throws ApplicationException {

		unitMasterVO.setUnitId(unitMasterDTO.getUnitId().toUpperCase());
		unitMasterVO.setOrgId(unitMasterDTO.getOrgId());
		unitMasterVO.setActive(unitMasterDTO.isActive());
		unitMasterVO.setCancelRemarks(unitMasterDTO.getCancelRemarks());
		unitMasterVO.setDescription(unitMasterDTO.getDescription());

	}
	// Uom Conversion

//	@Override
//	public List<UomConversionVO> getUomConversionByOrgId(Long orgId, Long branch) {
//		return uomConversionRepo.findByOrgIdAndBranch(orgId, branch);
//	}
//
//	@Override
//	public Optional<UomConversionVO> getUomConversionById(Long id) {
//		return uomConversionRepo.findById(id);
//	}\

	@Override
	public UomConversionResponseDTO getUomConversionById(Long id) throws ApplicationException {

		UomConversionVO vo = uomConversionRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Uom Master Details"));

		return convertToResponseUom(vo);
	}

	@Override
	public List<UomConversionResponseDTO> getUomConversionByOrgId(Long orgId, Long branchId)
			throws ApplicationException {

		List<UomConversionVO> voList = uomConversionRepo.findByOrgIdAndBranch(orgId, branchId);

		if (voList.isEmpty()) {
			throw new ApplicationException("No GST Rate Master Details Found");
		}

		List<UomConversionResponseDTO> responseList = new ArrayList<>();

		for (UomConversionVO vo : voList) {
			responseList.add(convertToResponseUom(vo));
		}

		return responseList;
	}

//	@Override
//	@Transactional
//	public Map<String, Object> createUpdateUomConversion(UomConversionDTO uomConversionDTO)
//			throws ApplicationException {
//
//		UomConversionVO uomConversionVO;
//		String message = null;
//		UomConversionVO oldUomConversion = null;
//
//		if (ObjectUtils.isEmpty(uomConversionDTO.getId())) {
//
//			if (uomConversionRepo.existsByOrgIdAndFromUnitAndToUnit(uomConversionDTO.getOrgId(),
//					uomConversionDTO.getFromUnit(), uomConversionDTO.getToUnit())) {
//
//				String errorMessage = String.format("This Conversion Already Exists in This Organization.");
//
//				throw new ApplicationException(errorMessage);
//			}
//
//			uomConversionVO = new UomConversionVO();
//			uomConversionVO.setCreatedBy(uomConversionDTO.getCreatedBy());
//			uomConversionVO.setUpdatedBy(uomConversionDTO.getCreatedBy());
//
//			message = "UOM Conversion Created Successfully";
//
//		} else {
//
//			oldUomConversion = uomConversionRepo.findById(uomConversionDTO.getId())
//					.orElseThrow(() -> new ApplicationException("UOM Conversion not found"));
//
//			entityManager.detach(oldUomConversion);
//
//			uomConversionVO = uomConversionRepo.findById(uomConversionDTO.getId())
//					.orElseThrow(() -> new ApplicationException("This Id Is Not Found : " + uomConversionDTO.getId()));
//
//			uomConversionVO.setUpdatedBy(uomConversionDTO.getCreatedBy());
//
//			if (!uomConversionVO.getFromUnit().equals(uomConversionDTO.getFromUnit())
//					|| !uomConversionVO.getToUnit().equals(uomConversionDTO.getToUnit())) {
//
//				if (uomConversionRepo.existsByOrgIdAndFromUnitAndToUnit(uomConversionDTO.getOrgId(),
//						uomConversionDTO.getFromUnit(), uomConversionDTO.getToUnit())) {
//
//					String errorMessage = "This Conversion Already Exists in This Organization.";
//					throw new ApplicationException(errorMessage);
//				}
//
//				UnitMasterVO fromUnit = unitMasterRepo.findById(uomConversionDTO.getFromUnit())
//						.orElseThrow(() -> new ApplicationException("From Unit not found"));
//
//				UnitMasterVO toUnit = unitMasterRepo.findById(uomConversionDTO.getToUnit())
//						.orElseThrow(() -> new ApplicationException("To Unit not found"));
//
//				uomConversionVO.setFromUnit(fromUnit);
//				uomConversionVO.setToUnit(toUnit);
//			}
//
//			uomConversionVO.setMultiplicationFactor(uomConversionDTO.getMultiplicationFactor());
//
//			message = "UOM Conversion Updated Successfully";
//		}
//
//		getUomConversionVOFromDTO(uomConversionVO, uomConversionDTO);
//
//		UomConversionVO saveVOs = uomConversionRepo.save(uomConversionVO);
//
//		Map<String, Object> response = new HashMap<>();
//
//		// Convert Entity to Response DTO
//		UomConversionResponseDTO responseDTO = convertToResponseUom(saveVOs);
//
//		Map<String, Object> map = new HashMap<>();
//		map.put("uomConversionVO", responseDTO);
//		map.put("message", message);
//
//		return response;
//	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateUomConversion(UomConversionDTO uomConversionDTO)
			throws ApplicationException {

		UomConversionVO uomConversionVO;
		String message;

		UnitMasterVO fromUnit = unitMasterRepo.findById(uomConversionDTO.getFromUnit())
				.orElseThrow(() -> new ApplicationException("From Unit not found"));

		UnitMasterVO toUnit = unitMasterRepo.findById(uomConversionDTO.getToUnit())
				.orElseThrow(() -> new ApplicationException("To Unit not found"));

		if (ObjectUtils.isEmpty(uomConversionDTO.getId())) {

			if (uomConversionRepo.existsByOrgIdAndFromUnitAndToUnit(uomConversionDTO.getOrgId(), fromUnit, toUnit)) {

				throw new ApplicationException("This Conversion Already Exists in This Organization.");
			}

			uomConversionVO = new UomConversionVO();
			uomConversionVO.setCreatedBy(uomConversionDTO.getCreatedBy());
			uomConversionVO.setUpdatedBy(uomConversionDTO.getCreatedBy());

			message = "UOM Conversion Created Successfully";

		} else {

			UomConversionVO oldVO = uomConversionRepo.findById(uomConversionDTO.getId())
					.orElseThrow(() -> new ApplicationException("UOM Conversion not found"));

			entityManager.detach(oldVO);

			uomConversionVO = uomConversionRepo.findById(uomConversionDTO.getId())
					.orElseThrow(() -> new ApplicationException("UOM Conversion not found"));

			if ((!uomConversionVO.getFromUnit().getId().equals(uomConversionDTO.getFromUnit()))
					|| (!uomConversionVO.getToUnit().getId().equals(uomConversionDTO.getToUnit()))) {

				if (uomConversionRepo.existsByOrgIdAndFromUnitAndToUnit(uomConversionDTO.getOrgId(), fromUnit,
						toUnit)) {

					throw new ApplicationException("This Conversion Already Exists in This Organization.");
				}
			}

			uomConversionVO.setUpdatedBy(uomConversionDTO.getCreatedBy());

			message = "UOM Conversion Updated Successfully";
		}

		getUomConversionVOFromDTO(uomConversionVO, uomConversionDTO);

		UomConversionVO savedVO = uomConversionRepo.save(uomConversionVO);

		UomConversionResponseDTO responseDTO = convertToResponseUom(savedVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("uomConversionVO", responseDTO);

		return response;
	}

	private void getUomConversionVOFromDTO(UomConversionVO uomConversionVO, UomConversionDTO uomConversionDTO)
			throws ApplicationException {

		UnitMasterVO fromUnit = unitMasterRepo.findById(uomConversionDTO.getFromUnit())
				.orElseThrow(() -> new ApplicationException("From Unit not found"));

		UnitMasterVO toUnit = unitMasterRepo.findById(uomConversionDTO.getToUnit())
				.orElseThrow(() -> new ApplicationException("To Unit not found"));

		uomConversionVO.setFromUnit(fromUnit);
		uomConversionVO.setToUnit(toUnit);
		uomConversionVO.setMultiplicationFactor(uomConversionDTO.getMultiplicationFactor());

		uomConversionVO.setOrgId(uomConversionDTO.getOrgId());
		uomConversionVO.setActive(uomConversionDTO.isActive());
		uomConversionVO.setCancelRemarks(uomConversionDTO.getCancelRemarks());

		if (uomConversionDTO.getBranch() != null && uomConversionDTO.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(uomConversionDTO.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			uomConversionVO.setBranch(branch);
		}

	}

	private UomConversionResponseDTO convertToResponseUom(UomConversionVO vo) {

		UomConversionResponseDTO dto = new UomConversionResponseDTO();

		dto.setId(vo.getId());

		if (vo.getFromUnit() != null) {

			UnitMasterResponseDTO fromUnit = new UnitMasterResponseDTO();
			fromUnit.setId(vo.getFromUnit().getId());
			fromUnit.setUnitId(vo.getFromUnit().getUnitId());
			fromUnit.setUnitDescription(vo.getFromUnit().getDescription());

			dto.setFromUnit(fromUnit);
		}

		if (vo.getToUnit() != null) {

			UnitMasterResponseDTO toUnit = new UnitMasterResponseDTO();
			toUnit.setId(vo.getToUnit().getId());
			toUnit.setUnitId(vo.getToUnit().getUnitId());
			toUnit.setUnitDescription(vo.getToUnit().getDescription());

			dto.setToUnit(toUnit);
		}

		if (vo.getBranch() != null) {

			dto.setBranch(new BranchResponseDTO(vo.getBranch().getId(), vo.getBranch().getBranchCode(),
					vo.getBranch().getBranchName()));
		}

		dto.setMultiplicationFactor(vo.getMultiplicationFactor());
		dto.setOrgId(vo.getOrgId());
		dto.setCreatedBy(vo.getCreatedBy());
		dto.setUpdatedBy(vo.getUpdatedBy());
		dto.setCancelRemarks(vo.getCancelRemarks());
//		dto.setDescription(vo.getDescription());
//		dto.setActive(vo.getActive());

		return dto;
	}
	// Grade Master

	@Override
	public List<GradeMasterVO> getGradeMasterByOrgId(Long orgId) {
		return gradeMasterRepo.findByOrgIdAndBranch(orgId);
	}

	@Override
	public Optional<GradeMasterVO> getGradeMasterById(Long id) {
		return gradeMasterRepo.findById(id);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateGradeMaster(GradeMasterDTO gradeMasterDTO) throws ApplicationException {

		GradeMasterVO gradeMasterVO;
		String message = null;
		GradeMasterVO oldGradeMaster = null;

		if (ObjectUtils.isEmpty(gradeMasterDTO.getId())) {

			if (gradeMasterRepo.existsByOrgIdAndGradeCodeIgnoreCase(gradeMasterDTO.getOrgId(),
					gradeMasterDTO.getGradeCode())) {

				String errorMessage = String.format("This Grade Code : %s Already Exists in This Organization.",
						gradeMasterDTO.getGradeCode());

				throw new ApplicationException(errorMessage);
			}

			gradeMasterVO = new GradeMasterVO();
			gradeMasterVO.setCreatedBy(gradeMasterDTO.getCreatedBy());
			gradeMasterVO.setUpdatedBy(gradeMasterDTO.getCreatedBy());

			message = "Grade Master Created Successfully";

		} else {

			oldGradeMaster = gradeMasterRepo.findById(gradeMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("Grade Master not found"));

			entityManager.detach(oldGradeMaster);

			gradeMasterVO = gradeMasterRepo.findById(gradeMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("This Id Is Not Found : " + gradeMasterDTO.getId()));

			gradeMasterVO.setUpdatedBy(gradeMasterDTO.getCreatedBy());

			if (!gradeMasterVO.getGradeCode().equalsIgnoreCase(gradeMasterDTO.getGradeCode())) {

				if (gradeMasterRepo.existsByOrgIdAndGradeCodeIgnoreCase(gradeMasterDTO.getOrgId(),
						gradeMasterDTO.getGradeCode())) {

					String errorMessage = String.format("This Grade Code : %s Already Exists in This Organization.",
							gradeMasterDTO.getGradeCode());

					throw new ApplicationException(errorMessage);
				}

				gradeMasterVO.setGradeCode(gradeMasterDTO.getGradeCode().toUpperCase());
			}

			if (!gradeMasterVO.getGradeDescription().equalsIgnoreCase(gradeMasterDTO.getGradeDescription())) {

				gradeMasterVO.setGradeDescription(gradeMasterDTO.getGradeDescription().toUpperCase());
			}

			if (gradeMasterDTO.getRemarks() != null) {
				gradeMasterVO.setRemarks(gradeMasterDTO.getRemarks().toUpperCase());
			}

			message = "Grade Master Updated Successfully";
		}

		getGradeMasterVOFromDTO(gradeMasterVO, gradeMasterDTO);

		gradeMasterRepo.save(gradeMasterVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("gradeMasterVO", gradeMasterVO);

		return response;
	}

	private void getGradeMasterVOFromDTO(GradeMasterVO gradeMasterVO, GradeMasterDTO gradeMasterDTO)
			throws ApplicationException {

		gradeMasterVO.setGradeCode(gradeMasterDTO.getGradeCode().toUpperCase());
		gradeMasterVO.setGradeDescription(gradeMasterDTO.getGradeDescription().toUpperCase());

		if (gradeMasterDTO.getRemarks() != null) {
			gradeMasterVO.setRemarks(gradeMasterDTO.getRemarks().toUpperCase());
		}

		gradeMasterVO.setActive(gradeMasterDTO.isActive());
		gradeMasterVO.setOrgId(gradeMasterDTO.getOrgId());
		gradeMasterVO.setCancelRemarks(gradeMasterDTO.getCancelRemarks());

	}

	// GSTStateMaster

	@Override
	public List<GSTStateMasterVO> getGSTStateMasterByOrgId(Long orgId, Long branch) {
		return gstStateMasterRepo.findByGSTStateMasterByOrgId(orgId, branch);
	}

	@Override
	public Optional<GSTStateMasterVO> getGSTStateMasterById(Long id) {
		return gstStateMasterRepo.findById(id);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateGSTStateMaster(GSTStateMasterDTO gstStateMasterDTO)
			throws ApplicationException {

		GSTStateMasterVO gstStateMasterVO;
		String message;
		GSTStateMasterVO oldGSTStateMaster = null;

		if (ObjectUtils.isEmpty(gstStateMasterDTO.getId())) {

			if (gstStateMasterRepo.existsByOrgIdAndStateCodeIgnoreCase(gstStateMasterDTO.getOrgId(),
					gstStateMasterDTO.getStateCode())) {

				String errorMessage = String.format("This State Code : %s Already Exists in This Organization.",
						gstStateMasterDTO.getStateCode());

				throw new ApplicationException(errorMessage);
			}

			gstStateMasterVO = new GSTStateMasterVO();
			gstStateMasterVO.setCreatedBy(gstStateMasterDTO.getCreatedBy());
			gstStateMasterVO.setUpdatedBy(gstStateMasterDTO.getCreatedBy());

			message = "GST State Master Created Successfully";

		} else {

			oldGSTStateMaster = gstStateMasterRepo.findById(gstStateMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("GST State Master not found"));

			entityManager.detach(oldGSTStateMaster);

			gstStateMasterVO = gstStateMasterRepo.findById(gstStateMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("This Id Is Not Found : " + gstStateMasterDTO.getId()));

			gstStateMasterVO.setUpdatedBy(gstStateMasterDTO.getCreatedBy());

			if (!gstStateMasterVO.getStateCode().equalsIgnoreCase(gstStateMasterDTO.getStateCode())) {

				if (gstStateMasterRepo.existsByOrgIdAndStateCodeIgnoreCase(gstStateMasterDTO.getOrgId(),
						gstStateMasterDTO.getStateCode())) {

					String errorMessage = String.format("This State Code : %s Already Exists in This Organization.",
							gstStateMasterDTO.getStateCode());

					throw new ApplicationException(errorMessage);
				}

				gstStateMasterVO.setStateCode(gstStateMasterDTO.getStateCode().toUpperCase());
			}

			if (!gstStateMasterVO.getStateName().equalsIgnoreCase(gstStateMasterDTO.getStateName())) {

				gstStateMasterVO.setStateName(gstStateMasterDTO.getStateName().toUpperCase());
			}

			if (!gstStateMasterVO.getGstStateId().equalsIgnoreCase(gstStateMasterDTO.getGstStateId())) {

				gstStateMasterVO.setGstStateId(gstStateMasterDTO.getGstStateId().toUpperCase());
			}

			message = "GST State Master Updated Successfully";
		}

		getGSTStateMasterVOFromDTO(gstStateMasterVO, gstStateMasterDTO);

		gstStateMasterRepo.save(gstStateMasterVO);

		Map<String, Object> response = new HashMap<>();
		response.put("message", message);
		response.put("gstStateMasterVO", gstStateMasterVO);

		return response;
	}

	private void getGSTStateMasterVOFromDTO(GSTStateMasterVO gstStateMasterVO, GSTStateMasterDTO gstStateMasterDTO)
			throws ApplicationException {

		gstStateMasterVO.setStateCode(gstStateMasterDTO.getStateCode().toUpperCase());

		gstStateMasterVO.setStateName(gstStateMasterDTO.getStateName().toUpperCase());

		gstStateMasterVO.setGstStateId(gstStateMasterDTO.getGstStateId().toUpperCase());

		gstStateMasterVO.setOrgId(gstStateMasterDTO.getOrgId());
		gstStateMasterVO.setActive(gstStateMasterDTO.isActive());
		gstStateMasterVO.setCancelRemarks(gstStateMasterDTO.getCancelRemarks());

//		if (gstStateMasterDTO.getBranch() != null && gstStateMasterDTO.getBranch() != 0) {
//
//			BranchVO branch = branchRepo.findById(gstStateMasterDTO.getBranch())
//					.orElseThrow(() -> new ApplicationException("Branch Not Found"));
//
//			gstStateMasterVO.setBranch(branch);
//		}
	}

	// DocumentTypeMaster

//	@Override
//	public List<DocumentTypeMasterVO> getDocumentTypeMasterByOrgId(Long orgId, Long branch) {
//		return documentTypeMasterRepo.findByOrgIdAndBranch(orgId, branch);
//	}
//
//	@Override
//	public Optional<DocumentTypeMasterVO> getDocumentTypeMasterById(Long id) {
//		return documentTypeMasterRepo.findById(id);
//	}
//
//	@Override
//	@Transactional
//	public Map<String, Object> createUpdateDocumentTypeMaster(DocumentTypeMasterDTO documentTypeMasterDTO)
//			throws ApplicationException {
//
//		DocumentTypeMasterVO documentTypeMasterVO;
//		String message;
//		DocumentTypeMasterVO oldDocumentTypeMaster = null;
//
//		if (ObjectUtils.isEmpty(documentTypeMasterDTO.getId())) {
//
//			if (documentTypeMasterRepo.existsByOrgIdAndCodeIgnoreCase(documentTypeMasterDTO.getOrgId(),
//					documentTypeMasterDTO.getCode())) {
//
//				throw new ApplicationException("Document Type Code : " + documentTypeMasterDTO.getCode()
//						+ " Already Exists in This Organization.");
//			}
//
//			documentTypeMasterVO = new DocumentTypeMasterVO();
//			documentTypeMasterVO.setCreatedBy(documentTypeMasterDTO.getCreatedBy());
//			documentTypeMasterVO.setUpdatedBy(documentTypeMasterDTO.getCreatedBy());
//
//			message = "Document Type Master Created Successfully";
//
//		} else {
//
//			oldDocumentTypeMaster = documentTypeMasterRepo.findById(documentTypeMasterDTO.getId())
//					.orElseThrow(() -> new ApplicationException("Document Type Master Not Found"));
//
//			entityManager.detach(oldDocumentTypeMaster);
//
//			documentTypeMasterVO = documentTypeMasterRepo.findById(documentTypeMasterDTO.getId()).orElseThrow(
//					() -> new ApplicationException("This Id Is Not Found : " + documentTypeMasterDTO.getId()));
//
//			documentTypeMasterVO.setUpdatedBy(documentTypeMasterDTO.getCreatedBy());
//
//			if (!documentTypeMasterVO.getCode().equalsIgnoreCase(documentTypeMasterDTO.getCode())) {
//
//				if (documentTypeMasterRepo.existsByOrgIdAndCodeIgnoreCase(documentTypeMasterDTO.getOrgId(),
//						documentTypeMasterDTO.getCode())) {
//
//					throw new ApplicationException("Document Type Code : " + documentTypeMasterDTO.getCode()
//							+ " Already Exists in This Organization.");
//				}
//
//				documentTypeMasterVO.setCode(documentTypeMasterDTO.getCode().toUpperCase());
//			}
//
//			message = "Document Type Master Updated Successfully";
//		}
//
//		getDocumentTypeMasterVOFromDTO(documentTypeMasterVO, documentTypeMasterDTO);
//
//		documentTypeMasterRepo.save(documentTypeMasterVO);
//
//		Map<String, Object> response = new HashMap<>();
//		response.put("message", message);
//		response.put("documentTypeMasterVO", documentTypeMasterVO);
//
//		return response;
//	}
//
//	private void getDocumentTypeMasterVOFromDTO(DocumentTypeMasterVO documentTypeMasterVO,
//			DocumentTypeMasterDTO documentTypeMasterDTO) throws ApplicationException {
//
//		documentTypeMasterVO.setCode(documentTypeMasterDTO.getCode().toUpperCase());
//
//		if (documentTypeMasterDTO.getName() != null) {
//			documentTypeMasterVO.setName(documentTypeMasterDTO.getName().toUpperCase());
//		}
//
//		if (documentTypeMasterDTO.getDes() != null) {
//			documentTypeMasterVO.setDescription(documentTypeMasterDTO.getDescription().toUpperCase());
//		}
//
//		if (documentTypeMasterDTO.getDocCode() != null) {
//			documentTypeMasterVO.setDocCode(documentTypeMasterDTO.getDocCode().toUpperCase());
//		}
//
//		documentTypeMasterVO.setOrgId(documentTypeMasterDTO.getOrgId());
//		documentTypeMasterVO.setActive(documentTypeMasterDTO.isActive());
//		documentTypeMasterVO.setCancelRemarks(documentTypeMasterDTO.getCancelRemarks());
//
//		if (documentTypeMasterDTO.getBranch() != null && documentTypeMasterDTO.getBranch() != 0) {
//
//			BranchVO branch = branchRepo.findById(documentTypeMasterDTO.getBranch())
//					.orElseThrow(() -> new ApplicationException("Branch Not Found"));
//
//			documentTypeMasterVO.setBranch(branch);
//		}
//	}

	// Document Type
	@Override
	public Map<String, Object> createUpdateDocumentTypeMaster(DocumentTypeMasterDTO documentTypeMasterDTO)
			throws ApplicationException {
		DocumentTypeMasterVO documentTypeMasterVO = new DocumentTypeMasterVO();
		String message;

		if (ObjectUtils.isEmpty(documentTypeMasterDTO.getId())) {

			if (documentTypeMasterRepo.existsByOrgIdAndScreenCode(documentTypeMasterDTO.getOrgId(),
					documentTypeMasterDTO.getScreenCode())) {
				throw new ApplicationException("ScreenCode already exist ");
			}

			if (documentTypeMasterRepo.existsByOrgIdAndDocCode(documentTypeMasterDTO.getOrgId(),
					documentTypeMasterDTO.getDocCode())) {
				throw new ApplicationException("Doc Code already exist ");
			}

			documentTypeMasterVO.setDocCode(documentTypeMasterDTO.getDocCode());
			documentTypeMasterVO.setScreenCode(documentTypeMasterDTO.getScreenCode());
			documentTypeMasterVO.setCreatedBy(documentTypeMasterDTO.getCreatedBy());
			documentTypeMasterVO.setUpdatedBy(documentTypeMasterDTO.getCreatedBy());
			mapDocumentTypeMasterDTOToVO(documentTypeMasterDTO, documentTypeMasterVO);
			message = "Document Type Master Created successfully";

		} else {
			documentTypeMasterVO = documentTypeMasterRepo.findById(documentTypeMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException(
							"Document Type Master not found for Id: " + documentTypeMasterDTO.getId()));

			if (!documentTypeMasterVO.getScreenCode().equalsIgnoreCase(documentTypeMasterDTO.getScreenCode())) {
				if (documentTypeMasterRepo.existsByOrgIdAndScreenCode(documentTypeMasterDTO.getOrgId(),
						documentTypeMasterDTO.getScreenCode())) {
					throw new ApplicationException("ScreenCode already exist ");
				}
				documentTypeMasterVO.setScreenCode(documentTypeMasterDTO.getScreenCode());
			}

			// Check DocCode uniqueness if changed
			if (!documentTypeMasterVO.getDocCode().equalsIgnoreCase(documentTypeMasterDTO.getDocCode())) {
				if (documentTypeMasterRepo.existsByOrgIdAndDocCode(documentTypeMasterDTO.getOrgId(),
						documentTypeMasterDTO.getDocCode())) {
					throw new ApplicationException("Doc Code already exist ");
				}
				documentTypeMasterVO.setDocCode(documentTypeMasterDTO.getDocCode());
			}

			documentTypeMasterVO.setUpdatedBy(documentTypeMasterDTO.getCreatedBy());
			// Update the remaining fields from DTO to VO
			mapDocumentTypeMasterDTOToVO(documentTypeMasterDTO, documentTypeMasterVO);
			message = "Document Type Master Updated successfully";
		}

		documentTypeMasterRepo.save(documentTypeMasterVO);

		Map<String, Object> response = new HashMap<>();
		response.put("documentTypeMasterVO", documentTypeMasterVO);
		response.put("message", message);
		return response;
	}

	private void mapDocumentTypeMasterDTOToVO(DocumentTypeMasterDTO documentTypeMasterDTO,
			DocumentTypeMasterVO documentTypeMasterVO) {
		documentTypeMasterVO.setDescription(documentTypeMasterDTO.getDescription());
		documentTypeMasterVO.setOrgId(documentTypeMasterDTO.getOrgId());
		documentTypeMasterVO.setScreenName(documentTypeMasterDTO.getScreenName());

		// Add any additional fields mapping here
	}

	@Override
	public DocumentTypeMasterVO getDocumentTypeMasterById(Long id) throws ApplicationException {
		if (ObjectUtils.isEmpty(id)) {
			throw new ApplicationException("Invalid DocumentTypeMaster Id");
		}
		DocumentTypeMasterVO documentTypeMasterVO = documentTypeMasterRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Document Type Master not found for Id: " + id));

		return documentTypeMasterVO;
	}

	@Override
	public List<DocumentTypeMasterVO> getAllDocumentTypeMasterByOrgId(Long orgId) {
		return documentTypeMasterRepo.findAllByOrgId(orgId);
	}

	@Override
	@Transactional
	public Map<String, Object> createUpdateBankMaster(@Valid TSBankDTO tSBankDTO) throws ApplicationException {

		TSBankVO tSBankVO = new TSBankVO();
		String message;

		if (ObjectUtils.isNotEmpty(tSBankDTO.getId())) {

			tSBankVO = tSBankRepo.findById(tSBankDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Bank Rate Master Details"));

//								          if (!tSBankVO.getbank()
//								                  .equalsIgnoreCase(tSBankDTO.getBank())) {
			//
//								              if (tSBankRepo.existsByBankAndOrgId(
//								            		  tSBankDTO.getBank(),
//								            		  tSBankDTO.getOrgId())) {
			//
//								                  throw new ApplicationException(
//								                          "The Bank  Master : " + tSBankDTO.getBank()
//								                                  + " already exists in this Organization.");
//								              }
//								          }

			createUpdateTSBankVOByTSBankDTO(tSBankDTO, tSBankDTO);

			tSBankVO.setUpdatedBy(tSBankDTO.getCreatedBy());

			message = "Bank master Updated Successfully";

		} else {

			if (tSBankRepo.existsByBankAndOrgId(tSBankDTO.getBank(), tSBankDTO.getOrgId())) {

				throw new ApplicationException(
						"The Bank  Master : " + tSBankDTO.getBank() + " already exists in this Organization.");
			}

			createUpdateTSBankVOByTSBankDTO(tSBankDTO, tSBankDTO);

			tSBankVO.setCreatedBy(tSBankDTO.getCreatedBy());
			tSBankVO.setUpdatedBy(tSBankDTO.getCreatedBy());
			tSBankVO.setBeneficiary(tSBankDTO.getBeneficiary());
			tSBankVO.setBank(tSBankDTO.getBank());
			tSBankVO.setAcno(tSBankDTO.getAcno());
			tSBankVO.setIfscCode(tSBankDTO.getIfscCode());
			tSBankVO.setBranch(tSBankDTO.getBranch());
			tSBankVO.setCancelRemarks(tSBankDTO.getCancelRemarks());
			tSBankVO.setActive(tSBankDTO.isActive());
			tSBankVO.setOrgId(tSBankDTO.getOrgId());

			message = "Bank Master Created Successfully";
		}

		tSBankRepo.save(tSBankVO);

		Map<String, Object> response = new HashMap<>();
		response.put("tSBankVO", tSBankVO);
		response.put("message", message);

		return response;
	}

	private void createUpdateTSBankVOByTSBankDTO(@Valid TSBankDTO tSBankDTO, @Valid TSBankDTO tSBankDTO2)
			throws ApplicationException {

		tSBankDTO2.setBank(tSBankDTO.getBank().toUpperCase());
		tSBankDTO2.setBeneficiary(tSBankDTO.getBeneficiary());
		tSBankDTO2.setOrgId(tSBankDTO.getOrgId());
		tSBankDTO2.setAcno(tSBankDTO.getAcno());
		tSBankDTO2.setBranch(tSBankDTO.getBranch());
		tSBankDTO2.setIfscCode(tSBankDTO.getIfscCode());
		tSBankDTO2.setCreatedBy(tSBankDTO.getCreatedBy());
		tSBankDTO2.setCancelRemarks(tSBankDTO.getCancelRemarks());
		tSBankDTO2.setActive(tSBankDTO.isActive());

	}

	@Override
	public TSBankVO getBankMasterById(Long id) throws ApplicationException {

		return tSBankRepo.findById(id).orElseThrow(() -> new ApplicationException("Invalid Bank  Master Details"));
	}

	@Override
	public List<TSBankVO> getBankMasterByOrgId(Long orgId) throws ApplicationException {

		List<TSBankVO> tSBankVO = tSBankRepo.getBankMasterByOrgId(orgId);

		if (tSBankVO.isEmpty()) {
			throw new ApplicationException("No Bank Master Details Found");
		}

		return tSBankVO;
	}

	// TAX Definition
	@Override
	@Transactional
	public Map<String, Object> updateCreateTaxDefinition(@Valid TaxDefinitionDTO dto) throws ApplicationException {

		TaxDefinitionVO taxDefinitionVO = new TaxDefinitionVO();
		String message;

		if (ObjectUtils.isNotEmpty(dto.getId()) && dto.getId() != 0) {

			taxDefinitionVO = taxDefinitionRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Tax Definition"));

			taxDefinitionVO.setUpdatedBy(dto.getCreatedBy());

			if (!taxDefinitionVO.getTaxNo().equals(dto.getTaxNo())) {

				if (taxDefinitionRepo.existsByTaxNoAndOrgId(dto.getTaxNo(), dto.getOrgId())) {

					throw new ApplicationException("Tax No already exists.");
				}
			}

			createUpdateTaxDefinitionVO(dto, taxDefinitionVO);

			message = "Tax Definition Updated Successfully";

		} else {

			if (taxDefinitionRepo.existsByTaxNoAndOrgId(dto.getTaxNo(), dto.getOrgId())) {

				throw new ApplicationException("Tax No already exists.");
			}

			createUpdateTaxDefinitionVO(dto, taxDefinitionVO);

			message = "Tax Definition Created Successfully";
		}

		TaxDefinitionVO savedVO = taxDefinitionRepo.save(taxDefinitionVO);

		// Convert Entity to Response DTO
		TaxDefinitionMasterResponseDTO responseDTO = convertToResponseTaxDefination(savedVO);

		Map<String, Object> map = new HashMap<>();
		map.put("taxDefinitionVO", responseDTO);
		map.put("message", message);

		return map;
	}

	private void createUpdateTaxDefinitionVO(TaxDefinitionDTO dto, TaxDefinitionVO taxDefinitionVO) {

		if (dto.getBranch() != null) {

			BranchVO lov = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new RuntimeException("Branch Not Found"));

			taxDefinitionVO.setBranch(lov);
		}
		// Parent Mapping
		if (dto.getModule() != null) {

			ListOfValuesDetailsVO lov = listOfValuesDetailsRepo.findById(dto.getModule())
					.orElseThrow(() -> new RuntimeException("Module Not Found"));

			taxDefinitionVO.setModule(lov);
		}

		taxDefinitionVO.setTaxNo(dto.getTaxNo());
		taxDefinitionVO.setTaxDescription(dto.getTaxDescription());
		taxDefinitionVO.setDocDate(dto.getDocDate());
		taxDefinitionVO.setEffectiveDate(dto.getEffectiveDate());
		taxDefinitionVO.setFillCopyOF(dto.getFillCopyOF());
		taxDefinitionVO.setPrintName(dto.getPrintName());
		taxDefinitionVO.setActive(dto.isActive());
		taxDefinitionVO.setCancelRemarks(dto.getCancelRemarks());
		taxDefinitionVO.setOrgId(dto.getOrgId());

		// Remove old details during update
		if (taxDefinitionVO.getId() != null) {

			List<TaxDefinitionDetailsVO> oldDetails = taxDefinitionDetailsRepo.findByTaxDefinitionVO(taxDefinitionVO);

			taxDefinitionDetailsRepo.deleteAll(oldDetails);
		}

		// New Details
		List<TaxDefinitionDetailsVO> detailsList = new ArrayList<>();

		if (dto.getDetails() != null && !dto.getDetails().isEmpty()) {

			for (TaxDefinitionDetailsDTO detailDTO : dto.getDetails()) {

				TaxDefinitionDetailsVO detailVO = new TaxDefinitionDetailsVO();

				if (detailDTO.getTaxType() != null) {

					ListOfValuesDetailsVO detailLov = listOfValuesDetailsRepo.findById(detailDTO.getTaxType())
							.orElseThrow(() -> new RuntimeException("List Of Value Not Found"));

					detailVO.setTaxType(detailLov);
				}
				if (detailDTO.getTaxName() != null) {
					ListOfValuesDetailsVO detailLov = listOfValuesDetailsRepo.findById(detailDTO.getTaxName())
							.orElseThrow(() -> new RuntimeException("List Of Value Not Found"));

					detailVO.setTaxName(detailLov);
				}

				detailVO.setAddLess(detailDTO.getAddLess());
				detailVO.setTaxPercent(detailDTO.getTaxPercent());
				detailVO.setTaxId(detailDTO.getTaxId());
				detailVO.setFormula(detailDTO.getFormula());
				detailVO.setPostToFinance(detailDTO.getPostToFinance());
				detailVO.setDbCr(detailDTO.getDbCr());
				detailVO.setGlAccountName(detailDTO.getGlAccountName());
				detailVO.setPrint(detailDTO.getPrint());
				detailVO.setTaxPost(detailDTO.getTaxPost());

				// Parent Mapping
				detailVO.setTaxDefinitionVO(taxDefinitionVO);

				detailsList.add(detailVO);
			}
		}

		taxDefinitionVO.setTaxDefinitionDetailsVO(detailsList);
	}

	private TaxDefinitionMasterResponseDTO convertToResponseTaxDefination(TaxDefinitionVO vo) {

		TaxDefinitionMasterResponseDTO dto = new TaxDefinitionMasterResponseDTO();

		dto.setId(vo.getId());

		if (vo.getModule() != null) {

			dto.setModule(new ListOfVlauesDetailsResponseDTO(vo.getModule().getId(), vo.getModule().getValueCode(),
					vo.getModule().getValueDescription()));
		}

		if (vo.getBranch() != null) {

			dto.setBranch(new BranchResponseDTO(vo.getBranch().getId(), vo.getBranch().getBranchCode(),
					vo.getBranch().getBranchName()));
		}

		dto.setTaxNo(vo.getTaxNo());
		dto.setTaxDescription(vo.getTaxDescription());
		dto.setDocDate(vo.getDocDate());
		dto.setEffectiveDate(vo.getEffectiveDate());
		dto.setFillCopyOF(vo.getFillCopyOF());
		dto.setPrintName(vo.getPrintName());
		dto.setOrgId(vo.getOrgId());
		dto.setCreatedBy(vo.getCreatedBy());
		dto.setUpdatedBy(vo.getUpdatedBy());

		dto.setCancelRemarks(vo.getCancelRemarks());

		List<TaxDefinitionDetailsResponseDTO> detailResponses = new ArrayList<>();

		if (vo.getTaxDefinitionDetailsVO() != null) {

			for (TaxDefinitionDetailsVO detail : vo.getTaxDefinitionDetailsVO()) {

				TaxDefinitionDetailsResponseDTO detailDTO = new TaxDefinitionDetailsResponseDTO();

				if (detail.getTaxType() != null) {

					detailDTO.setTaxType(new ListOfVlauesDetailsResponseDTO(detail.getTaxType().getId(),
							detail.getTaxType().getValueCode(), detail.getTaxType().getValueDescription()));
				}

				if (detail.getTaxName() != null) {

					detailDTO.setTaxName(new ListOfVlauesDetailsResponseDTO(detail.getTaxName().getId(),
							detail.getTaxName().getValueCode(), detail.getTaxName().getValueDescription()));
				}

				detailDTO.setAddLess(detail.getAddLess());
				detailDTO.setTaxPercent(detail.getTaxPercent());
				detailDTO.setTaxId(detail.getTaxId());
				detailDTO.setFormula(detail.getFormula());
				detailDTO.setPostToFinance(detail.getPostToFinance());
				detailDTO.setDbCr(detail.getDbCr());
				detailDTO.setGlAccountName(detail.getGlAccountName());
				detailDTO.setPrint(detail.getPrint());
				detailDTO.setTaxPost(detail.getTaxPost());

				detailResponses.add(detailDTO);
			}
		}

		dto.setDetails(detailResponses);

		return dto;
	}

	@Override
	public TaxDefinitionMasterResponseDTO getTaxDefinitionById(Long id) throws ApplicationException {

		TaxDefinitionVO vo = taxDefinitionRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Tax Definition Not Found"));

		return convertToResponseTaxDefination(vo);
	}

	@Override
	public List<TaxDefinitionMasterResponseDTO> getTaxDefinitionByOrgId(Long orgId, Long branch)
			throws ApplicationException {

		List<TaxDefinitionVO> list = taxDefinitionRepo.getTaxDefinitionByOrgId(orgId, branch);

		if (list.isEmpty()) {
			throw new ApplicationException("No Tax Definition Found");
		}

		return list.stream().map(this::convertToResponseTaxDefination).collect(Collectors.toList());
	}

	// Holliday Master

	@Override
	@Transactional
	public Map<String, Object> updateCreateHolidayMaster(List<HolidayMasterDTO> dtoList) throws ApplicationException {

		List<HolidayMasterVO> holidayMasterVOList = new ArrayList<>();
		String message = "";

		for (HolidayMasterDTO dto : dtoList) {

			HolidayMasterVO holidayMasterVO = new HolidayMasterVO();

			if (ObjectUtils.isNotEmpty(dto.getId())) {

				holidayMasterVO = holidayMasterRepo.findById(dto.getId())
						.orElseThrow(() -> new ApplicationException("Holiday Master Not Found"));

				holidayMasterVO.setUpdatedBy(dto.getCreatedBy());

				createUpdateholidayMasterVO(dto, holidayMasterVO);

				message = "Holiday Master Updated Successfully";

			} else {

				holidayMasterVO.setCreatedBy(dto.getCreatedBy());
				holidayMasterVO.setUpdatedBy(dto.getCreatedBy());

				createUpdateholidayMasterVO(dto, holidayMasterVO);

				message = "Holiday Master Created Successfully";
			}

			holidayMasterVOList.add(holidayMasterVO);
		}

		// Save all records in one operation
		holidayMasterVOList = holidayMasterRepo.saveAll(holidayMasterVOList);

		Map<String, Object> response = new HashMap<>();

		response.put("message", message);
		response.put("holidayMasterVO", holidayMasterVOList);

		return response;
	}

	private void createUpdateholidayMasterVO(HolidayMasterDTO dto, HolidayMasterVO holidayMasterVO)
			throws ApplicationException {

		holidayMasterVO.setOrgId(dto.getOrgId());
		holidayMasterVO.setActive(dto.getActive());
		holidayMasterVO.setCancelRemarks(dto.getCancelRemarks());
		holidayMasterVO.setHolidayDate(dto.getHolidayDate());
		holidayMasterVO.setDay(dto.getDay());
		holidayMasterVO.setHolidayType(dto.getHolidayType());
		holidayMasterVO.setRemarks(dto.getRemarks());
		holidayMasterVO.setCompensatory(dto.getCompensatory());
		holidayMasterVO.setCompensatoryDate(dto.getCompensatoryDate());

		if (dto.getBranch() != null && dto.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			holidayMasterVO.setBranch(branch);
		}
	}

	@Override
	public HolidayMasterVO getHolidayMasterById(Long id) {

		return holidayMasterRepo.getHolidayMasterById(id);

	}

	@Override
	public List<HolidayMasterVO> getHolidayMasterByOrgId(Long orgId, Long branch) {

		return holidayMasterRepo.getHolidayMasterByOrgId(orgId, branch);
	}

	// Mapping Party to Account

	@Override
	@Transactional
	public Map<String, Object> updateCreateMappingOfPartyToAcc(@Valid MappingOfPartyToAccDTO dto)
			throws ApplicationException {

		MappingOfPartyToAccVO mappingOfPartyToAccVO = new MappingOfPartyToAccVO();
		String message;

		if (ObjectUtils.isNotEmpty(dto.getId())) {

			mappingOfPartyToAccVO = mappingPartyToAccRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("Mapping  Not Found"));

			mappingOfPartyToAccVO.setUpdatedBy(dto.getCreatedBy());

			createUpdatemappingOfPartyToAccVO(dto, mappingOfPartyToAccVO);

			message = "Mapping  Updated Successfully";

		} else {

			mappingOfPartyToAccVO.setCreatedBy(dto.getCreatedBy());
			mappingOfPartyToAccVO.setUpdatedBy(dto.getCreatedBy());

			createUpdatemappingOfPartyToAccVO(dto, mappingOfPartyToAccVO);

			message = "Mapping Created Successfully";
		}

		mappingOfPartyToAccVO = mappingPartyToAccRepo.save(mappingOfPartyToAccVO);

		Map<String, Object> response = new HashMap<>();
		MappingOfPartyToAccResponseDTO responseDTO = convertToResponse(mappingOfPartyToAccVO);

		response.put("message", message);
		response.put("mappingOfPartyToAccVO", responseDTO);

		return response;
	}

	private void createUpdatemappingOfPartyToAccVO(MappingOfPartyToAccDTO dto,
			MappingOfPartyToAccVO mappingOfPartyToAccVO) throws ApplicationException {

		mappingOfPartyToAccVO.setAsOnDate(dto.getAsOnDate());
		mappingOfPartyToAccVO.setOrgId(dto.getOrgId());
		mappingOfPartyToAccVO.setActive(dto.isActive());
		mappingOfPartyToAccVO.setCancelRemarks(dto.getCancelRemarks());

		if (dto.getBranch() != null && dto.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(dto.getBranch())
					.orElseThrow(() -> new ApplicationException("Branch Not Found"));

			mappingOfPartyToAccVO.setBranch(branch);
		}
		if (dto.getCategory() != null && dto.getCategory() != 0) {

			ListOfValuesDetailsVO category = listOfValuesDetailsRepo.findById(dto.getCategory())
					.orElseThrow(() -> new ApplicationException("Category Not Found"));

			mappingOfPartyToAccVO.setCategory(category);
		}

		if (dto.getId() != null) {

			List<MappingDetailsVO> oldDetails = mappingDetailsRepo.findByMappingOfPartyToAccVO(mappingOfPartyToAccVO);

			mappingDetailsRepo.deleteAll(oldDetails);
		}

		List<MappingDetailsVO> detailList = new ArrayList<>();

		for (MappingDetailsDTO detailDTO : dto.getDetails()) {

			MappingDetailsVO detailVO = new MappingDetailsVO();

			if (detailDTO.getPartyId() != null) {

				CustomerVO detailLov = customerRepo.findById(detailDTO.getPartyId())
						.orElseThrow(() -> new RuntimeException("Party details Not Found"));

				detailVO.setCustomer(detailLov);
			}
			detailVO.setAccountName(detailDTO.getAccountName());

			detailVO.setMappingOfPartyToAccVO(mappingOfPartyToAccVO);

			detailList.add(detailVO);
		}

		mappingOfPartyToAccVO.setMappingDetailsVO(detailList);
	}

	private MappingOfPartyToAccResponseDTO convertToResponse(MappingOfPartyToAccVO vo) {

		MappingOfPartyToAccResponseDTO dto = new MappingOfPartyToAccResponseDTO();

		dto.setId(vo.getId());
//		dto.setDocId(vo.getDocId());
//		dto.setDocDate(vo.getDocDate());
		dto.setAsOnDate(vo.getAsOnDate());
		dto.setOrgId(vo.getOrgId());
		dto.setCreatedBy(vo.getCreatedBy());
		dto.setUpdatedBy(vo.getUpdatedBy());
		dto.setCancelRemarks(vo.getCancelRemarks());
		dto.setActive(vo.getActive());

		if (vo.getBranch() != null) {
			dto.setBranch(new MappingBranchResponseDTO(vo.getBranch().getId(), vo.getBranch().getBranchCode(),
					vo.getBranch().getBranchName()));
		}

		if (vo.getCategory() != null) {
			dto.setCategory(new MappingCategoryResponseDTO(vo.getCategory().getId(), vo.getCategory().getValueCode(),
					vo.getCategory().getValueDescription()));
		}

		List<MappingDetailsResponseDTO> details = new ArrayList<>();

		if (vo.getMappingDetailsVO() != null) {

			for (MappingDetailsVO detailVO : vo.getMappingDetailsVO()) {

				MappingDetailsResponseDTO detailDTO = new MappingDetailsResponseDTO();

				detailDTO.setId(detailVO.getId());
				detailDTO.setAccountName(detailVO.getAccountName());

				if (detailVO.getCustomer() != null) {

					PartyResponseDTO partyDTO = new PartyResponseDTO();

					partyDTO.setId(detailVO.getCustomer().getId());
					partyDTO.setPartyName(detailVO.getCustomer().getCustomerName());

					detailDTO.setParty(partyDTO);
				}

				details.add(detailDTO);
			}
		}

		dto.setDetails(details);

		return dto;
	}

	@Override
	public MappingOfPartyToAccResponseDTO getMappingOfPartyToAccById(Long id) {

		MappingOfPartyToAccVO mappingVO = mappingPartyToAccRepo.getMappingOfPartyToAccById(id);

		if (mappingVO == null) {
			throw new RuntimeException("Mapping Of Party To Account Not Found");
		}

		return convertToResponse(mappingVO);
	}

	@Override
	public List<MappingOfPartyToAccResponseDTO> getMappingOfPartyToAccByOrgId(Long orgId, Long branch) {

		List<MappingOfPartyToAccVO> mappingList = mappingPartyToAccRepo.getMappingOfPartyToAccByOrgId(orgId, branch);

		List<MappingOfPartyToAccResponseDTO> responseList = new ArrayList<>();

		for (MappingOfPartyToAccVO mappingVO : mappingList) {
			responseList.add(convertToResponse(mappingVO));
		}

		return responseList;
	}

	// dropdown api for category

//											@Override
//											public Map<String, Object> getCustomerCategory(Long orgId)
//											        throws ApplicationException {
	//
//											    Map<String, Object> response = new HashMap<>();
	//
//											    List<ListOfValuesVO> customerCategory =
//											            listOfValuesRepo.getCustomerCategory(orgId);
	//
//											    if (customerCategory.isEmpty()) {
//											        throw new ApplicationException("No Customer Category Found");
//											    }
	//
//											    response.put("customerCategory", customerCategory);
	//
//											    return response;
//											}

	@Override
	public Map<String, Object> getCustomerCategory(Long orgId) throws ApplicationException {

		List<Object[]> customerCategory = listOfValuesRepo.getCustomerCategory(orgId);

		if (customerCategory.isEmpty()) {
			throw new ApplicationException("No Customer Category Found");
		}

		return getCustomerCategoryResponse(customerCategory);
	}

	private Map<String, Object> getCustomerCategoryResponse(List<Object[]> customerCategory) {

		Map<String, Object> response = new HashMap<>();

		List<Map<String, Object>> categoryList = new ArrayList<>();

		for (Object[] category : customerCategory) {

			Map<String, Object> map = new HashMap<>();
			map.put("id", category[0]);
			map.put("listCode", category[1]);
			map.put("listDescription", category[2]);

			categoryList.add(map);
		}

		response.put("customerCategory", categoryList);

		return response;
	}

	// Dropdown for Party Id
	@Override
	public Map<String, Object> getParty(Long category, Long orgId, Long branch)
	        throws ApplicationException {

	    Map<String, Object> response = new HashMap<>();

	    Set<Object[]> result =
	            customerRepo.getParty(category, orgId, branch);

	    if (result.isEmpty()) {
	        throw new ApplicationException("No Party Found");
	    }

	    List<Map<String, Object>> partyList =
	            getPartyDetails(result);

	    response.put("partyList", partyList);

	    return response;
	}

	private List<Map<String, Object>> getPartyDetails(Set<Object[]> result) {

	    List<Map<String, Object>> details = new ArrayList<>();

	    for (Object[] fs : result) {

	        Map<String, Object> part = new HashMap<>();

	        part.put("partyId",
	                fs[0] != null
	                        ? Long.valueOf(fs[0].toString())
	                        : null);

	        part.put("customerCode",
	                fs[1] != null
	                        ? fs[1].toString()
	                        : "");

	        part.put("partyName",
	                fs[2] != null
	                        ? fs[2].toString()
	                        : "");

	        details.add(part);
	    }

	    return details;
	}
	


	// Daily Exchange rate
	@Override
	@Transactional
	public Map<String, Object> updateCreateDailyExRate(@Valid DailyExchangeRateDTO dailyExchangeRateDTO)
			throws ApplicationException {

		DailyExchangeRateVO dailyExchangeRateVO = new DailyExchangeRateVO();
		String message;

		if (ObjectUtils.isNotEmpty(dailyExchangeRateDTO.getId())) {

			dailyExchangeRateVO = dailyExchangeRateRepo.findById(dailyExchangeRateDTO.getId())
					.orElseThrow(() -> new ApplicationException("Invalid Daily Exchange Rate Master Details"));

			createUpdateDailyExchangeRateVOByDailyExchangeRateDTO(dailyExchangeRateDTO, dailyExchangeRateVO);

			dailyExchangeRateVO.setUpdatedBy(dailyExchangeRateDTO.getCreatedBy());

			message = "Daily Exchange Rate Master Updated Successfully";

		} else {

			createUpdateDailyExchangeRateVOByDailyExchangeRateDTO(dailyExchangeRateDTO, dailyExchangeRateVO);

			if (dailyExchangeRateDTO.getCurrency() != null && dailyExchangeRateDTO.getCurrency() != 0) {

				CurrencyVO currency = currencyRepo.findById(dailyExchangeRateDTO.getCurrency())
						.orElseThrow(() -> new ApplicationException("currency Not Found"));

				dailyExchangeRateVO.setCurrency(currency);
			}
			dailyExchangeRateVO.setCreatedBy(dailyExchangeRateDTO.getCreatedBy());
			dailyExchangeRateVO.setUpdatedBy(dailyExchangeRateDTO.getCreatedBy());
			dailyExchangeRateVO.setEffectiveFrom(dailyExchangeRateDTO.getEffectiveFrom());
			dailyExchangeRateVO.setBuyingExRate(dailyExchangeRateDTO.getBuyingExRate());
			dailyExchangeRateVO.setSellingExRate(dailyExchangeRateDTO.getSellingExRate());
			dailyExchangeRateVO.setMonth(dailyExchangeRateDTO.getMonth());
			dailyExchangeRateVO.setYear(dailyExchangeRateDTO.getYear());
			dailyExchangeRateVO.setActive(dailyExchangeRateDTO.isActive());
			dailyExchangeRateVO.setCancelRemarks(dailyExchangeRateDTO.getCancelRemarks());
			if (dailyExchangeRateDTO.getBranch() != null && dailyExchangeRateDTO.getBranch() != 0) {

				BranchVO branch = branchRepo.findById(dailyExchangeRateDTO.getBranch())
						.orElseThrow(() -> new ApplicationException("branch Not Found"));

				dailyExchangeRateVO.setBranch(branch);
			}

			message = "Daily Exchange Rate Master Created Successfully";
		}
		dailyExchangeRateRepo.save(dailyExchangeRateVO);

		Map<String, Object> response = new HashMap<>();
		response.put("dailyExchangeRateVO", dailyExchangeRateVO);
		response.put("message", message);

		return response;

	}

	private void createUpdateDailyExchangeRateVOByDailyExchangeRateDTO(@Valid DailyExchangeRateDTO dailyExchangeRateDTO,
			DailyExchangeRateVO dailyExchangeRateVO) throws ApplicationException {

		if (dailyExchangeRateDTO.getCurrency() != null && dailyExchangeRateDTO.getCurrency() != 0) {

			CurrencyVO currency = currencyRepo.findById(dailyExchangeRateDTO.getCurrency())
					.orElseThrow(() -> new ApplicationException("currency Not Found"));

			dailyExchangeRateVO.setCurrency(currency);
		}
		dailyExchangeRateVO.setEffectiveFrom(dailyExchangeRateDTO.getEffectiveFrom());
		dailyExchangeRateVO.setBuyingExRate(dailyExchangeRateDTO.getBuyingExRate());
		dailyExchangeRateVO.setOrgId(dailyExchangeRateDTO.getOrgId());
		dailyExchangeRateVO.setSellingExRate(dailyExchangeRateDTO.getSellingExRate());
		dailyExchangeRateVO.setActive(dailyExchangeRateDTO.isActive());
		dailyExchangeRateVO.setCancelRemarks(dailyExchangeRateDTO.getCancelRemarks());
		dailyExchangeRateVO.setMonth(dailyExchangeRateDTO.getMonth());
		dailyExchangeRateVO.setYear(dailyExchangeRateDTO.getYear());
		dailyExchangeRateVO.setCreatedBy(dailyExchangeRateDTO.getCreatedBy());
		;
		if (dailyExchangeRateDTO.getBranch() != null && dailyExchangeRateDTO.getBranch() != 0) {

			BranchVO branch = branchRepo.findById(dailyExchangeRateDTO.getBranch())
					.orElseThrow(() -> new ApplicationException("branch Not Found"));

			dailyExchangeRateVO.setBranch(branch);
		}

	}

	@Override
	public DailyExchangeRateVO getDailyExRateById(Long id) throws ApplicationException {

		return dailyExchangeRateRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Invalid Daily Exchange Rate Master Details"));
	}

	@Override
	public List<DailyExchangeRateVO> getDailyExRateByOrgId(Long orgId, Long branch) throws ApplicationException {

		List<DailyExchangeRateVO> dailyExchangeRateVO = dailyExchangeRateRepo.findByOrgIdAndBranch(orgId, branch);

		if (dailyExchangeRateVO.isEmpty()) {
			throw new ApplicationException("No  Daily Exchange Master Details Found");
		}

		return dailyExchangeRateVO;
	}
	// dropdown for currency field

	@Override
	public Map<String, Object> getCurrency(Long orgId) throws ApplicationException {

		List<Object[]> currencyList = currencyRepo.getCurrency(orgId);

		if (currencyList.isEmpty()) {
			throw new ApplicationException("No Currency Found");
		}

		return getCurrencyResponse(currencyList);
	}

	private Map<String, Object> getCurrencyResponse(List<Object[]> currencyList) {

		Map<String, Object> response = new HashMap<>();

		List<Map<String, Object>> currencyDropdown = new ArrayList<>();

		for (Object[] row : currencyList) {

			Map<String, Object> map = new HashMap<>();
			map.put("id", row[0]);
			map.put("currency", row[1]);
			map.put("mainCurrencySymbol", row[2]);

			currencyDropdown.add(map);
		}

		response.put("currencyList", currencyDropdown);

		return response;
	}

	// documenttypemapping

//	@Override
//	@Transactional
//	public Map<String, Object> updateCreateDocumentTypeMapping(DocumentTypeMappingDTO documentTypeMappingDTO)
//			throws ApplicationException {
//
//		Map<String, Object> response = new HashMap<>();
//		String message = "";
//
//		DocumentTypeMappingVO masterVO;
//
//		BranchVO branchVO = branchRepo.findById(documentTypeMappingDTO.getBranch()).orElseThrow(
//				() -> new ApplicationException("Branch not found with id : " + documentTypeMappingDTO.getBranch()));
//
//		FinancialYearVO financialYearVO = financialYearRepo.findById(documentTypeMappingDTO.getFinancialYear())
//				.orElseThrow(() -> new ApplicationException(
//						"Financial Year not found with id : " + documentTypeMappingDTO.getFinancialYear()));
//
//		if (ObjectUtils.isNotEmpty(documentTypeMappingDTO.getId())) {
//
//			if (documentTypeMappingRepo.existsByBranch_IdAndFinancialYear_IdAndOrgId(documentTypeMappingDTO.getBranch(),
//					documentTypeMappingDTO.getFinancialYear(), documentTypeMappingDTO.getOrgId())) {
//
//				throw new ApplicationException("Document Type Mapping already exists.");
//			}
//
//			masterVO = new DocumentTypeMappingVO();
//
//			masterVO.setCreatedBy(documentTypeMappingDTO.getCreatedBy());
//
//			message = "Document Type Mapping Created Successfully";
//
//		} else {
//
//			masterVO = documentTypeMappingRepo.findById(documentTypeMappingDTO.getId())
//					.orElseThrow(() -> new ApplicationException("Document Type Mapping not found"));
//
//			masterVO.setUpdatedBy(documentTypeMappingDTO.getCreatedBy());
//
//			message = "Document Type Mapping Updated Successfully";
//		}
//
//		masterVO.setBranch(branchVO);
//		masterVO.setFinancialYear(financialYearVO);
//		masterVO.setOrgId(documentTypeMappingDTO.getOrgId());
//		masterVO.setActive(documentTypeMappingDTO.isActive());
//		masterVO.setCancelRemarks(documentTypeMappingDTO.getCancelRemarks());
//
//		List<DocumentTypeMappingDetailsVO> details = new ArrayList<>();
//
//		if (CollectionUtils.isNotEmpty(documentTypeMappingDTO.getDetails())) {
//
//			for (DocumentTypeMappingDetailsDTO dto : documentTypeMappingDTO.getDetails()) {
//
//				DocumentTypeMappingDetailsVO detailVO;
//
//				if (ObjectUtils.isEmpty(dto.getId()) || dto.getId() == 0) {
//
//					// Create new detail
//					detailVO = new DocumentTypeMappingDetailsVO();
//
//				} else {
//
//					// Update existing detail
//					detailVO = documentTypeMappingDetailsRepo.findById(dto.getId())
//							.orElseThrow(() -> new ApplicationException(
//									"Document Type Mapping Detail not found with id : " + dto.getId()));
//				}
//				detailVO.setScreenName(dto.getScreenName());
//				detailVO.setScreenCode(dto.getScreenCode());
//				detailVO.setDocCode(dto.getDocCode());
//				detailVO.setPrefix(dto.getPrefix());
//				detailVO.setActive(dto.isActive());
//
//				detailVO.setDocumentTypeMappingMasterVO(masterVO);
//				details.add(detailVO);
//			}
//		}
//
//		masterVO.setDetails(details);
//
//		documentTypeMappingRepo.save(masterVO);
//
//		response.put("message", message);
//		response.put("documentTypeMappingMasterVO", masterVO);
//
//		return response;
//	}

	@Override
	@Transactional
	public Map<String, Object> updateCreateDocumentTypeMapping(DocumentTypeMappingDTO dto) throws ApplicationException {

		Map<String, Object> response = new HashMap<>();
		String message;

		DocumentTypeMappingVO masterVO;

		if (ObjectUtils.isEmpty(dto.getId())) {

//			if (documentTypeMappingRepo.existsByBranch_IdAndFinancialYear_IdAndOrgId(dto.getBranch(),
//					dto.getFinancialYear(), dto.getOrgId())) {
//
//				throw new ApplicationException("Document Type Mapping already exists.");
//			}

			masterVO = new DocumentTypeMappingVO();
			masterVO.setCreatedBy(dto.getCreatedBy());
			masterVO.setUpdatedBy(dto.getCreatedBy());

			message = "Document Type Mapping Created Successfully";

		} else {

			masterVO = documentTypeMappingRepo.findById(dto.getId())
					.orElseThrow(() -> new ApplicationException("Document Type Mapping not found"));

			List<DocumentTypeMappingDetailsVO> oldDetails = documentTypeMappingDetailsRepo
					.findByDocumentTypeMappingMasterVO(masterVO);

			documentTypeMappingDetailsRepo.deleteAll(oldDetails);

			masterVO.setUpdatedBy(dto.getCreatedBy());

			message = "Document Type Mapping Updated Successfully";
		}

		createUpdateDocumentTypeMappingVO(dto, masterVO);

		documentTypeMappingRepo.save(masterVO);

		DocumentTypeMappingResponseDTO responseDTO = convertToResponse(masterVO);

		response.put("documentTypeMapping", responseDTO);
		response.put("message", message);

		return response;
	}

	private void createUpdateDocumentTypeMappingVO(DocumentTypeMappingDTO dto, DocumentTypeMappingVO masterVO)
			throws ApplicationException {

		BranchVO branchVO = branchRepo.findById(dto.getBranch())
				.orElseThrow(() -> new ApplicationException("Branch not found with id : " + dto.getBranch()));

		FinancialYearVO financialYearVO = financialYearRepo.findById(dto.getFinancialYear()).orElseThrow(
				() -> new ApplicationException("Financial Year not found with id : " + dto.getFinancialYear()));

		masterVO.setBranch(branchVO);
		masterVO.setFinancialYear(financialYearVO);
		masterVO.setOrgId(dto.getOrgId());
		masterVO.setActive(dto.isActive());
		masterVO.setCancelRemarks(dto.getCancelRemarks());
		masterVO.setDescription(dto.getDescription());
		masterVO.setBranchCode(dto.getBranchCode());
		masterVO.setFinYearIdentifier(dto.getFinYearIdentifier());

		List<DocumentTypeMappingDetailsVO> detailList = new ArrayList<>();

		if (CollectionUtils.isNotEmpty(dto.getDetails())) {

			for (DocumentTypeMappingDetailsDTO child : dto.getDetails()) {

				DocumentTypeMappingDetailsVO detailVO = new DocumentTypeMappingDetailsVO();

				detailVO.setScreenName(child.getScreenName());
				detailVO.setScreenCode(child.getScreenCode());
				detailVO.setDocCode(child.getDocCode());
				detailVO.setPrefix(child.getPrefix());

				detailVO.setBranch(child.getBranch());
				detailVO.setBranchCode(child.getBranchCode());
				detailVO.setFinYear(child.getFinYear());
				detailVO.setFinYearIdentifier(child.getFinYearIdentifier());
				detailVO.setConcatenation(child.getScreenCode() + child.getDocCode());
				detailVO.setOrgId(dto.getOrgId());

				detailVO.setDocumentTypeMappingMasterVO(masterVO);

				detailList.add(detailVO);
			}
		}

		masterVO.setDetails(detailList);
	}

	private DocumentTypeMappingResponseDTO convertToResponse(DocumentTypeMappingVO vo) {

		DocumentTypeMappingResponseDTO dto = new DocumentTypeMappingResponseDTO();

		dto.setId(vo.getId());
		dto.setOrgId(vo.getOrgId());
		dto.setCreatedBy(vo.getCreatedBy());
		dto.setUpdatedBy(vo.getUpdatedBy());
		dto.setCancelRemarks(vo.getCancelRemarks());
		dto.setActive(vo.getActive());
		dto.setDescription(vo.getDescription());

		// Branch
		if (vo.getBranch() != null) {

			dto.setBranch(new DocumentTypeMappingBranchResponseDTO(vo.getBranch().getId(),
					vo.getBranch().getBranchCode(), vo.getBranch().getBranchName()));
		}

		// Financial Year
		if (vo.getFinancialYear() != null) {

			dto.setFinancialYear(
					new FinancialYearResponseDTO(vo.getFinancialYear().getId(), vo.getFinancialYear().getFinYear(),
							vo.getFinancialYear().getStartDate(), vo.getFinancialYear().getEndDate()));
		}

		// Child Details
		List<DocumentTypeMappingDetailsResponseDTO> detailList = new ArrayList<>();

		if (vo.getDetails() != null) {

			for (DocumentTypeMappingDetailsVO detailVO : vo.getDetails()) {

				DocumentTypeMappingDetailsResponseDTO detailDTO = new DocumentTypeMappingDetailsResponseDTO();

				detailDTO.setId(detailVO.getId());
				detailDTO.setScreenName(detailVO.getScreenName());
				detailDTO.setScreenCode(detailVO.getScreenCode());
				detailDTO.setDocCode(detailVO.getDocCode());
				detailDTO.setPrefix(detailVO.getPrefix());
				detailDTO.setLastNo(detailVO.getLastNo());

				detailDTO.setBranch(detailVO.getBranch());
				detailDTO.setBranchCode(detailVO.getBranchCode());
				detailDTO.setFinYear(detailVO.getFinYear());
				detailDTO.setFinYearIdentifier(detailVO.getFinYearIdentifier());
				detailDTO.setConcatenation(detailVO.getConcatenation());
				detailDTO.setOrgId(dto.getOrgId());

				detailList.add(detailDTO);
			}
		}

		dto.setDocumentTypeMappingDetails(detailList);

		return dto;
	}

//	@Override
//	public DocumentTypeMappingVO getDocumentTypeMappingById(Long id) throws ApplicationException {
//
//		return documentTypeMappingRepo.findById(id)
//				.orElseThrow(() -> new ApplicationException("Document Type Mapping not found with id : " + id));
//	}
//
//	@Override
//	public List<DocumentTypeMappingVO> getDocumnentTypeMappingByOrgId(Long orgId, Long branch)
//			throws ApplicationException {
//		return documentTypeMappingRepo.findByOrgIdAndBranch(orgId, branch);
//
//	}

	@Override
	public DocumentTypeMappingResponseDTO getDocumentTypeMappingById(Long id) throws ApplicationException {
		DocumentTypeMappingVO documentTypeMappingVO = documentTypeMappingRepo.findById(id)
				.orElseThrow(() -> new ApplicationException("Document Type Mapping not found with id : " + id));

		return convertToResponse(documentTypeMappingVO);
	}

	@Override
	public List<DocumentTypeMappingResponseDTO> getDocumentTypeMappingByOrgId(Long orgId, Long branch)
			throws ApplicationException {

		List<DocumentTypeMappingVO> documentTypeMappingList = documentTypeMappingRepo.findByOrgIdAndBranch(orgId,
				branch);

		if (documentTypeMappingList == null || documentTypeMappingList.isEmpty()) {
			throw new ApplicationException(
					"Document Type Mapping not found for OrgId: " + orgId + " and Branch: " + branch);
		}

		List<DocumentTypeMappingResponseDTO> responseList = new ArrayList<>();

		for (DocumentTypeMappingVO documentTypeMappingVO : documentTypeMappingList) {
			responseList.add(convertToResponse(documentTypeMappingVO));
		}

		return responseList;
	}

	// saleszonemaster

	@Override
	@Transactional
	public Map<String, Object> createUpdateSalesZoneMaster(SalesZoneMasterDTO salesZoneMasterDTO)
			throws ApplicationException {

		Map<String, Object> response = new HashMap<>();
		String message = "";

		SalesZoneMasterVO salesZoneMasterVO;

	
		if (ObjectUtils.isEmpty(salesZoneMasterDTO.getId())) {

			if (salesZoneMasterRepo.existsByOrgIdAndZoneId(salesZoneMasterDTO.getOrgId(),
					salesZoneMasterDTO.getZoneId())) {

				throw new ApplicationException("Sales Zone already exists.");
			}

			salesZoneMasterVO = new SalesZoneMasterVO();

			salesZoneMasterVO.setCreatedBy(salesZoneMasterDTO.getCreatedBy());

			message = "Sales Zone Created Successfully";

		} else {

			salesZoneMasterVO = salesZoneMasterRepo.findById(salesZoneMasterDTO.getId())
					.orElseThrow(() -> new ApplicationException("Sales Zone not found"));

			salesZoneMasterVO.setUpdatedBy(salesZoneMasterDTO.getCreatedBy());

			message = "Sales Zone Updated Successfully";
		}

		salesZoneMasterVO.setZoneId(salesZoneMasterDTO.getZoneId());
		salesZoneMasterVO.setZonedescription(salesZoneMasterDTO.getZonedescription());
		salesZoneMasterVO.setOrgId(salesZoneMasterDTO.getOrgId());
		salesZoneMasterVO.setActive(salesZoneMasterDTO.isActive());
		salesZoneMasterVO.setCancelRemarks(salesZoneMasterDTO.getCancelRemarks());
		salesZoneMasterVO.setScreenName("SALES ZONE");
		salesZoneMasterVO.setScreenCode("SZ");

		salesZoneMasterRepo.save(salesZoneMasterVO);

		response.put("message", message);
		response.put("salesZoneMasterVO", salesZoneMasterVO);

		return response;
	}

	@Override
	public Optional<SalesZoneMasterVO> getSalesZoneMasterById(Long id) {

		return salesZoneMasterRepo.findById(id);
	}

	@Override
	public List<SalesZoneMasterVO> getSalesZoneMasterByOrgId(Long orgId) {

		return salesZoneMasterRepo.findByOrgId(orgId);
	}

	@Override
	public List<Map<String, Object>> getPendingDocumentTypeMapping(
	        Long orgId, String branch, String branchCode,
	        String finYear, String finYearIdentifier) {

	    int finyear = Integer.parseInt(finYear);

	    FinancialYearVO financialYearVO =
	            financialYearRepo.findByOrgIdAndFinYear(orgId, finyear);

	    String finYearIden = financialYearVO.getFinYearId();

	    List<Object[]> pendingDocTypeDetails =
	            documentTypeMappingRepo.getPendingDoctypeMapping(
	                    orgId, branch, branchCode, finYear, finYearIden);

	    return getPendingDocType(pendingDocTypeDetails);
	}
	private List<Map<String, Object>> getPendingDocType(
	        List<Object[]> pendingDocTypeDetails) {

	    List<Map<String, Object>> doctypeMappingDetails = new ArrayList<>();

	    for (Object[] sup : pendingDocTypeDetails) {

	        Map<String, Object> doctype = new HashMap<>();

	        doctype.put("screenName", sup[0] != null ? sup[0].toString() : "");
	        doctype.put("screenCode", sup[1] != null ? sup[1].toString() : "");
	        doctype.put("docCode", sup[2] != null ? sup[2].toString() : "");
	        doctype.put("finYear", sup[3] != null ? sup[3].toString() : "");
	        doctype.put("branch", sup[4] != null ? sup[4].toString() : "");
	        doctype.put("branchCode", sup[5] != null ? sup[5].toString() : "");
	        doctype.put("finYearIdentifier", sup[6] != null ? sup[6].toString() : "");
	        doctype.put("prefixField", sup[7] != null ? sup[7].toString() : "");

	        doctypeMappingDetails.add(doctype);
	    }

	    return doctypeMappingDetails;
	}

	// Exchange Rate upload

	@Override
	public Map<String, Object> uploadExcelforExchangeRate(MultipartFile file) throws Exception {

		String methodName = "uploadExcelforExchangeRate()";

		LOGGER.debug(CommonConstant.STARTING_METHOD, methodName);

		Map<String, Object> responseObjectsMap = new HashMap<>();

		List<DailyExchangeRateVO> dailyExchangeRateList = new ArrayList<>();

		List<String> errorList = new ArrayList<>();

		try {

			if (file == null || file.isEmpty()) {
				throw new Exception("Please upload a valid Excel file");
			}

			String fileName = file.getOriginalFilename();

			if (fileName == null || !(fileName.endsWith(".xlsx") || fileName.endsWith(".xls"))) {

				throw new Exception("Only Excel files are allowed");
			}

			try (InputStream inputStream = file.getInputStream(); Workbook workbook = new XSSFWorkbook(inputStream)) {

				Sheet sheet = workbook.getSheetAt(0);

				Iterator<Row> rowIterator = sheet.iterator();

				// Skip header
				if (rowIterator.hasNext()) {
					rowIterator.next();
				}

				int rowNumber = 1;

				while (rowIterator.hasNext()) {

					Row row = rowIterator.next();

					rowNumber++;

					if (isEmptyRow(row)) {
						continue;
					}

					try {

						Long branchId = getLongValue(row.getCell(0));

						Long currencyId = getLongValue(row.getCell(1));

						LocalDate effectiveFrom = getDateValue(row.getCell(2));

						Double sellingExRate = getDoubleValue(row.getCell(3));

						Double buyingExRate = getDoubleValue(row.getCell(4));

						String month = getStringValue(row.getCell(5));

						Long year = getLongValue(row.getCell(6));

						Long orgId = getLongValue(row.getCell(7));

						String createdBy = getStringValue(row.getCell(8));

						boolean active = getBooleanValue(row.getCell(9));

						String financialYear = getStringValue(row.getCell(10));

						if (branchId == null) {
							throw new Exception("Branch is required");
						}

						if (currencyId == null) {
							throw new Exception("Currency is required");
						}

						if (effectiveFrom == null) {
							throw new Exception("Effective From is required");
						}

						if (sellingExRate == null) {
							throw new Exception("Selling Exchange Rate is required");
						}

						if (buyingExRate == null) {
							throw new Exception("Buying Exchange Rate is required");
						}

						BranchVO branch = branchRepo.findById(branchId)
								.orElseThrow(() -> new Exception("Branch not found : " + branchId));

						CurrencyVO currency = currencyRepo.findById(currencyId)
								.orElseThrow(() -> new Exception("Currency not found : " + currencyId));

						DailyExchangeRateVO vo = new DailyExchangeRateVO();

						vo.setBranch(branch);

						vo.setCurrency(currency);

						vo.setEffectiveFrom(effectiveFrom);

						vo.setSellingExRate(sellingExRate);

						vo.setBuyingExRate(buyingExRate);

						vo.setMonth(month);

						vo.setYear(year);

						vo.setOrgId(orgId);

						vo.setCreatedBy(createdBy);

						vo.setActive(active);

						vo.setCancel(false);

						vo.setScreenCode("DER");

						vo.setScreenName("dailyExchangeRate");

						dailyExchangeRateList.add(vo);

					} catch (Exception e) {

						errorList.add("Row " + rowNumber + " : " + e.getMessage());
					}
				}
			}

			if (!dailyExchangeRateList.isEmpty()) {

				dailyExchangeRateRepo.saveAll(dailyExchangeRateList);
			}

			responseObjectsMap.put("totalRows", dailyExchangeRateList.size() + errorList.size());

			responseObjectsMap.put("successRows", dailyExchangeRateList.size());

			responseObjectsMap.put("failedRows", errorList.size());

			responseObjectsMap.put("errors", errorList);

		} catch (Exception e) {

			LOGGER.error(UserConstants.ERROR_MSG_METHOD_NAME, methodName, e.getMessage());

			throw e;

		} finally {

			LOGGER.debug(CommonConstant.ENDING_METHOD, methodName);
		}

		return responseObjectsMap;
	}
	
	// ============================================================
	// GET STRING VALUE
	// ============================================================

	private String getStringValue(Cell cell) {

	    if (cell == null) {
	        return null;
	    }

	    if (cell.getCellType() == CellType.STRING) {

	        String value = cell.getStringCellValue();

	        if (value != null) {
	            value = value.trim();
	        }

	        return value;
	    }

	    if (cell.getCellType() == CellType.NUMERIC) {

	        double value = cell.getNumericCellValue();

	        // Avoid 1000000001.0
	        if (value == Math.floor(value)) {
	            return String.valueOf((long) value);
	        }

	        return String.valueOf(value);
	    }

	    if (cell.getCellType() == CellType.BOOLEAN) {

	        return String.valueOf(
	                cell.getBooleanCellValue());
	    }

	    if (cell.getCellType() == CellType.FORMULA) {

	        return cell.getStringCellValue();
	    }

	    return null;
	}


	// ============================================================
	// GET LONG VALUE
	// ============================================================

	private Long getLongValue(Cell cell) {

	    if (cell == null) {
	        return null;
	    }

	    if (cell.getCellType() == CellType.NUMERIC) {

	        return (long) cell.getNumericCellValue();
	    }

	    if (cell.getCellType() == CellType.STRING) {

	        String value =
	                cell.getStringCellValue().trim();

	        if (value.isEmpty()) {
	            return null;
	        }

	        return Long.parseLong(value);
	    }

	    if (cell.getCellType() == CellType.FORMULA) {

	        if (cell.getCachedFormulaResultType()
	                == CellType.NUMERIC) {

	            return (long) cell.getNumericCellValue();
	        }

	        if (cell.getCachedFormulaResultType()
	                == CellType.STRING) {

	            return Long.parseLong(
	                    cell.getStringCellValue().trim());
	        }
	    }

	    return null;
	}


	// ============================================================
	// GET DOUBLE VALUE
	// ============================================================

	private Double getDoubleValue(Cell cell) {

	    if (cell == null) {
	        return null;
	    }

	    if (cell.getCellType() == CellType.NUMERIC) {

	        return cell.getNumericCellValue();
	    }

	    if (cell.getCellType() == CellType.STRING) {

	        String value =
	                cell.getStringCellValue().trim();

	        if (value.isEmpty()) {
	            return null;
	        }

	        return Double.parseDouble(value);
	    }

	    if (cell.getCellType() == CellType.FORMULA) {

	        if (cell.getCachedFormulaResultType()
	                == CellType.NUMERIC) {

	            return cell.getNumericCellValue();
	        }
	    }

	    return null;
	}


	// ============================================================
	// GET DATE VALUE
	// ============================================================

	private LocalDate getDateValue(Cell cell) {

	    if (cell == null) {
	        return null;
	    }

	    /*
	     * Excel date cell
	     */
	    if (cell.getCellType() == CellType.NUMERIC
	            && DateUtil.isCellDateFormatted(cell)) {

	        return cell
	                .getLocalDateTimeCellValue()
	                .toLocalDate();
	    }

	    /*
	     * Excel date stored as string
	     *
	     * Supported:
	     * 29-08-2026
	     * 29/08/2026
	     * 2026-08-29
	     */

	    if (cell.getCellType() == CellType.STRING) {

	        String value =
	                cell.getStringCellValue().trim();

	        if (value.isEmpty()) {
	            return null;
	        }

	        DateTimeFormatter[] formatters = {

	                DateTimeFormatter.ofPattern("dd-MM-yyyy"),

	                DateTimeFormatter.ofPattern("dd/MM/yyyy"),

	                DateTimeFormatter.ofPattern("yyyy-MM-dd")
	        };

	        for (DateTimeFormatter formatter : formatters) {

	            try {

	                return LocalDate.parse(
	                        value,
	                        formatter);

	            } catch (Exception ignored) {
	            }
	        }

	        throw new IllegalArgumentException(
	                "Invalid date format: " + value);
	    }

	    return null;
	}


	// ============================================================
	// GET MONTH VALUE
	// ============================================================

	private Month getMonthValue(Cell cell) {

	    if (cell == null) {
	        return null;
	    }

	    /*
	     * Excel numeric month
	     *
	     * 1  = JANUARY
	     * 2  = FEBRUARY
	     * ...
	     * 12 = DECEMBER
	     */

	    if (cell.getCellType() == CellType.NUMERIC) {

	        int monthNumber =
	                (int) cell.getNumericCellValue();

	        if (monthNumber >= 1
	                && monthNumber <= 12) {

	            return Month.of(monthNumber);
	        }

	        throw new IllegalArgumentException(
	                "Invalid month number: "
	                        + monthNumber);
	    }

	    /*
	     * Excel string month
	     *
	     * JANUARY
	     * January
	     * january
	     * JAN
	     */

	    if (cell.getCellType() == CellType.STRING) {

	        String value =
	                cell.getStringCellValue()
	                        .trim()
	                        .toUpperCase();

	        if (value.isEmpty()) {
	            return null;
	        }

	        // Full month name
	        try {

	            return Month.valueOf(value);

	        } catch (Exception ignored) {
	        }

	        // Short month name
	        for (Month month : Month.values()) {

	            if (month.name()
	                    .substring(0, 3)
	                    .equals(value)) {

	                return month;
	            }
	        }

	        throw new IllegalArgumentException(
	                "Invalid month: " + value);
	    }

	    return null;
	}


	// ============================================================
	// GET YEAR VALUE
	// ============================================================

	private Year getYearValue(Cell cell) {

	    if (cell == null) {
	        return null;
	    }

	    if (cell.getCellType() == CellType.NUMERIC) {

	        int year =
	                (int) cell.getNumericCellValue();

	        return Year.of(year);
	    }

	    if (cell.getCellType() == CellType.STRING) {

	        String value =
	                cell.getStringCellValue().trim();

	        if (value.isEmpty()) {
	            return null;
	        }

	        return Year.of(
	                Integer.parseInt(value));
	    }

	    if (cell.getCellType() == CellType.FORMULA) {

	        if (cell.getCachedFormulaResultType()
	                == CellType.NUMERIC) {

	            return Year.of(
	                    (int) cell.getNumericCellValue());
	        }

	        if (cell.getCachedFormulaResultType()
	                == CellType.STRING) {

	            return Year.of(
	                    Integer.parseInt(
	                            cell.getStringCellValue()
	                                    .trim()));
	        }
	    }

	    return null;
	}


	// ============================================================
	// GET BOOLEAN VALUE
	// ============================================================

	private boolean getBooleanValue(Cell cell) {

	    if (cell == null) {
	        return false;
	    }

	    if (cell.getCellType() == CellType.BOOLEAN) {

	        return cell.getBooleanCellValue();
	    }

	    if (cell.getCellType() == CellType.STRING) {

	        String value =
	                cell.getStringCellValue()
	                        .trim()
	                        .toLowerCase();

	        if (value.equals("true")
	                || value.equals("yes")
	                || value.equals("y")
	                || value.equals("1")
	                || value.equals("active")) {

	            return true;
	        }

	        if (value.equals("false")
	                || value.equals("no")
	                || value.equals("n")
	                || value.equals("0")
	                || value.equals("inactive")
	                || value.equals("in-active")) {

	            return false;
	        }
	    }

	    if (cell.getCellType() == CellType.NUMERIC) {

	        return cell.getNumericCellValue() == 1;
	    }

	    if (cell.getCellType() == CellType.FORMULA) {

	        if (cell.getCachedFormulaResultType()
	                == CellType.BOOLEAN) {

	            return cell.getBooleanCellValue();
	        }

	        if (cell.getCachedFormulaResultType()
	                == CellType.NUMERIC) {

	            return cell.getNumericCellValue() == 1;
	        }

	        if (cell.getCachedFormulaResultType()
	                == CellType.STRING) {

	            String value =
	                    cell.getStringCellValue()
	                            .trim()
	                            .toLowerCase();

	            return value.equals("true")
	                    || value.equals("yes")
	                    || value.equals("active")
	                    || value.equals("1");
	        }
	    }

	    return false;
	}


	// ============================================================
	// CHECK EMPTY ROW
	// ============================================================

	private boolean isEmptyRow(Row row) {

	    if (row == null) {
	        return true;
	    }

	    for (int i = 0; i <= 10; i++) {

	        Cell cell = row.getCell(i);

	        if (cell == null) {
	            continue;
	        }

	        if (cell.getCellType()
	                == CellType.BLANK) {
	            continue;
	        }

	        String value = null;

	        try {
	            value = getStringValue(cell);
	        } catch (Exception e) {
	            return false;
	        }

	        if (value != null
	                && !value.trim().isEmpty()) {

	            return false;
	        }
	    }

	    return true;
	}
	
	
	
	// shift master

		@Override
		public List<ShiftVO> getShiftByOrgId(Long orgId) {
			List<ShiftVO> shiftVO = new ArrayList<>();
			if (ObjectUtils.isNotEmpty(orgId)) {
				LOGGER.info("Successfully Received Uom BY OrgId : {}", orgId);
				shiftVO = shiftrepo.getShiftByOrgId(orgId);
			}
			return shiftVO;
		}

		@Override
		public List<ShiftVO> getShiftById(Long id) {
			List<ShiftVO> shiftVO = new ArrayList<>();
			if (ObjectUtils.isNotEmpty(id)) {
				LOGGER.info("Successfully Received Shift BY Id : {}", id);
				shiftVO = shiftrepo.getShiftById(id);
			}
			return shiftVO;
		}

		@Override
		public Map<String, Object> updateCreateShift(ShiftDTO shiftdto) throws ApplicationException {
			String screenCode = "D";
			ShiftVO shiftVO = new ShiftVO();
			DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

			String message;
			if (ObjectUtils.isNotEmpty(shiftdto.getId())) {
				shiftVO = shiftrepo.findById(shiftdto.getId())
						.orElseThrow(() -> new ApplicationException("SHIFT not found"));

				if (!shiftVO.getShiftName().equalsIgnoreCase(shiftdto.getShiftName())) {
					if (shiftrepo.existsByShiftCodeAndOrgId(shiftdto.getShiftName(), shiftdto.getOrgId())) {
						String errorMessage = String.format("The ShiftName: %s  already exists This Organization.",
								shiftdto.getShiftName());
						throw new ApplicationException(errorMessage);
					}
				}

				List<ShiftDetailsVO> shiftDetailsVOs = shiftDetailsRepo.findByShiftVO(shiftVO);
				shiftDetailsRepo.deleteAll(shiftDetailsVOs);

				List<ShiftBreakTimingDetailsVO> ShiftBreakTimingDetailsVOs = shiftBreakTimingDetailsRepo
						.findByshiftVO(shiftVO);
				shiftBreakTimingDetailsRepo.deleteAll(ShiftBreakTimingDetailsVOs);

				shiftVO.setUpdatedBy(shiftdto.getCreatedBy());
				createUpdateShiftVOByShiftDTO(shiftdto, shiftVO);
				message = "Shift  Updated Successfully";
			} else {

				if (shiftrepo.existsByShiftNameAndOrgId(shiftdto.getShiftName(), shiftdto.getOrgId())) {
					String errorMessage = String.format("The Shift: %s  already exists This Organization.",
							shiftdto.getShiftName());
					throw new ApplicationException(errorMessage);
				}
				shiftVO.setCreatedBy(shiftdto.getCreatedBy());
				shiftVO.setUpdatedBy(shiftdto.getCreatedBy());
				createUpdateShiftVOByShiftDTO(shiftdto, shiftVO);
				message = "Shift Created Successfully";
			}

			shiftrepo.save(shiftVO);
			Map<String, Object> response = new HashMap<>();
			response.put("shiftVO", shiftVO);
			response.put("message", message);
			return response;
		}

		private void createUpdateShiftVOByShiftDTO(@Valid ShiftDTO shiftDTO, ShiftVO shiftVO) throws ApplicationException {

			if (shiftDTO.getFromHour() != null) {
				shiftVO.setFromHour(shiftDTO.getFromHour().toLocalTime());
			}
			if (shiftDTO.getToHour() != null) {
				shiftVO.setToHour(shiftDTO.getToHour().toLocalTime());
			}

			shiftVO.setTiming(shiftDTO.getTiming());

			shiftVO.setShiftName(shiftDTO.getShiftName());
			shiftVO.setShiftType(shiftDTO.getShiftType());
			shiftVO.setShiftCode(shiftDTO.getShiftCode());
			shiftVO.setOrgId(shiftDTO.getOrgId());
			shiftVO.setActive(shiftDTO.isActive());

			// Map shift details
			List<ShiftDetailsVO> shiftDetailsVOs = new ArrayList<>();
			for (ShiftDetailsDTO shiftDetailsDTO : shiftDTO.getShiftDetailsDTO()) {
				ShiftDetailsVO shiftDetailsVO = new ShiftDetailsVO();

				if (shiftDetailsDTO.getTimingInHours() != null) {
					shiftDetailsVO.setTimingInHours(shiftDetailsDTO.getTimingInHours());
				}

				// Set the reference in the child entity
				shiftDetailsVO.setShiftVO(shiftVO);
				shiftDetailsVOs.add(shiftDetailsVO);
			}
			shiftVO.setShiftDetailsVO(shiftDetailsVOs);

			List<ShiftBreakTimingDetailsVO> shiftBreakTimingDetailsVOs = new ArrayList<>();

			for (ShiftBreakTimingDetailsDTO shiftBreakTimingDetailsDTO : shiftDTO.getShiftBreakTimingDetailsDTO()) {

				ShiftBreakTimingDetailsVO shiftBreakTimingDetailsVO = new ShiftBreakTimingDetailsVO();

				shiftBreakTimingDetailsVO.setBreakCategory(shiftBreakTimingDetailsDTO.getBreakCategory());
				shiftBreakTimingDetailsVO.setBreakTimings(shiftBreakTimingDetailsDTO.getBreakTimings());
				shiftBreakTimingDetailsVO.setShiftVO(shiftVO);
				shiftBreakTimingDetailsVOs.add(shiftBreakTimingDetailsVO);
			}
			shiftVO.setShiftBreakTimingDetailsVO(shiftBreakTimingDetailsVOs);
		}

}