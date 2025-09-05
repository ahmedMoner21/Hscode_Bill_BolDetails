package com.HsCode.HsCodeDTO.mapper;
import com.HsCode.HsCodeDTO.dtos.ReqCompaniesDTO;
import com.HsCode.HsCodeDTO.dtos.RespCompaniesDTO;
import com.HsCode.HsCodeDTO.entity.Companies;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")  // integrates with Spring
public interface CompaniesMapper {

    RespCompaniesDTO toDto(Companies entity);

    Companies toEntity(ReqCompaniesDTO dto);

}
