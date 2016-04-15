package bayesiannetworktest;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author default
 */
public class Data {
    protected List<String[]> table;
    protected String[] variables;
    
    public Data(String path) throws IOException {
        this.table = new ArrayList<String[]>();
        FileReader fr = new FileReader(path);
        BufferedReader textReader = new BufferedReader(fr);
        
        // Get row names
        String line = textReader.readLine();
        this.variables = line.split(",");       
        
        // Get the rest of the database
        while((line = textReader.readLine()) != null) {
            String[] row = line.split(",");
            table.add(row);
        }
    }   

    /**
     * @return the database
     */
    public List<String[]> getTable() {
        return table;
    }

    /**
     * @return the variables
     */
    public String[] getVariables() {
        return variables;
    }

    public int getCol(String varName) {
        for(int i=0;i<variables.length;i++)
            return i;
        return -1;
    }
    
}
