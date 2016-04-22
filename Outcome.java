package bayesiannetworktest;

import java.util.Comparator;


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author default
 */
public class Outcome {
    private String nodeName;
    private String nodeValue;
    
    Outcome(String nodeName, String outcome) {
        this.nodeName = nodeName;
        this.nodeValue = outcome;
    }

    /**
     * @return the nodeName
     */
    public String getNodeName() {
        return nodeName;
    }

    /**
     * @return the outcome
     */
    public String getNodeValue() {
        return nodeValue;
    }

    /**
     * @param nodeName the nodeName to set
     */
    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    /**
     * @param nodeValue the outcome to set
     */
    public void setNodeValue(String nodeValue) {
        this.nodeValue = nodeValue;
    }


    @Override
    public String toString() {
        return nodeName+"-"+nodeValue;
    }
    
    
    public static Comparator<Outcome> NodeComparator = new Comparator<Outcome>() {
        @Override
        public int compare(Outcome o1, Outcome o2) {
            return o1.getNodeName().compareTo(o2.getNodeName()); 
        }
    };

    public static Comparator<Outcome> ValueComparator = new Comparator<Outcome>() {
        @Override
        public int compare(Outcome o1, Outcome o2) {
            return o1.getNodeValue().compareTo(o2.getNodeValue()); 
        }
    };    
    
}
