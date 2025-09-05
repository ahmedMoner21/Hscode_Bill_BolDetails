package com.HsCode.HsCodeDTO.controller;


import com.HsCode.HsCodeDTO.dtos.HsCodeDTO;
import com.HsCode.HsCodeDTO.dtos.HsCodeDTOCreate;
import com.HsCode.HsCodeDTO.service.HsCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api")
public class HsCodeController {

    @Autowired
    private final HsCodeService service;

    public HsCodeController(HsCodeService service) {
        this.service = service;
    }

    @GetMapping("/hscode/{id}")
    public HsCodeDTO getHsCode (@PathVariable Long id){
        return service.getHscodeById(id);
    }

    @GetMapping("/hscodes")
    public List<HsCodeDTO> getAllHsCode(){
        return service.getAllHsCode();
    }

    @PostMapping("/create")
    public Object createHscode(@RequestBody HsCodeDTOCreate hscode){
        if (hscode.getHscode() == null){
            return ResponseEntity
                    .badRequest()
                    .body("HsCode is null");
        }

        if(service.findHsCodeByCodeExist(hscode.getHscode())){
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(409))
                    .body("HsCode already exists");
        }else{
            HsCodeDTO hscodeCreated = service.createHsCode(hscode); // save the created Hscode
           return ResponseEntity
                    .status(HttpStatusCode.valueOf(201))
                    .body(hscodeCreated); // and then return it in the body of the response
        }
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteHscode(@PathVariable Long id){
        if (service.existsById(id)) {
            service.deleteHscode(id);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("The row deleted successfully");
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("This ID was not found");
        }
    }
}
