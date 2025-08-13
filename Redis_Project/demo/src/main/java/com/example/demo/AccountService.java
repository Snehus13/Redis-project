package com.example.demo;

import java.util.NoSuchElementException;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    
    private final AccountRepository repo;

    public AccountService (AccountRepository repo)
    {
        this.repo= repo;
    }

    //@Cacheable: reads cached data when available, avoiding DB calls.
    @Cacheable(value ="accountCache", key="#id")
    public Account getAccount(Long id)
    {
        return repo.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Account not found"));

    }

    //@CachePut: ensures cache is updated after writes.
    @CachePut(value="accountCache ", key="account.accountId")
    public Account updateAccount(Account account){
           
        return repo.save(account);
    }

    //@CacheEvict: removes stale cache entries on deletes or major changes.
    @CacheEvict(value = "accountCache", key = "#id")
  public void deleteAccount(Long id) {
    repo.deleteById(id);
   }

}
