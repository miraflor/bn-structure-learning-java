/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

/**
 *
 * @author default
 */
public class BayesianNetworkTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
        BayesianNetwork bn = new BayesianNetwork();
        bn.addNode("A");
        bn.addNode("B");
        bn.addNode("C");
        
        bn.addOutcome("A","a1");
        bn.addOutcome("A","a2");
        bn.addOutcome("A","a3");
        bn.addOutcome("B","b1");
        bn.addOutcome("B","b2");
        //bn.listOutcomes("A");
        bn.addEdge("A","B");
        bn.addEdge("C","B");
        //bn.listNodes();
        //bn.listEdges();
        //bn.print();
        //bn.delNode("C");
        //bn.print();
        BayesianNetwork bn1 = new BayesianNetwork();
        try {
            bn1 = new BayesianNetwork("D:/data_bn.csv");
        } catch(Exception e) {
            System.out.println("Error reading file.");
        }
        
        //bn1.listOutcomes("A");
        bn1.addEdge("A","C");
        bn1.addEdge("B","C");
        bn1.addEdge("C","D");
        bn1.addEdge("D","E");
        bn1.print();
        //System.out.println(bn1.getParentsOf("C"));
        
        bn1.initFreqTable();
        bn1.printFreqTable();
        
        bn1.delNode("C");
        bn1.print();
        bn1.initFreqTable();
        bn1.printFreqTable();
        */
        
        //BayesianNetwork coral = new BayesianNetwork("D:/coral_bn.csv");
        BayesianNetwork coral = new BayesianNetwork();
        try {
            coral = new BayesianNetwork("D:/coral_bn.csv");
        } catch(Exception e) {
            System.out.println(e);
        }

        coral.addEdge("Algae","Coral");
        coral.addEdge("Algae","Crustacean");
        coral.addEdge("Cyanobacteria","Coral");
        coral.addEdge("Cyanobacteria","Coral");
        coral.addEdge("Echinoderm","Coral");
        coral.addEdge("Coral","Hydrozoan");
        coral.addEdge("Hydrozoan","Crustacean");
        coral.addEdge("Hydrozoan","Coral");
        coral.print();
        System.out.println();
        coral.initFreqTable();
        //coral.printFreqTable();
        

    }


}
