package com.auth.springoauth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/public")
    public ResponseEntity<String> publicApi(){
        return  ResponseEntity.ok("This is public api");
    }

    @GetMapping("/private")
    public ResponseEntity<String> privateApi(OAuth2AuthenticationToken token){
        return  ResponseEntity.ok("Authenticated "+token.getPrincipal().getAttribute("email"));
    }
}
