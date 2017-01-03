/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Discrete Probability Distribution (DPDF)
 * @author default
 */
public class DPDF {
    protected List<Variable> variables;
    protected List<Outcome> outcomes;   
    protected Database database;

    DPDF() {
        this.variables = new ArrayList<Variable>();
        this.outcomes = new ArrayList<Outcome>();
    }

    DPDF(String[] variables) {
        this();
        for(String variable : variables)
           addVariable(variable);
    }
    
    DPDF(String path) {

    }
    
    public void loadData(String path) throws IOException {
        database = new Database(path);
        List<String[]> table = database.getTable();
        variables = database.getVariables();

        for (String var : variables)
            addVariable(var);
        
        for(String[] row : table) {
            
        }
        
        
    }



      

    
}
