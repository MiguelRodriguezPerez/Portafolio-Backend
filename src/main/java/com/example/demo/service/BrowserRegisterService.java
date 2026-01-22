package com.example.demo.service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BrowserRegister;
import com.example.demo.repository.BrowserRegisterRepository;

import tools.jackson.databind.ObjectMapper;

@Service
public class BrowserRegisterService {

    @Autowired
    BrowserRegisterRepository repo;

    public BrowserRegister saveEntity(BrowserRegister br) {
        return repo.save(br);
    }

    public BrowserRegister findRegisterById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public BrowserRegister decompressBase64 (String compressed) {
        byte[] decoded = Base64.getMimeDecoder().decode(compressed);
        

        String json = new String(decoded, StandardCharsets.UTF_8);
        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(json, BrowserRegister.class);
    }

    public BrowserRegister userClickedWorkline(String compressed) {
        BrowserRegister br = this.decompressBase64(compressed);
        br.setUserClickedOnWorkline(true);
        this.saveEntity(br);
        return br;
    }

    public BrowserRegister userClickedWeavile(String compressed) {
        BrowserRegister br = this.decompressBase64(compressed);
        br.setUserClickedOnWeavile(true);
        this.saveEntity(br);
        return br;
    }


    
}
