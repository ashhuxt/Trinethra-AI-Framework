package com.example.CognitioFlow.controller;

import com.example.CognitioFlow.model.AnalysisRequest;
import com.example.CognitioFlow.model.AnalysisResponse;
import com.example.CognitioFlow.model.ReflectionNode;
import com.example.CognitioFlow.service.NodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ReflectionController {

    @Autowired
    private NodeService nodeService;

    // Existing endpoint for the decision tree
    @GetMapping("/node/{id}")
    public ReflectionNode getNode(@PathVariable int id) {
        return nodeService.getNode(id);
    }

    // New endpoint for Phase 6: Trinethra Transcript Analysis
    @PostMapping("/analysis")
    public AnalysisResponse analyzeTranscript(@RequestBody AnalysisRequest request) {
        // This calls the logic you will implement in your Service
        return nodeService.analyzeTranscriptWithOllama(request.getTranscript());
    }
}