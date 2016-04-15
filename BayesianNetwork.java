/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.io.IOException;
import java.util.ArrayList;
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
                Outcome outcome = new Outcome(vars[i],row[i]);
                outcomes.add(outcome);
            }     
            
            
        }
        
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
                outcome.getOutcome().equals(outcomeLabel)                    
            ) outcomes.remove(i);
            return;
        }
    }
    
    public FreqTable genFreqTable(String nodeName) {        
        return new FreqTable(nodeName, getParentsOf(nodeName), outcomes, database);
    }
    
    public void reloadFreqTable() {
        frequencies = new ArrayList<FreqTable>();
        for(int i=0;i<nodes.size();i++) {
            FreqTable f = genFreqTable(nodes.get(i).getNodeName());
            frequencies.add(f);
        }
    }
}
