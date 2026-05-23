package com.example.CognitioFlow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReflectionNode {
    private int nodeId;
    private String questionText;
    private String optionAText;
    private int optionALeadsTo;
    private String optionBText;
    private int optionBLeadsTo;
    private String axisType;
}

