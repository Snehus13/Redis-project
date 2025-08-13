package com.example.demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class AccountController {
 
    private final AccountService service;

    public AccountController(AccountService service)
    {
        this.service=service;
    }
     

    @GetMapping("/{id}")
    public Account get(@PathVariable Long id)
    {
        return service.getAccount(id);
    }

    @PutMapping("/{id}")
    public Account update(@PathVariable Long id, @RequestBody Account updated){
        updated.setAccountId(id);
         return service.updateAccount(updated);
    }
    @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    service.deleteAccount(id);
  }
}
