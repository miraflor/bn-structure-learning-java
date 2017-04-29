/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author default
 */
public class GAforBN {
    private final Database data;
    private final BNBayesianScorer scorer;
    private final List<ChromosomeBN> population;

    GAforBN(Database data) {
        this.data = data;
        scorer = new BNBayesianScorer();
        population = new ArrayList<>();
    }
    
    public void initPopulation(int popNum) {
        int n = data.getVariables().size();  
        int cLen = n*(n-1)/2;
        for(int i=0;i<popNum;i++) {
            String adjacency = "";
            do {
                adjacency = "";                
                for(int j=0;j<cLen;j++) {
                    double rand = Math.random();                    
                    String edge;
                    if(rand<=(1.0/3.0)) edge = "0";
                    else if(rand>(2.0/3.0)) edge = "2";
                    else edge = "1";
                    adjacency += edge;
                }
                boolean found = false;
                for(ChromosomeBN bn : population) {
                    if(adjacency.equals(bn.encoding)) {
                        found = true;
                        break;
                    }                    
                }
                if(!found) break;
                System.out.println(adjacency+" is "+found);
            } while(true);
            population.add(createChromosome(adjacency));
        }
        updateRanking();
    }
    
    private ChromosomeBN createChromosome(String chromosome) {
        BayesianNetwork b = new BayesianNetwork(data);
        String repairedAdjacency = b.buildProperBN(chromosome);
        double score = scorer.BDeuScore(b,0.1);
        ChromosomeBN bn = new ChromosomeBN(repairedAdjacency,score);
        return bn;        
    }
    
    public double averageScore() {
        double total = 0;
        for(ChromosomeBN bn : population)
            total += bn.score;
        return total/population.size();
    }
    
    public double stdevScore() {
        double mean = averageScore(), SSE = 0.0;
        for(ChromosomeBN bn : population)
            SSE += Math.pow(bn.score-mean,2);
        return Math.pow(SSE,0.5);
    }

    public double bestScore() {
        double max = Double.NEGATIVE_INFINITY;
        for(ChromosomeBN bn : population)
            if(bn.score>max) max = bn.score;
        return max;
    }    
        
    public double worstScore() {
        double min = Double.POSITIVE_INFINITY;
        for(ChromosomeBN bn : population)
            if(bn.score<min) min = bn.score;
        return min;
    }
    
    private void updateRanking() {
        Collections.sort(population, ChromosomeBN.ScoreComparator);
        int rank = 1;
        for(ChromosomeBN bn : population) {
            bn.rank = rank;
            rank++;
        }
    }
    
    private String[] onePointCrossOver(String parent1, String parent2) {
        String[] children = new String[2];
        children[0] = "";
        children[1] = "";
        int crossoverPt = (int)Math.floor(Math.random()*parent1.length());
        for(int i=0;i<parent1.length();i++) {
            if(i<crossoverPt) {
                children[0] += parent1.charAt(i);
                children[1] += parent2.charAt(i);
            } else {
                children[0] += parent2.charAt(i);
                children[1] += parent1.charAt(i);                
            }
        }
        return children;
    }
    
    private String mutate(String chromosome, double probability) {
        String newChromosome = "";
        for(int i=0;i<chromosome.length();i++) {
            boolean flip = Math.random()<probability;            
            if(!flip) newChromosome += chromosome.charAt(i);
            /*
            else if(chromosome.charAt(i)=='1') newChromosome += '0';
            else newChromosome += '1';
            */
            else {
                int cInt = Integer.parseInt(chromosome.charAt(i)+"");
                newChromosome += Math.random()>0.5? (cInt+1)%3 : (cInt+2)%3;
            }
        }        
        return newChromosome;
    }

    public double diversity() {
        double diversity = 0.0, k = 0.0;
        double length = (double)population.get(0).encoding.length();
        for(int i=0;i<population.size();i++) {
            for(int j=i+1;j<population.size();j++) {
                double ld = editDistance(population.get(i).encoding, population.get(j).encoding);
                diversity += ((length-ld)/length);
                k++;
            }
        }
        return diversity/k;
    }
    

    // Example implementation of the Levenshtein Edit Distance
    // See http://rosettacode.org/wiki/Levenshtein_distance#Java
    // From http://stackoverflow.com/questions/955110/similarity-string-comparison-in-java
    public static int editDistance(String s1, String s2) {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        int[] costs = new int[s2.length() + 1];
        
        for (int i=0;i<=s1.length();i++) {
            int lastValue = i;
            for (int j=0;j<=s2.length();j++) {
                if (i==0) costs[j] = j;
                else {
                    if (j>0) {
                        int newValue = costs[j - 1];
                        if (s1.charAt(i-1) != s2.charAt(j - 1))
                          newValue = Math.min(Math.min(newValue, lastValue),
                              costs[j]) + 1;
                        costs[j - 1] = lastValue;
                        lastValue = newValue;
                    }
                }
            }
            
            if (i>0) costs[s2.length()] = lastValue;
        }
        return costs[s2.length()];
    }

    
    public void runEvolution(int popNum, double mutationRate) {
        initPopulation(popNum);
        int iterations = 200, n;
        
        for(int i=0;i<iterations;i++) {   
            System.out.println("Iteration "+i+" (n="+population.size()+")");
            System.out.println("--- Average score = "+averageScore());
            System.out.println("--- Worst score = "+worstScore());
            System.out.println("--- Best score = "+bestScore());
            System.out.println("--- Standard Deviation = "+stdevScore());            
            System.out.println("--- Diversity = "+diversity());
            
            // Select parents from the population.
            n = population.size();            
            List<String> parents = new ArrayList<>();
            for(ChromosomeBN bn : population) {
                if(Math.random()>2*bn.rank/(n*(n+1)))
                parents.add(bn.encoding);
            }
            
            // Produce children from the selected parents.
            List<String> children = new ArrayList<>();
            for(int j=0;j<n/2;j++) {
                String parent1 = parents.get(j), parent2 = parents.get(n-j-1);                     
                String[] offspring = onePointCrossOver(parent1,parent2);
                children.add(offspring[0]);
                children.add(offspring[1]);
            }            
                        
            // Mutate the individuals.
            List<ChromosomeBN> mutantChromosomes = new ArrayList<>();
            for(String child : children) {
                String mutant = mutate(child,mutationRate);                
                mutantChromosomes.add(createChromosome(mutant));
            }
            
            // Extend the population by adding the children to it.
            population.addAll(mutantChromosomes);
            
            // Reduce the extended population.            
            updateRanking();
            Iterator<ChromosomeBN> chromosomeIt = population.iterator();
            while (chromosomeIt.hasNext()) {                
                ChromosomeBN bn = chromosomeIt.next();
                if(bn.rank>n) chromosomeIt.remove();
            }
            
        }
        
        String bestChromosome = population.get(0).encoding;
        BayesianNetwork bestBN = new BayesianNetwork(data);
        bestBN.buildDAG(bestChromosome);
        bestBN.listEdges();      
        System.out.println(bestBN.graphWillCycle(bestChromosome));
        
        //for(int i=0;i<population.size();i++) 
        //    System.out.println(population.get(i)+" with score "+scores.get(i));

    }

    public void listPop() {
        for(ChromosomeBN bn : population)
            System.out.println(bn.encoding+" has score "+bn.score+" and rank "+bn.rank);
    }
    
    
}
