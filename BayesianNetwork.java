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
 *
 * @author default
 */
public class BayesianNetwork extends Network {
    protected List<Outcome> outcomes;
    protected Data database;
    protected List<String[]> table;
    protected String[] vars;
    protected List<FreqTable> frequencies;

    BayesianNetwork() {
        super();
        this.outcomes = new ArrayList<Outcome>();
    }
    
    /*
    BayesianNetwork(String[] variables) {
        this();
        for(int i=0;i<variables.length;i++)
            addNode(variables[i]);
    }
    */
    
    BayesianNetwork(String path) throws IOException {
        super();
        this.outcomes = new ArrayList<Outcome>();
        loadData(path);
    }
    
    public void loadData(String path) throws IOException {
        database = new Data(path);
        table = database.getTable();
        vars = database.getVariables();

        for (String var : vars)
            addNode(var);
        
        for(int j=0;j<table.size();j++) {
            String[] row = table.get(j);
            for(int i=0;i<vars.length;i++) {
                if(!isOutcome(vars[i],row[i])) {
                    Outcome outcome = new Outcome(vars[i],row[i]);
                    outcomes.add(outcome);                    
                }
            }
        }
        
        sortOutcomes();         
    }
    
    @Override
    public void delNode(String nodeName) {
        // Remove outcomes
        for(int i=0;i<outcomes.size();i++) {
            Outcome outcome = outcomes.get(i);
            if(outcome.getNodeName().equals(nodeName)) 
                outcomes.remove(i);
        }        
        super.delNode(nodeName);        
    }
    
    public void addOutcome(String nodeName, String outcomeLabel) {
        if(isNode(nodeName)) {
            Outcome outcome = new Outcome(nodeName,outcomeLabel);
            outcomes.add(outcome);
        }               
    }
    
    public void delOutcome(String nodeName, String outcomeLabel) {
        for(int i=0;i<outcomes.size();i++) {
            Outcome outcome = outcomes.get(i);
            if(
                outcome.getNodeName().equals(nodeName) &&
                outcome.getNodeValue().equals(outcomeLabel)                    
            ) outcomes.remove(i);
            return;
        }
    }
    
    public boolean isOutcome(String nodeName, String outcomeLabel) {
        for(int i=0;i<outcomes.size();i++) {
            Outcome outcome = outcomes.get(i);
            if(
                outcome.getNodeName().equals(nodeName) &&
                outcome.getNodeValue().equals(outcomeLabel)                    
            ) return true;
        }
        return false;
    }
    
    public void listOutcomes(String nodeName) {
        for(int i=0;i<outcomes.size();i++) {
            Outcome outcome = outcomes.get(i);
            if(outcome.getNodeName().equals(nodeName))
                System.out.println(outcome.getNodeValue());
        }
    }    
    
    public void sortOutcomes() {
        Collections.sort(outcomes, Outcome.ValueComparator);
        Collections.sort(outcomes, Outcome.NodeComparator);        
    }
    
    public int numOutcomes(String nodeName) {
        int countOutcomes = 0;
        for(int i=0;i<outcomes.size();i++) {
            Outcome outcome = outcomes.get(i);
            if(outcome.getNodeName().equals(nodeName))
                countOutcomes++;
        }
        return countOutcomes;
    }    
    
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
    
    public void print() {
        for(int i=0;i<edges.size();i++) {
            Edge edge = edges.get(i);
            
            // Get list of outcomes for from node of edge
            String outcomesFrom = "", outcomesTo = "";
            int numOFrom = 0, numOTo = 0;
            int fromLimit = numOutcomes(edge.getFromNode());
            int toLimit = numOutcomes(edge.getToNode());
            for(int j=0;j<outcomes.size();j++) {
                Outcome outcome = outcomes.get(j);                
                if(outcome.getNodeName().equals(edge.getFromNode())) {
                    outcomesFrom += outcome.getNodeValue();
                    if(numOFrom<fromLimit-1)
                        outcomesFrom += ",";
                    numOFrom++;
                }
                if(outcome.getNodeName().equals(edge.getToNode())) {
                    outcomesTo += outcome.getNodeValue();
                    if(numOTo<toLimit-1)
                        outcomesTo += ",";
                    numOTo++;
                }                
            }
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
