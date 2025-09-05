package com.HsCode.HsCodeDTO.controller;


import com.HsCode.HsCodeDTO.dtos.billoflading.ReqBillOfLadingDTO;
import com.HsCode.HsCodeDTO.dtos.billoflading.RespBillOfLadingDTO;
import com.HsCode.HsCodeDTO.service.BillOfLadingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/bills")
public class BillOfLadingController {

    private final BillOfLadingService service;


    public BillOfLadingController(BillOfLadingService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<RespBillOfLadingDTO> getAllBills(){
        return service.getAll();
    }


    @GetMapping("/bill/{id}")
    public ResponseEntity<Object> getBillById(@PathVariable Long id){
        if (service.existsById(id)) {
            RespBillOfLadingDTO bill = service.getBillById(id);
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(200))
                    .body(bill);
        }else{
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(400))
                    .body("the bill id does not exist");
        }

    }


    @PostMapping("/create")
    public ResponseEntity<Object> createBill(@RequestBody ReqBillOfLadingDTO billDto, HttpSession session){
        service.createBill(billDto,session);
        Long billId = (Long) session.getAttribute("billId");
        return ResponseEntity
                .status(HttpStatusCode.valueOf(201))
                .body("the bill id = " + billId);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteBill(@PathVariable Long id) {
        if (service.existsById(id)) {
            service.deleteBillById(id);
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
