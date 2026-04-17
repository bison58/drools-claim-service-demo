package com.example.service;

import com.example.model.Claim;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

@Service
public class RuleService {

    private final KieContainer kieContainer;

    public RuleService(KieContainer kieContainer) {
        this.kieContainer = kieContainer;
    }

    public Claim process(Claim claim) {
        KieSession session = kieContainer.newKieSession("ksession-rules");

        session.insert(claim);
        session.fireAllRules();
        session.dispose();

        System.out.println("Processing claim: " + claim);
        System.out.println("Rules executed for claim: " + claim);

        return claim;
    }
}
