package com.sys.map;

import java.util.List;

import org.mapstruct.Mapper;

import com.sys.dto.CompanyDTO;
import com.sys.entity.Company;

@Mapper(componentModel="spring")
public interface BeanMapper {
	
	Company toEntity(CompanyDTO companyDTO);
	
	CompanyDTO toDTO (Company company);
	
	List<CompanyDTO> toDTOList(List<Company> companies);

}
