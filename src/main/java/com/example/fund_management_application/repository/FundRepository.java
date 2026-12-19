package com.example.fund_management_application.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.fund_management_application.entity.Fund;

public interface FundRepository extends JpaRepository<Fund, Long> {

}
