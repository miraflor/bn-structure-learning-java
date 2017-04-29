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
    private List<String> population;
    private List<Double> scores;
    private BNBayesianScorer scorer;
    private final Database data;

    GAforBN(Database data) {
        this.data = data;
        population = new ArrayList<>();
        scores = new ArrayList<>();
        scorer = new BNBayesianScorer();
    }
    
    public void initPopulation(int popNum) {
        population = new ArrayList<>();
        int n = data.getVariables().size();  
        //int cLen = n*(n-1);
        int cLen = n*(n-1)/2;
        for(int i=0;i<popNum;i++) {
            String chromosome;
            //BayesianNetwork b = new BayesianNetwork(data);
            do {
                chromosome = "";                
                for(int j=0;j<cLen;j++) {
                    double rand = Math.random();                    
                    String gene;
                    if(rand<=(1.0/3.0)) gene = "0";
                    else if(rand>(2.0/3.0)) gene = "2";
                    else gene = "1";
                    //String gene = Math.random()>0.5 ? "1" : "0";
                    chromosome += gene;
                }
                //if(b.graphWillCycle(chromosome)) {
                    // repair(chromosome);
                //} 
            } while(population.contains(chromosome));
            population.add(chromosome);  
        } 
    }
    
    private double score(String chromosome) {
        /*
        double score = 0.0;
        for(int i=0;i<chromosome.length();i++)
            if(chromosome.charAt(i)=='1')
                score++;
        return score;
        */
        return scorer.BDeuScore(chromosome, data, 0.1);
    }
    
    private void refreshScores() {
        scores.clear();
        for(String individual : population)
            scores.add(score(individual));
    }
    
    public double averageScore() {
        double total = 0;
        for(Double score : scores)
            total += score;
        return total/scores.size();
    }
    
    public double stdevScore() {
        double mean = averageScore(), SSE = 0.0;
        for(Double score : scores)
            SSE += Math.pow(score-mean,2);
        return Math.pow(SSE,0.5);
    }

    public double bestScore() {
        double max = Double.NEGATIVE_INFINITY;
        for(Double score : scores)
            if(score>max) max = score;
        return max;
    }    
        
    public double worstScore() {
        double min = Double.POSITIVE_INFINITY;
        for(Double score : scores)
            if(score<min) min = score;
        return min;
    }
    
    private int[] getRanking() {
        List<Integer> marked = new ArrayList<>();
        int[] ranking = new int[population.size()]; 
        int rank = 1;
        do {
            int maxPos = 0;
            double max = Double.NEGATIVE_INFINITY;
            for(int i=0;i<scores.size();i++) {
                if( !marked.contains(i) && max<scores.get(i) ) {
                    max = scores.get(i);
                    maxPos = i;
                }
            }
            marked.add(maxPos);
            ranking[maxPos] = rank;
            rank++;
        } while(rank<=population.size());
        return ranking;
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
        for(int i=0;i<population.size();i++) {
            for(int j=i+1;j<population.size();j++) {
                double distance = 0.0, length = (double)population.get(i).length();
                // Set distance to be distance of population.get(i) and population.get(j)
                double ld = editDistance(population.get(i), population.get(j));
                distance = (length-ld)/length;
                diversity += distance;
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

    
    public void runEvolution(int initPopulation, double mutationRate) {
        initPopulation(initPopulation);
        int iterations = 200, n;
        int[] rank;
        
        refreshScores();
        for(int i=0;i<iterations;i++) {   
            System.out.println("Iteration "+i+" (n="+population.size()+")");
            System.out.println("--- Average score = "+averageScore());
            System.out.println("--- Worst score = "+worstScore());
            System.out.println("--- Best score = "+bestScore());
            System.out.println("--- Standard Deviation = "+stdevScore());            
            System.out.println("--- Diversity = "+diversity());
            
            // Select parents from the population.
            n = population.size();
            rank = getRanking();
            List<String> parents = new ArrayList<>();
            for(int j=0;j<n;j++) {
                if(Math.random()>2*rank[j]/(n*(n+1)))
                    parents.add(population.get(j));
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
            List<String> mutants = new ArrayList<>();
            List<Double> mutantScore = new ArrayList<>();            
            for(String child : children) {
                String mutant = mutate(child,mutationRate);                
                mutants.add(mutant);
                mutantScore.add(score(mutant));
            }
            
            // Extend the population by adding the children to it.
            population.addAll(mutants);
            scores.addAll(mutantScore);
            
            // Reduce the extended population.            
            rank = getRanking();
            for(int j=0;j<rank.length;j++) {
                if(rank[j]>n) {
                    population.set(j,"MARKEDFORDELETION");
                    scores.set(j,Double.NEGATIVE_INFINITY);
                }
            }
            Iterator<String> popIt = population.iterator();
            while (popIt.hasNext()) {
                String individual = popIt.next();
                if(individual.equals("MARKEDFORDELETION"))
                    popIt.remove();
            }
            Iterator<Double> scoreIt = scores.iterator();
            while (scoreIt.hasNext()) {
                Double score = scoreIt.next();
                if(score.equals(Double.NEGATIVE_INFINITY))
                    scoreIt.remove();
            }
            
        }
        
        int best = 0;
        rank = getRanking();
        for(int i=0;i<rank.length;i++)
            if(rank[i]==1) {
                best = i;
                break;
            }
        
        String bestChromosome = population.get(best);
        BayesianNetwork bestBN = new BayesianNetwork(data);
        bestBN.buildDAG(bestChromosome);
        bestBN.listEdges();      
        System.out.println(bestBN.graphWillCycle(bestChromosome));
        
        //for(int i=0;i<population.size();i++) 
        //    System.out.println(population.get(i)+" with score "+scores.get(i));

    }

    
    
    
}
