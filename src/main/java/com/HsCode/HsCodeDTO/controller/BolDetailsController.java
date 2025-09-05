package com.HsCode.HsCodeDTO.controller;


import com.HsCode.HsCodeDTO.dtos.bolitems.ReqBolDetailsDTO;
import com.HsCode.HsCodeDTO.dtos.bolitems.RespBolDetailsDTO;
import com.HsCode.HsCodeDTO.service.BolDetailsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boldetails")
public class BolDetailsController {

    private final BolDetailsService service;


    public BolDetailsController(BolDetailsService service) {
        this.service = service;
    }


    @GetMapping("/all")
    public List<RespBolDetailsDTO> getAll(){return service.getAll();}

    @GetMapping("/bol/{id}")
    public ResponseEntity<Object> getBolById(@PathVariable Long id){
//        check id
        RespBolDetailsDTO bol = service.getBolByid(id);
        return ResponseEntity
                .status(HttpStatusCode.valueOf(200))
                .body(bol);
    }

    @PostMapping("/create")
    public ResponseEntity<Object> createBol(@RequestBody ReqBolDetailsDTO bolDto, HttpSession session){
//      check the billId first
        service.createBolDetails(bolDto, session);
        Long billId = (Long) session.getAttribute("billId");
        return ResponseEntity
                .status(HttpStatusCode.valueOf(201))
                .body("the bol added successfully to bill id = " + billId);
    }


//    the variable in the mapping like billId must be the same in the parameter
    @GetMapping("/getbybillid/{billId}")
    public List<RespBolDetailsDTO> getBolByBillId(@PathVariable Long billId){
        return service.getBolDetailsByBillId(billId);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteBol(@PathVariable Long id){
//        check id
        if (service.existsById(id)) {
            service.deleteBol(id);
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(200))
                    .body("the bol Details deleted successfully");
        }else{
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(400))
                    .body("the bol Details id does not exist");
        }
    }


}
