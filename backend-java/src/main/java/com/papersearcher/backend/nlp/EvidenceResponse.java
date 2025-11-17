package com.papersearcher.backend.nlp;

import java.util.List;
import lombok.Data;

@Data
public class EvidenceResponse {
    private List<EvidenceSentence> evidences;
}
