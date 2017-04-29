/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.List;

/**
 *
 * @author default
 */
public class BNBayesianScorer {
        
    public double BDScore(BayesianNetwork b1, BayesianNetwork b2, double ESS) {
        List<FreqTable> freqTables1 = b1.getFreqTables();
        List<FreqTable> freqTables2 = b2.getFreqTables();
        
        double score = 0, p1, p2; 
        int r, q, N_ij;
                
        for(FreqTable f : freqTables1) {
            r = f.getRowSize();
            q = f.getColSize();
            int N_i[][] = f.getFreqTable();
            for(int j=0;j<q;j++) {
                N_ij = 0;
                for(int k=0;k<r;k++) {
                    p2 = ESS/(r*q);                   
                    p1 = N_i[k][j] + p2;
                    score += lnGamma.f(p1)-lnGamma.f(p2);
                    N_ij += N_i[k][j];
                }
                p1 = ESS/q;
                p2 = N_ij+p1; 
                score += lnGamma.f(p1)-lnGamma.f(p2);
            }
        }
        
        return score;
    }

    public double BDeuScore(String adjacency, Database data, double ESS) {
        BayesianNetwork b = new BayesianNetwork(data);
        //b.buildGraph(adjacency);
        b.buildDAG(adjacency);        
        return BDeuScore(b,ESS);
    }
    
    public double BDeuScore(BayesianNetwork b, double ESS) {
        List<FreqTable> freqTables = b.getFreqTables();
        
        double score = 0, p1, p2; 
        int r, q, N_ij;
                
        for(FreqTable f : freqTables) {
            r = f.getRowSize();
            q = f.getColSize();
            int N_i[][] = f.getFreqTable();
            for(int j=0;j<q;j++) {
                N_ij = 0;
                for(int k=0;k<r;k++) {
                    p2 = ESS/(r*q);                   
                    p1 = N_i[k][j] + p2;
                    score += lnGamma.f(p1)-lnGamma.f(p2);
                    N_ij += N_i[k][j];
                }
                p1 = ESS/q;
                p2 = N_ij+p1; 
                score += lnGamma.f(p1)-lnGamma.f(p2);
            }
        }
        
        return score;
    }
    
    public double K2Score(String adjacency, Database data) {
        BayesianNetwork b = new BayesianNetwork(data);
        b.buildGraph(adjacency);        
        return K2Score(b);
    }
    
    public double K2Score(BayesianNetwork b) {
        List<FreqTable> freqTables = b.getFreqTables();
        
        double score = 0;
        int r, q, N_ij;
                
        for(FreqTable f : freqTables) {
            r = f.getRowSize();
            q = f.getColSize();
            int N_i[][] = f.getFreqTable();
            for(int j=0;j<q;j++) {
                N_ij = 0;
                for(int k=0;k<r;k++) {
                    score += lnGamma.f(N_i[k][j]-1.0);
                    N_ij += N_i[k][j];
                }
                score += lnGamma.f(r)-lnGamma.f(N_ij+r);
            }
        }
        
        return score;
    }
   

}
