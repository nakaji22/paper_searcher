package com.papersearcher.backend.nlp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class EvidenceClient {

    private final WebClient nlpWebClient;

    public EvidenceResponse extractEvidence(String paperId, String question) {
        EvidenceRequest req = new EvidenceRequest();
        req.setPaperId(paperId);
        req.setQuestion(question);

        Mono<EvidenceResponse> mono = nlpWebClient.post()
                .uri("/extract-evidence")
                .bodyValue(req)
                .retrieve()
                .bodyToMono(EvidenceResponse.class);

        return mono.block(); 
    }
}
