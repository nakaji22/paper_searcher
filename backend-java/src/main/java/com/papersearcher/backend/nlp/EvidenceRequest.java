package com.papersearcher.backend.nlp;

import lombok.Data;

@Data
public class EvidenceRequest {
    private String paperId;
    private String question;
}
