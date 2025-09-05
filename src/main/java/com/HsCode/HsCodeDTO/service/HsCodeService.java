package com.HsCode.HsCodeDTO.service;

import com.HsCode.HsCodeDTO.entity.HsCode;
import com.HsCode.HsCodeDTO.dtos.HsCodeDTO;
import com.HsCode.HsCodeDTO.dtos.HsCodeDTOCreate;
import com.HsCode.HsCodeDTO.mapper.HsCodeMapper;
import com.HsCode.HsCodeDTO.repository.HsCodeRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public class HsCodeService {

    private final HsCodeRepository repo;

    public HsCodeService(HsCodeRepository repo) {
        this.repo = repo;
    }

//    CRUD operations

    public HsCodeDTO getHscodeById(Long id){
        HsCode hscode = repo.findById(id).get();
        return HsCodeMapper.toDTO(hscode);
    }

    public List<HsCodeDTO> getAllHsCode(){
        List<HsCode> hscode = repo.findAll();
        return hscode.stream()
                .map(HsCodeMapper::toDTO)  // call your mapper for each entity
                .toList();
    }

    public HsCodeDTO createHsCode(HsCodeDTOCreate hscodeDto){
        HsCode hscode = HsCodeMapper.toEntity(hscodeDto);
        HsCode saved = repo.save(hscode);
        return HsCodeMapper.toDTO(saved);
    }


    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

    public boolean findHsCodeByCodeExist(Double hscode) {
        return repo.existsByhscodeNumber(hscode);
    }

    public void deleteHscode(Long id){
        repo.deleteById(id);
    }

}
