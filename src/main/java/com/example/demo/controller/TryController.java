package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TryController {

        @GetMapping("user/getCollectionDetails")
        public String getCollectionDetails() {
            return "This is for jenkins";
        }
}
