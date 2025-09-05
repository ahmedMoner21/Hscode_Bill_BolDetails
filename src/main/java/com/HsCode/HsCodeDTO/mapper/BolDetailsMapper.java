package com.HsCode.HsCodeDTO.mapper;


import com.HsCode.HsCodeDTO.dtos.bolitems.ReqBolDetailsDTO;
import com.HsCode.HsCodeDTO.dtos.bolitems.RespBolDetailsDTO;
import com.HsCode.HsCodeDTO.entity.BolDetails;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BolDetailsMapper {


    RespBolDetailsDTO toDto(BolDetails entity);

    BolDetails toEntity(ReqBolDetailsDTO dto);



}
