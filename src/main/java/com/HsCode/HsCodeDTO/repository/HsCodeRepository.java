package com.HsCode.HsCodeDTO.repository;

import com.HsCode.HsCodeDTO.entity.HsCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HsCodeRepository extends JpaRepository<HsCode, Long> {


    boolean existsByhscodeNumber(Double hscode_number);

}
