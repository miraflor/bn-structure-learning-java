package bayesiannetworktest;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


/**
 *
 * @author default
 */
public class Edge {
    private String fromNodeName;
    private String toNodeName;
    private double weight = 0;
    
    Edge(String fromNodeName, String toNodeName) {
        this.fromNodeName = fromNodeName;
        this.toNodeName = toNodeName;
    }

    /**
     * @param fromNodeName the fromNodeName to set
     */
    public void setFromNode(String fromNodeName) {
        this.fromNodeName = fromNodeName;
    }

    /**
     * @param toNodeName the toNodeName to set
     */
    public void setToNode(String toNodeName) {
        this.toNodeName = toNodeName;
    }

    /**
     * @param weight the weight to set
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    /**
     * @return the fromNodeName
     */
    public String getFromNode() {
        return fromNodeName;
    }

    /**
     * @return the toNodeName
     */
    public String getToNode() {
        return toNodeName;
    }

    /**
     * @return the weight
     */
    public double getWeight() {
        return weight;
    }

    
}
