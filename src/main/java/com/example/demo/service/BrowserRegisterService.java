package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BrowserRegister;
import com.example.demo.repository.BrowserRegisterRepository;

@Service
public class BrowserRegisterService {

    @Autowired
    BrowserRegisterRepository repo;

    public BrowserRegister saveEntity(BrowserRegister br) {
        return repo.save(br);
    }

    public void userClickedCVButtonUpdate(BrowserRegister br) {
        br.setUserClickedOnCvButton(true);
        repo.save(br);
    }

    public BrowserRegister findRegisterById(Long id) {
        return repo.findById(id).orElse(null);
    }


    
}
