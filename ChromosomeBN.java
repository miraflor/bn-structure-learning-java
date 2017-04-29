/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.Comparator;

/**
 *
 * @author default
 */
public class ChromosomeBN {
    String encoding;
    double score;
    int rank;

    public ChromosomeBN(String candidate, double score) {
        this.encoding = candidate;
        this.score = score;                
    }
    
    public static Comparator<ChromosomeBN> ScoreComparator = new Comparator<ChromosomeBN>() {
        @Override
        public int compare(ChromosomeBN bn1, ChromosomeBN bn2) {
            //return bn1.score < bn2.score ? -1 : bn1.score == bn2.score ? 0 : 1;
            return bn1.score > bn2.score ? -1 : bn1.score == bn2.score ? 0 : 1;
        }
    };
    
    public static Comparator<ChromosomeBN> RankComparator = new Comparator<ChromosomeBN>() {
        @Override
        public int compare(ChromosomeBN bn1, ChromosomeBN bn2) {
            return bn1.rank < bn2.rank ? -1 : bn1.rank == bn2.rank ? 0 : 1;
        }
    };
}
