package com.HsCode.HsCodeDTO.mapper;

import com.HsCode.HsCodeDTO.entity.HsCode;
import com.HsCode.HsCodeDTO.dtos.HsCodeDTO;
import com.HsCode.HsCodeDTO.dtos.HsCodeDTOCreate;

public class HsCodeMapper {


    public static HsCodeDTO toDTO(HsCode hscode){
        HsCodeDTO dto = new HsCodeDTO();
        dto.setName(hscode.getName());
        dto.setHscode_number(hscode.getHscode_number());
        return dto;
    }

    public static HsCode toEntity(HsCodeDTOCreate dto){
        HsCode hscode = new HsCode();
        hscode.setHscode_number(dto.getHscode());
        hscode.setName(dto.getName());
        hscode.setDescription(dto.getDescription());
        return hscode;
    }



}
