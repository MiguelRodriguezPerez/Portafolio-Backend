package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    public BrowserRegister manageEffectRequest(@RequestBody BrowserRegister browserRegister) {
        // Avoid Strict Mode React race condition
        if (browserRegisterService.findRegisterById(browserRegister.getId())!= null) 
            return browserRegisterService.findRegisterById(browserRegister.getId());

        BrowserRegister resultado = browserRegisterService.saveEntity(browserRegister);
        return resultado;
    }

    @PostMapping("/userClickedCVButton")
    public Void updateCVButtonField(@RequestBody BrowserRegister browserRegister) {
        browserRegisterService.userClickedCVButtonUpdate(browserRegister);
        return null;
    }
}
