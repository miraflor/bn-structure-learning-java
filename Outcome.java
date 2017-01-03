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
    private String variableName;
    private String valueName;
    
    Outcome(String variableName, String valueName) {
        this.variableName = variableName;
        this.valueName = valueName;
    }

    /**
     * @return the variableName
     */
    public String getName() {
        return variableName;
    }

    /**
     * @return the outcome
     */
    public String getValue() {
        return valueName;
    }

    /**
     * @param variableName the variableName to set
     */
    public void setName(String variableName) {
        this.variableName = variableName;
    }

    /**
     * @param valueName the outcome to set
     */
    public void setValue(String valueName) {
        this.valueName = valueName;
    }


    @Override
    public String toString() {
        return variableName+"-"+valueName;
    }
    
    
    public static Comparator<Outcome> NameComparator = new Comparator<Outcome>() {
        @Override
        public int compare(Outcome o1, Outcome o2) {
            return o1.getName().compareTo(o2.getName()); 
        }
    };

    public static Comparator<Outcome> ValueComparator = new Comparator<Outcome>() {
        @Override
        public int compare(Outcome o1, Outcome o2) {
            return o1.getValue().compareTo(o2.getValue()); 
        }
    };    
    
}
