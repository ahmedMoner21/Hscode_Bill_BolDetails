package com.HsCode.HsCodeDTO.repository;

import com.HsCode.HsCodeDTO.entity.Companies;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompaniesRepo extends JpaRepository<Companies, Long> {
}
