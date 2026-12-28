package com.oms.inventoryservice.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("inventory")
public class InventoryServiceController {

    @Value("${application.message}")
    private String message;

    @GetMapping("/status")
    public String status(){
        return message;
    }
}
