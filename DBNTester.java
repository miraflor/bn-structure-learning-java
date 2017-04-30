/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author default
 */
public class DBNTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    ///*    
        DAG g = new DAG();
        g.addNode("A");
        g.addNode("B");
        g.addNode("C");
        g.addNode("D");
        g.addNode("E");        
        
        g.buildGraphLong("0110000110000010000100000");
        g.listEdges();
        System.out.println();        
        g.buildGraph("11000110000100010000");
        g.listEdges();
        System.out.println();
        g.buildDAG("2101100101");
        g.listEdges();
        System.out.println("Edges above for 2101100101");        
        //System.out.println(g.graphWillCycle("11110110000100110000"));
        
        
        //g.addEdge("A","B");
        //g.addEdge("B","A");
        //g.addEdge("B","D");
        //g.addEdge("A","E");
        //g.addEdge("A","C");
        //g.addEdge("B","E");
        //g.addEdge("E","A");
        //g.addEdge("D","A");
        //g.addEdge("A","D");


        System.out.println();
        
        //g.listNodes();
        //g.listEdges();
        
        //System.out.println("-----");        
        //g.delNode("C");
        //g.listNodes();
        //g.listEdges();
       
        //System.out.println("-----");        
        //g.delNode("A");
        //g.listNodes();
        //g.listEdges();
        
        System.out.println(); 
        System.out.println("-----");   
        System.out.println();         
        //List<String> d_ = new ArrayList<String>();
        //List<String> d = g.DFS(g, "A", d_);
        //System.out.println(d.contains("CYCLE"));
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
        
    /*
        BayesianNetwork b = new BayesianNetwork("D:/coral_bn.csv");
        //b.addEdge("Echinoderm","Fish");
        b.addEdge("Plant","Fish");
        b.addEdge("Fish","Scyphozoa");
        b.addEdge("Scyphozoa","Plant");
        b.addEdge("Plant","Scyphozoa");
        
        //System.out.println();
        //b.listNodes();
        System.out.println();
        b.listEdges();        
        b.printFreqTables();
        System.out.println();
        
        BNBayesianScorer scorer = new BNBayesianScorer();
        System.out.println(scorer.BDeuScore(b,1));
        //System.out.println(scorer.K2Score(b));
        //b.print();
    */
    
    
        BayesianNetwork b = new BayesianNetwork("D:/coral_bn_small.csv");
        b.listNodes();
        //System.out.println(b.graphWillCycle("211002000010011"));
        System.out.println(b.repairGraph("211002000010011"));
        System.out.println();
        
        Database c = new Database("D:/coral_bn.csv");
        GAforBN ga = new GAforBN(c);
        //List<String> oop = ga.initPopulation(100);
        //oop = ga.sortPopulation(oop);
        //List<Double> scores = ga.refreshScores(oop);
        //int[] ranking = ga.getRanking(oop);
        //for(int i=0;i<ranking.length;i++)
        //    System.out.println(oop.get(i)+" with score "+scores.get(i)+" has rank "+ranking[i]);

        //ga.initPopulation(100);
        //ga.listPop();
        //ga.runEvolution(100,0.05);

        //List<String> oop2 = ga.sortPopulation(oop);
        //for(String o : oop2)
        //    System.out.println(o);
        
        //ga.printPopulation();
        //double mutation_rate = 0.001;
        //for(int j=0;j<100;j++)
        //    System.out.println(ga.mutate("111111111111111111", 0.01));
        
        
        //String[] child = ga.onePointCrossOver("1111111111", "0000000000");        
        //System.out.println(child[0]+"_"+child[1]);
        
        //for(int i=0;i<100;i++) {
        //    System.out.println(Math.random()>0.5? (i+1)%3 : (i+2)%3);
        //}

        
        
        /*
        try {
            int in = System.in.read();
            System.out.println(in);
        } catch (IOException ex) {
            Logger.getLogger(DBNTester.class.getName()).log(Level.SEVERE, null, ex);
        }
        */
    }


}
