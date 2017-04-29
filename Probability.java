/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.List;

/**
 * Discrete Probability Distribution (Probability)
 * @author default
 * 
 * Principle:

    Bayesian Network outputs Probability
    Probability can be based on a database
    Probability have "known factors"
    Probability can generate known factors from list of frequency tables
 * 
 */
public class Probability {
    protected FreqTable f;
    private List<Probability> knownFactors;

    Probability(FreqTable f) {
        this.f = f;
    }
     
    
    
}
