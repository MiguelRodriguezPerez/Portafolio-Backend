package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.BrowserRegister;

public interface BrowserRegisterRepository extends JpaRepository<BrowserRegister,Long>{
    
}
