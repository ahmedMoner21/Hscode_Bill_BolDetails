package com.HsCode.HsCodeDTO;

import com.HsCode.HsCodeDTO.dtos.bolitems.RespBolDetailsDTO;
import com.HsCode.HsCodeDTO.entity.BolDetails;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class HsCodeSpecification {
//    this class all extra functions that contain queries make specifically to the business.

//    select * from bolDetails where bill_id = id
// Specification<BolDetails (the entity)>
    public static Specification<BolDetails> hasBillId(Long bill_id){
        return ((root, query, criteriaBuilder) ->
                bill_id == null ? null: criteriaBuilder.equal(root.get("bill_id"), bill_id));
//      equal to ==> where bill_id = bill_id(variable) (just the condition) the rest of the query in the service

    }


}
