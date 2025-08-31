package com.cfs.security.securityDemo1.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class BankController
{
    int bal = 1000;
   @GetMapping("/bal")
   public int getBal()
   {
       return bal;
   }

   @PostMapping("/add")
    public int updateBal(@RequestParam int accNo ,@RequestParam int amt )
   {
       return bal+amt;
   }

}
