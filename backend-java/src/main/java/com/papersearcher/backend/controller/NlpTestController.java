package com.papersearcher.backend.controller;

import com.papersearcher.backend.nlp.EvidenceClient;
import com.papersearcher.backend.nlp.EvidenceResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NlpTestController {

    private final EvidenceClient evidenceClient;

    public NlpTestController(EvidenceClient evidenceClient) {
        this.evidenceClient = evidenceClient;
    }

    @GetMapping("/api/test-evidence")
    public EvidenceResponse test(
            @RequestParam String paperId,
            @RequestParam String question
    ) {
        return evidenceClient.extractEvidence(paperId, question);
    }
}
