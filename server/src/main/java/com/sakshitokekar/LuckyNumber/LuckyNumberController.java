package com.sakshitokekar.LuckyNumber;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@CrossOrigin(origins = "*")
public class LuckyNumberController {

    @Autowired
    LuckyNumberService service;

    @GetMapping("/gln")
    public String gln() {
        return service.gln();
    }

    @GetMapping("/about")
    public String about() {
        return service.about();
    }
}
