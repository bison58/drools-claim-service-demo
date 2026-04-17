package com.example.controller;

import com.example.model.Claim;
import com.example.service.RuleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final RuleService ruleService;

    public ClaimController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    @PostMapping("/process")
    public Claim processClaim(@RequestBody Claim claim) {
        return ruleService.process(claim);
    }
}
