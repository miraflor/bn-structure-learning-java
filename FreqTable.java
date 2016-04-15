/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

/**
 *
 * @author default
 */
public class FreqTable {
    private Outcome[] rows;
    private Outcome[] cols;
    private int[][] cells;    
    
    FreqTable(
        String nodeName, 
        List<String> parentsName, 
        List<Outcome> outcomes,
        Data database
    ) {
        List<Outcome> uniqueRow = new ArrayList<Outcome>();
        List<Outcome> uniqueCol = new ArrayList<Outcome>();
        
        // Comb through list of all outcomes        
        for(int i=0;i<outcomes.size();i++) {
            Outcome curr = outcomes.get(i);
            String currName = curr.getNodeName();
            String currOutcome = curr.getOutcome();
            
            // If outcome involves node of interest, then add to uniqueRow if unique            
            if(currName.equals(nodeName)) {
                boolean found = false;
                for(int j=0;i<uniqueRow.size();j++) {
                    Outcome u = uniqueRow.get(j);
                    String uName = u.getNodeName();
                    String uOutcome = u.getOutcome();                
                    if(uName.equals(currName)&&uOutcome.equals(currOutcome)) {
                        found = true;
                        break;
                    }
                }
                if(!found) uniqueRow.add(curr);
            }
            
            // If outcome involves parent, then add to uniqueCol if unique   
            boolean isParent = false;
            for(int j=0;j<parentsName.size();j++) {
                parentsName.get(j).equals(currName);
                isParent = true;
                break;
            }
            if(isParent) {
                boolean found = false;
                for(int j=0;i<uniqueCol.size();j++) {
                    Outcome u = uniqueCol.get(j);
                    String uName = u.getNodeName();
                    String uOutcome = u.getOutcome();                
                    if(uName.equals(currName)&&uOutcome.equals(currOutcome)) {
                        found = true;
                        break;
                    }
                }
                if(!found) uniqueCol.add(curr);       
            }
        }
        
        rows = new Outcome[uniqueRow.size()];
        rows = uniqueRow.toArray(rows);
        cols = new Outcome[uniqueCol.size()];
        cols = uniqueCol.toArray(cols);
        cells = new int[rows.length][cols.length];
        Arrays.fill(cells, 0);
        List<String[]> data = database.getTable();
        
        // Generate frequency table
        
        // Comb through database
        for(int i=0;i<data.size();i++) {
            String[] tableRow = data.get(i);
            for(int j=0;j<rows.length;j++) {
                int nodeCol = database.getCol(rows[j].getNodeName());
                String actualNode = tableRow[nodeCol];
                for(int k=0;k<cols.length;k++) {
                    int parentCol = database.getCol(cols[k].getNodeName());
                    String actualParent = tableRow[parentCol];
                    
                    //rows[j].getOutcome();                    
                    //cols[k].getOutcome();
                }
            }
        }

    }
}
