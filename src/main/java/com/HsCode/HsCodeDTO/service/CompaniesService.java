package com.HsCode.HsCodeDTO.service;

import com.HsCode.HsCodeDTO.dtos.ReqCompaniesDTO;
import com.HsCode.HsCodeDTO.dtos.RespCompaniesDTO;
import com.HsCode.HsCodeDTO.entity.Companies;
import com.HsCode.HsCodeDTO.mapper.CompaniesMapper;
import com.HsCode.HsCodeDTO.repository.CompaniesRepo;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public class CompaniesService {

    private final CompaniesRepo repo;
    private final CompaniesMapper companiesMapper;

    public CompaniesService(CompaniesRepo repo, CompaniesMapper companiesMapper) {
        this.repo = repo;
        this.companiesMapper = companiesMapper;
    }

    public void createCompany(ReqCompaniesDTO compDto){
        Companies company = companiesMapper.toEntity(compDto);
        repo.save(company);
    }


    public RespCompaniesDTO getCompanyById(Long id){
        Companies company = repo.findById(id).get();
        return companiesMapper.toDto(company);
    }


    public List<RespCompaniesDTO> getAllCompanies(){
        List<Companies> companies = repo.findAll();
        return companies.stream()
                .map(companiesMapper::toDto)
                .toList();
    }

    public boolean existsById(Long id) {
        return repo.existsById(id);
    }


    public void deleteCompany(Long id){
        repo.deleteById(id);
    }

}
