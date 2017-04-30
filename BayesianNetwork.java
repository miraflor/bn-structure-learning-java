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
    
    
    // Remove edge with least MutualInformation until graph no longer cycles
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
        System.out.println("\n"+graphDesc);
        while(graphWillCycle(graphDesc)) {            
            int n = nodes.size(), slice = 0, start = 1, position = 0, 
                cSize = graphDesc.length(), splice = n-1, j = 0;
            double[] MI = new double[n*(n-1)/2]; // will be gone
            List<String> x = new ArrayList<>(); // will be gone
            List<String> y = new ArrayList<>(); // will be gone
            char[] charArray = graphDesc.toCharArray();
            double lowestMI = Double.POSITIVE_INFINITY;
            
            do {                
                CharSequence edgeList = graphDesc.subSequence(slice, slice+splice);             
                for(int i=0;i<edgeList.length();i++) {
                    int edge = Integer.parseInt(edgeList.charAt(i)+"");
                    String x_ = nodes.get(start-1).getName();
                    String y_ = nodes.get(start+i).getName();                    
                    x.add(x_); // will be gone
                    y.add(y_); // will be gone
                    
                    // Get least MutualInformation
                    // Set position = position of x,y with least MutualInformation
                    double MI_ = Double.POSITIVE_INFINITY;
                    if(edge!=0) MI_ = MutualInformation(x_,y_);
                    if(lowestMI>MI_) {
                        lowestMI = MI_;
                        position = j;
                    }
                    MI[j] = MI_; // will be gone     
                    j++;
                }
                start++;
                slice += splice;
                splice--;            
            } while(slice<cSize);           
            
            //if(charArray[position]!='0') {
                System.out.println();
                for(int k=0;k<MI.length;k++)
                   System.out.println("x["+k+"]="+x.get(k)+", y["+k+"]="+y.get(k)+", MI["+k+"]="+MI[k]);
                System.out.println("Position with lowest MI is "+position+" with MI="+lowestMI);
                System.out.println("Chosen position between 0 and "+charArray.length+": "+position);
                System.out.println("Original character is "+charArray[position]);
                charArray[position] = '0';
                graphDesc = new String(charArray); 
                System.out.println("Attempt: "+graphDesc);
            //}
        }
        
        return graphDesc;
    }
    
    public double MutualInformation(String x, String y) {
        double mutualInf = 0.0;
        double n = (double)data.countEvents();
        //System.out.println();
        //System.out.println("Permutation for "+x+", and "+y+":");
        List<List<String>> perm = data.getPermutationString(x+","+y);
        for(List<String> p : perm) {
            double p_x = data.countEvents(p.get(0))/n;
            double p_y = data.countEvents(p.get(1))/n;
            double p_xy = data.countEvents(p.get(0)+","+p.get(1))/n;
            double MI_xy = p_xy*Math.log(p_xy/(p_x*p_y));
            mutualInf += MI_xy;
            /*
            System.out.print(p.get(0)+" has probability "+p_x+", ");
            System.out.print(p.get(1)+" has probability "+p_y+", ");
            System.out.print(p.get(0)+" and "+p.get(1)+" has probability "+p_xy);
            System.out.print("\n");
            */
            //System.out.println(p.get(0)+" and "+p.get(1)+" has MI="+MI_xy);
        }
        
        return mutualInf;
    }
}
