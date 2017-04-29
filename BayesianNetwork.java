/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


/**
 * Bayesian Network
 * @author default
 */
public class BayesianNetwork extends DAG {
    // Database is public so it is accessible from outside, for convenience
    public Database data;
    private List<FreqTable> freqTables;

    BayesianNetwork() {
        super();
        data = new Database();
        data.setName("Database for unknown BN.");
        freqTables = new ArrayList<>();
    }

    BayesianNetwork(String path) {
        super();
        data = new Database(path);
        freqTables = new ArrayList<>();        
        List<Variable> vars = data.getVariables();
        for(Variable var : vars)
            addNode(var.getName());
    } 

    BayesianNetwork(Database data) {
        super();
        this.data = data;
        freqTables = new ArrayList<>();        
        List<Variable> vars = data.getVariables();
        for(Variable var : vars)
            addNode(var.getName());
    } 
    
    // Problem: Useless since variables do not exist in an empty database
    BayesianNetwork(String[] variables) {
        this();
        data = new Database();
        data.setName("Database for unknown BN.");
        for(String variable : variables) {
            data.addVariable(variable);
            addNode(variable);
        }
        freqTables = new ArrayList<>();
    }    
    
    @Override
    public void addNode(String nodeName) {
        if(data.isVariable(nodeName))
            super.addNode(nodeName);
    }
    
    @Override
    public void delNode(String nodeName) {
        if(data.isVariable(nodeName))
            super.delNode(nodeName);        
    }  
    
    public void refreshFreqTables() {
        // Empty freqTable
        freqTables.clear();
        // First get all parent relations
        // For each parent relations
        //      Generate FreqTable        
        
        for(Node node : nodes) {
            List<String> parents = getParentsOf(node.getName());
            //if(parents.size()>0) {
                String parentList = "";
                for(String parent : parents) {
                    parentList += parent+",";
                }
                freqTables.add(data.genFreqTable(node.getName(), parentList));
            //}
        }
        
    }
    
    @Override
    public void listNodes() {
        for(Node node : nodes) {
            List<String> outcomes = data.getUniqueOutcomesFor(node.getName());            
            String o = "";            
            int size = outcomes.size();
            for(int j=0;j<size;j++) {                
                o += outcomes.get(j);
                if(j<size-1) o += ",";
            }
            System.out.println(node.getName()+" {"+o+"}");
        }
    }
    
    @Override
    public void listEdges() {
        for(int i=0;i<edges.size();i++) {
            Edge edge = edges.get(i);
            
            // Get list of outcomes for from node of edge
            String outcomesFrom = "", outcomesTo = "";
            int numOFrom = 0, numOTo = 0, size;
            
            List<String> outcomesFromNode = data.getUniqueOutcomesFor(edge.getFromNode());
            List<String> outcomesToNode = data.getUniqueOutcomesFor(edge.getToNode());            

            size = outcomesFromNode.size();
            for(int j=0;j<size;j++) {                
                outcomesFrom += outcomesFromNode.get(j);
                if(j<size-1) outcomesFrom += ",";
            }            
            size = outcomesToNode.size();
            for(int j=0;j<size;j++) {                
                outcomesTo += outcomesToNode.get(j);
                if(j<size-1) outcomesTo += ",";
            }
            
            String report = "";
            report += edge.getFromNode();
            report += " {"+outcomesFrom+"} -> ";            
            report += edge.getToNode();
            report += " {"+outcomesTo+"}";
            System.out.println(report);
        }
    }
    
    public void printFreqTables() {
        refreshFreqTables();
        for(FreqTable f : freqTables) {
            System.out.println();
            f.print();
        }
        System.out.println();
    }
    
    public List<FreqTable> getFreqTables() {
        refreshFreqTables();
        return freqTables;
    }

    public String buildProperBN(String adjacency) {
        String repairedAdjacency = repairGraph(adjacency);
        buildDAG(repairedAdjacency);
        return repairedAdjacency;
    }
    
    
    // Remove edge with least MI until graph no longer cycles
    public String repairGraph(String adjacency) {
        String graphDesc = adjacency;
        /*
        while(graphWillCycle(graphDesc)) {
            char[] charArray = graphDesc.toCharArray();
            int position = ThreadLocalRandom.current().nextInt(0, charArray.length);
            charArray[position] = '0';
            graphDesc = new String(charArray);            
        }
        */
        while(graphWillCycle(graphDesc)) {
            char[] charArray = graphDesc.toCharArray();
            int 
                cSize = graphDesc.length(), splice = nodes.size()-1, 
                slice = 0, start = 1, position = 0;
            
            do {
                String x = nodes.get(start-1).getName();
                CharSequence edgeList = adjacency.subSequence(slice, slice+splice);             
                for(int i=0;i<edgeList.length();i++) {
                    int edge = Integer.parseInt(edgeList.charAt(i)+"");
                    if(edge>=1) {                    
                        String y = nodes.get(start+i).getName();
                        // Then compute for MI(x,y)                        
                    }                
                }
                start++;
                slice += splice;
                splice--;            
            } while(slice<cSize);           
            
            // Get least MI
            // Set position = position of x,y with least MI
            
            charArray[position] = '0';
            graphDesc = new String(charArray);            
        }
        
        return graphDesc;
    }
}
