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
public class Variable {
    protected String variableName;

    Variable(String variableName) {
        this.variableName = variableName;
    }

    /**
     * @param variableName the variableName to set
     */
    public void setName(String variableName) {
        this.variableName = variableName;
    }
    /**
     * @return the variableName
     */
    public String getName() {
        return variableName;
    }
}
