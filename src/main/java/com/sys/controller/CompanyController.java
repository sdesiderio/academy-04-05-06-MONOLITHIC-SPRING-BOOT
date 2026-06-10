package com.sys.controller;

import java.util.List;
import java.util.Map;

import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sys.dto.CompanyDTO;
import com.sys.entity.Company;
import com.sys.map.BeanMapper;
import com.sys.service.CompanyService;

import jakarta.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;



/*
 * POST http://localhost:8080/rest/api/companies
 * POST http://localhost:8080/rest/api/companies/custom-status-code
 * PUT http://localhost:8080/rest/api/companies
 * GET http://localhost:8080/rest/api/companies/vat-number/{vatNumber}
 * GET http://localhost:8080/rest/api/companies
 * GET http://localhost:8080/rest/api/companies/employees-number/{employeesNumber}
 * GET http://localhost:8080/rest/api/companies/employees-number-greater-than/{employeesNumber}
 * GET http://localhost:8080/rest/api/companies/employees-number-less-than/{employeesNumber}
 * DELETE http://localhost:8080/rest/api/companies/{vatNumber}
 * GET http://localhost:8080/rest/api/companies/vat-number/xml/{vatNumber}
 * GET http://localhost:8080/rest/api/companies/hateoas/vat-number/{vatNumber}
 * 
 * 
 * 
 */

@CrossOrigin
@RestController
@RequestMapping("/rest/api/companies")
public class CompanyController {
	
	private CompanyService companyService;
	private BeanMapper beanMapper;
	
	public CompanyController(CompanyService companyService,BeanMapper beanMapper) {
		
		this.companyService = companyService;
		this.beanMapper = beanMapper;
	}
	

	
	@PostMapping
	public CompanyDTO saveCompany(@Valid @RequestBody CompanyDTO companyDTO) {
		
		Company company = beanMapper.toEntity(companyDTO);
		
		Company savedCompany =  companyService.saveOrUpdateCompany(company);
		
		return beanMapper.toDTO(savedCompany);
		
		
	}
	
	/*
	 * esempio di restituzione di una response
	 * con status code custom (non default)
	 */
	@PostMapping("/custom-status-code")
	public ResponseEntity<CompanyDTO> saveCompanyWithCustomStatusCode(@Valid @RequestBody CompanyDTO companyDTO) {
		
		Company company = beanMapper.toEntity(companyDTO);
		
		Company savedCompany =  companyService.saveOrUpdateCompany(company);
		
		CompanyDTO companyDTOResponse = beanMapper.toDTO(savedCompany);
		
		/*
		 * L'API ResponseEntity (Spring) consente di mappare l'intera busta da lettera
		 * della risposta: body (primo argomento), header (status code custom)
		 */
		return new ResponseEntity<>(companyDTOResponse,HttpStatus.CREATED);
		
		
	}
	
	
	@PutMapping
	public CompanyDTO updateCompany(@Valid @RequestBody CompanyDTO companyDTO) {
		
        Company company = beanMapper.toEntity(companyDTO);
		
		Company updateCompany =  companyService.saveOrUpdateCompany(company);
		
		return beanMapper.toDTO(updateCompany);
		
	}
	
	
	@GetMapping("/vat-number/{vatNumber}")
	public CompanyDTO findCompanyByVatNumber(@PathVariable ("vatNumber") String vatNumber) {
		
		Company company = companyService.findCompanyByVatNumber(vatNumber);
		
		return beanMapper.toDTO(company);
		
	}
	
	// Esempio di una operazione REST che restituisca un xml anzichè un JSON
	@GetMapping(value="/vat-number/xml/{vatNumber}",produces=MediaType.APPLICATION_XML_VALUE)
	public CompanyDTO findCompanyByVatNumberXML(@PathVariable ("vatNumber") String vatNumber) {
		
		Company company = companyService.findCompanyByVatNumber(vatNumber);
		
		return beanMapper.toDTO(company);
		
	}
	
	
	@GetMapping
	public List<CompanyDTO> findAllCompanies(){
		
		List<Company> companies = companyService.findAllCompanies();
		
		return beanMapper.toDTOList(companies);
		
	}
	
	
	@GetMapping("/employees-number/{employeesNumber}")
	public List<CompanyDTO> findByEmployeesNumber(@PathVariable ("employeesNumber") int employeesNumber){
		
		List<Company> companies = companyService.findByEmployeesNumber(employeesNumber);
		
		return beanMapper.toDTOList(companies);
		
	}
	
	
	@GetMapping("/employees-number-greater-than/{employeesNumber}")
	public List<CompanyDTO> findByEmployeesNumberGreaterThan(@PathVariable ("employeesNumber") int employeesNumber){
		
		List<Company> companies = companyService.findByEmployeesNumberGreaterThan(employeesNumber);
		
		return beanMapper.toDTOList(companies);
		
	}
	
	@GetMapping("/employees-number-less-than/{employeesNumber}")
	public List<CompanyDTO> findByEmployeesNumberLessThan(@PathVariable ("employeesNumber") int employeesNumber){
		
		List<Company> companies = companyService.findByEmployeesNumberLessThan(employeesNumber);
		
		return beanMapper.toDTOList(companies);
		
	}
	
	@DeleteMapping("/{vatNumber}")
	public Map<String,Boolean> removeCompany(@PathVariable ("vatNumber") String vatNumber){
		
		return companyService.removeCompany(vatNumber);
	}
	
	
	@GetMapping("/hateoas/vat-number/{vatNumber}")
	public EntityModel<CompanyDTO> findCompanyByVatNumberHateoas(@PathVariable("vatNumber") String vatNumber) {

	    Company company = companyService.findCompanyByVatNumber(vatNumber);

	    CompanyDTO companyDTOResponse = beanMapper.toDTO(company);

	    /*
	     * L'API EntityModel consente di fare l'attach di uno o più
	     * link all'interno del del JSON di risposta al contenuto informativo
	     */
	    return EntityModel.of(
	            companyDTOResponse,

	            linkTo(methodOn(CompanyController.class)
	                    .findAllCompanies())/*
	                    attach al json dell'operazione esposta dal metodo findAllCompanies
	                    GET http://localhost:8080/rest/api/companies
	                    */
	                    .withRel("all-companies")// withRel consente di associare una label al link
	    );
	}
	
	

	
}
