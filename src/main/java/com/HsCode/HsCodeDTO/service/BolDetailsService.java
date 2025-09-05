package com.HsCode.HsCodeDTO.service;


import com.HsCode.HsCodeDTO.HsCodeSpecification;
import com.HsCode.HsCodeDTO.dtos.bolitems.ReqBolDetailsDTO;
import com.HsCode.HsCodeDTO.dtos.bolitems.RespBolDetailsDTO;
import com.HsCode.HsCodeDTO.entity.BolDetails;
import com.HsCode.HsCodeDTO.mapper.BolDetailsMapper;
import com.HsCode.HsCodeDTO.repository.BolDetialsRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public class BolDetailsService {

    private final BolDetialsRepo repo;
    private final BolDetailsMapper mapper;


    public BolDetailsService(BolDetialsRepo repo, BolDetailsMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

//    find all bol details
    public List<RespBolDetailsDTO> getAll(){
        List<BolDetails> bollDetails = repo.findAll();
        return bollDetails.stream()
                .map(mapper::toDto)
                .toList();
    }

//    check if the id exists
    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

//    find all bol details belong to bill id
    public List<RespBolDetailsDTO> getBolDetailsByBillId(Long billId){
        List<BolDetails> bolDetails = repo.findAll(HsCodeSpecification.hasBillId(billId));
        return bolDetails.stream()
                .map(mapper::toDto)
                .toList();
    }



//    create bol detials
    public void createBolDetails(ReqBolDetailsDTO bolDto, HttpSession session){
        BolDetails bol = mapper.toEntity(bolDto);
        bol.setBill_id((Long) session.getAttribute("billId"));
        BolDetails savedBol = repo.save(bol);

    }





//    select one bol details by id
    public RespBolDetailsDTO getBolByid(Long id){
        BolDetails bol = repo.findById(id).get();
        return mapper.toDto(bol);
    }


//    Delete bol by id
    public void deleteBol(Long id){
        repo.deleteById(id);
    }




}
