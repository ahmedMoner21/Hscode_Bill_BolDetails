package com.HsCode.HsCodeDTO.repository;

import com.HsCode.HsCodeDTO.entity.BolDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BolDetialsRepo extends JpaRepository<BolDetails, Long>,
        JpaSpecificationExecutor<BolDetails> {
}
