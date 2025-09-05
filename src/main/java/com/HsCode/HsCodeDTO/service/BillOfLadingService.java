package com.HsCode.HsCodeDTO.service;


import com.HsCode.HsCodeDTO.dtos.RespCompaniesDTO;
import com.HsCode.HsCodeDTO.dtos.billoflading.ReqBillOfLadingDTO;
import com.HsCode.HsCodeDTO.dtos.billoflading.RespBillOfLadingDTO;
import com.HsCode.HsCodeDTO.entity.BillOfLading;
import com.HsCode.HsCodeDTO.entity.Companies;
import com.HsCode.HsCodeDTO.mapper.BillOfLadingMapper;
import com.HsCode.HsCodeDTO.repository.BillOfLadingRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public class BillOfLadingService {

    private final BillOfLadingMapper mapper;
    private final BillOfLadingRepo repo;


    public BillOfLadingService(BillOfLadingMapper mapper, BillOfLadingRepo repo) {
        this.mapper = mapper;
        this.repo = repo;
    }


//    get all bills as billsDTO
    public List<RespBillOfLadingDTO> getAll(){
        List<BillOfLading> bills = repo.findAll();
        return bills.stream()
                .map(mapper::toDto)
                .toList();
    }
//  find bill by id
    public RespBillOfLadingDTO getBillById(Long id){
        BillOfLading bill = repo.findById(id).get();
        return mapper.toDto(bill);
    }

//    Long billId = (Long) session.getAttribute("billId"); // to use it in another place
    public void createBill(ReqBillOfLadingDTO billDto, HttpSession session){
        BillOfLading bill = mapper.toEntity(billDto);
        BillOfLading billSaved = repo.save(bill); //save the entity first
        Long billId = billSaved.getId(); //then store the id
        session.setAttribute("billId", billId);
    }

//    check if the id exists
    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

//    delete by id
    public void deleteBillById(Long id){repo.deleteById(id);}
}
