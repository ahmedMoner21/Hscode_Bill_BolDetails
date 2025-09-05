package com.HsCode.HsCodeDTO.controller;


import com.HsCode.HsCodeDTO.dtos.ReqCompaniesDTO;
import com.HsCode.HsCodeDTO.dtos.RespCompaniesDTO;
import com.HsCode.HsCodeDTO.service.CompaniesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/companies")
public class CompaniesController {

    private final CompaniesService service;


    public CompaniesController(CompaniesService service) {
        this.service = service;
    }


    @GetMapping("/all")
    public List<RespCompaniesDTO> getAllCompanies(){
        return service.getAllCompanies();
    }

//    do not forget to handle if the tax not unique.
    @PostMapping("/create")
    public Object CreateCompanies(@RequestBody ReqCompaniesDTO company){
        service.createCompany(company);
        return ResponseEntity
                .status(HttpStatusCode.valueOf(201))
                .body("the company added successfully");
    }

    @GetMapping("/company/{id}")
    public RespCompaniesDTO getCompany (@PathVariable Long id){
        return service.getCompanyById(id);
    }



    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id){
        if (service.existsById(id)) {
            service.deleteCompany(id);
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(200))
                    .body("the bill deleted successfully");
        }else{
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(400))
                    .body("the bill id does not exist");
        }
    }



}
