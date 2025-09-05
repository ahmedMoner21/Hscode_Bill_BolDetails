package com.HsCode.HsCodeDTO.mapper;

import com.HsCode.HsCodeDTO.dtos.billoflading.ReqBillOfLadingDTO;
import com.HsCode.HsCodeDTO.dtos.billoflading.RespBillOfLadingDTO;
import com.HsCode.HsCodeDTO.entity.BillOfLading;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BillOfLadingMapper {

    RespBillOfLadingDTO toDto(BillOfLading entity);

    BillOfLading toEntity(ReqBillOfLadingDTO dto);

}
