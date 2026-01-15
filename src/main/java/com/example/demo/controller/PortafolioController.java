package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.BrowserRegister;
import com.example.demo.service.BrowserRegisterService;

@RestController
@RequestMapping("/portafolioEndpoint")
public class PortafolioController {

    @Autowired
    BrowserRegisterService browserRegisterService;
    
    @PostMapping("/effectRequest")
    public Void manageEffectRequest(BrowserRegister browserRegister) {
        browserRegisterService.saveEntity(browserRegister);
        return null;
    }

    @PostMapping("/userClickedCVButton")
    public Void updateCVButtonField(BrowserRegister browserRegister) {
        browserRegisterService.userClickedCVButtonUpdate(browserRegister);
        return null;
    }
}
