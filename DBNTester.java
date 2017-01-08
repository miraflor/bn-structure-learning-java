/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author default
 */
public class DBNTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
        BN bn = new BN();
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
        //bn.print();*/
        //BN bn1 = new BN("D:/data_bn.csv");
        
        //bn1.listOutcomes("A");
        //bn1.addEdge("A","C");
        //bn1.addEdge("B","C");
        //bn1.addEdge("C","D");
        //bn1.addEdge("D","E");
        //bn1.addEdge("D","C");
        //bn1.print();
        //System.out.println(bn1.getParentsOf("C"));
        //bn1.listOutcomes("D");
        
        //System.out.println("--------------------");

        //bn1.initFreqTable();
        //bn1.printFreqTable();
        
        //bn1.delNode("C");
        //bn1.print();
        //bn1.initFreqTable();
        //bn1.printFreqTable();
        //FreqTable f = bn1.genFreqTable("C");
        /*
        BN coral = new BN("D:/coral_bn.csv");       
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
        */

        /*
        DAG g = new DAG();
        g.addNode("A");
        g.addNode("B");
        g.addNode("C");
        g.addNode("D");
        g.addNode("E");        
        
        g.addEdge("A","B");
        g.addEdge("B","C");
        g.addEdge("C","D");
        g.addEdge("B","E");
        g.addEdge("E","A");
        g.addEdge("D","B");
        
        g.listNodes();
        g.listEdges();
        
        //System.out.println("-----");        
        //g.delNode("C");
        //g.listNodes();
        //g.listEdges();
       
        //System.out.println("-----");        
        //g.delNode("A");
        //g.listNodes();
        //g.listEdges();
        
        System.out.println("-----");        
        List<String> d_ = new ArrayList<String>();
        List<String> d = g.DFS(g, "A", d_);
        System.out.println(d.contains("CYCLE"));
          */
///*
        Database p = new Database("D:/data_bn.csv");
        p.printVariables();
        p.printAllUniqueOutcomes();
        //System.out.println(p.countAllUniqueOutcomes());
        //System.out.println(p.countEvents("D=0,A=1,B=1"));
        //System.out.println(p.countEventsOR("D=0,A=1"));
        p.print();
        //p.delEvent("A=2,B=0,C=1,D=2,E=2");
        //p.delEvent("D=0");
        //p.delUniqueOutcome("D","0");
        //p.delVariable("B");
        //p.print();
        //p.printAllUniqueOutcomes();
        //p.addEvent("F=4,A=2");
        //p.print();
        p.printAllUniqueOutcomes();
        FreqTable bc = p.genFreqTable("A,B","C");
        bc.print();
        
        System.out.println("-----");        

        /*
        List<List<String>> Lists = new ArrayList<>();
        //X: [A, B, C] 
        //Y: [W, X, Y, Z]
        List<String> X = new ArrayList<>();
        List<String> Y = new ArrayList<>();
        List<String> Z = new ArrayList<>();
        X.add("A");
        X.add("B");
        X.add("C");
        Y.add("W");
        Y.add("X");
        Y.add("Y");
        Y.add("Z");
        Z.add("1");
        Z.add("2");
        Lists.add(X);
        Lists.add(Y);
        Lists.add(Z);
        ///*
        List<List<String>> Result = new ArrayList<>();        
        List<String> EmptyString = new ArrayList<>();     
        //p.permutate(Lists, Result, 0, EmptyString);
        //System.out.println("Givens: "+Arrays.deepToString(Result.toArray()));
        //*/
        ///*
        

        //System.out.println(Arrays.toString(p.getPermutationString("B,C,F").toArray()));
        //*/
  //*/      
  /*
        Database c = new Database("D:/coral_bn.csv");
        c.printVariables();
        c.printAllUniqueOutcomes();
        //c.print();
        System.out.println(c.countAllUniqueOutcomes());  
        System.out.println(c.countEvents("Crustacean=1,Sponge=0,Polychaete=1"));
        
        FreqTable EFPS = c.genFreqTable("Echinoderm,Fish", "Plant,Scyphozoa");
        EFPS.print();        
*/
    }


}
