/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Bayesian Network
 * @author default
 */
public class BayesianNetwork extends DAG {
    protected DPDF p;
    protected List<FreqTable> frequencies;

    BayesianNetwork() {
        super();
    }
        
    BayesianNetwork(String[] variables) {
        this();
        p = new DPDF(variables);
        for(int i=0;i<variables.length;i++)
            addNode(variables[i]);
    }    
    
    BayesianNetwork(String path) {
        this();
        p = new DPDF(path);
    }    
    
    @Override
    public void addNode(String nodeName) {
        super.addNode(nodeName);
        p.addVariable(nodeName);                
    }
    
    @Override
    public void delNode(String nodeName) {
        p.delVariable(nodeName);
        super.delNode(nodeName);        
    }
    
    public void addOutcome(String nodeName, String outcomeLabel) {
        if(isNode(nodeName)) {
            p.addOutcome(nodeName, outcomeLabel);
        }
    }
    
    public void delOutcome(String nodeName, String outcomeLabel) {
        if(isNode(nodeName)) {
            p.delOutcome(nodeName, outcomeLabel);
        } 
    }
    
    public boolean isOutcome(String nodeName, String outcomeLabel) {
        return p.isOutcome(nodeName, outcomeLabel);
    }
    
    public void listOutcomes(String nodeName) {
        p.listOutcomes(nodeName);
    }    
    
    public int countOutcomes(String nodeName) {
        return p.countOutcomes(nodeName);
    }
    
    public int countAllOutcomes() {
        return p.countAllOutcomes();
    }
    
    /*
    public FreqTable genFreqTable(String nodeName) {        
        return new FreqTable(nodeName, getParentsOf(nodeName), outcomes, database);
    }
    
    public void initFreqTable() {
        frequencies = new ArrayList<FreqTable>();
        for(int i=0;i<nodes.size();i++) {
            FreqTable f = genFreqTable(nodes.get(i).getNodeName());
            frequencies.add(f);
        }
    }
    */
    
    public void print() {
        for(int i=0;i<edges.size();i++) {
            Edge edge = edges.get(i);
            
            // Get list of outcomes for from node of edge
            String outcomesFrom = "", outcomesTo = "";
            int numOFrom = 0, numOTo = 0;
            int fromLimit = countOutcomes(edge.getFromNode());
            int toLimit = countOutcomes(edge.getToNode());
            int allOutcomes = countAllOutcomes();
            /*for(int j=0;j<allOutcomes;j++) {
                Outcome outcome = outcomes.get(j);                
                if(outcome.getName().equals(edge.getFromNode())) {
                    outcomesFrom += outcome.getValue();
                    if(numOFrom<fromLimit-1)
                        outcomesFrom += ",";
                    numOFrom++;
                }
                if(outcome.getName().equals(edge.getToNode())) {
                    outcomesTo += outcome.getValue();
                    if(numOTo<toLimit-1)
                        outcomesTo += ",";
                    numOTo++;
                }                
            }*/
            String report = "";
            report += edge.getFromNode();
            report += " {"+outcomesFrom+"} -> ";            
            report += edge.getToNode();
            report += " {"+outcomesTo+"}";
            System.out.println(report);            
        }
    }
    
    public void printFreqTable() {
        for(FreqTable f : frequencies) {
            System.out.println();
            f.print();
        }
    }
}
