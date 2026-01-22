package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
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
        BrowserRegister resultado = browserRegisterService.saveEntity(browserRegister);
        return resultado;
    }

    @GetMapping("/userClickedWorkline")
    public BrowserRegister manageWorklineClickedEndpoint(@CookieValue(name = "2c10afa37bf2fac57278a" ) String encriptedCookie) {
        System.out.println(encriptedCookie);
        return browserRegisterService.userClickedWorkline(encriptedCookie);
    }

    @GetMapping("/userClickedWeavile")
    public BrowserRegister manageWeavileClickedEndpoint(@CookieValue(name = "2c10afa37bf2fac57278a" ) String encriptedCookie) {
        return browserRegisterService.userClickedWeavile(encriptedCookie);
    }
}
