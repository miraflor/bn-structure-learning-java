/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author default
 */
public class FreqTable {
    private Outcome[] rows;
    private Outcome[] cols;
    private int[][] cells;    
    private double[][] CPT;    
    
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
            String currOutcome = curr.getNodeValue();
            
            // If outcome involves node of interest, then add to uniqueRow if unique            
            if(currName.equals(nodeName)) {
                boolean found = false;
                for(int j=0;i<uniqueRow.size();j++) {
                    Outcome u = uniqueRow.get(j);
                    String uName = u.getNodeName();
                    String uOutcome = u.getNodeValue();                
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
                if(parentsName.get(j).equals(currName)) {
                    isParent = true;
                    break;                    
                }
            }
            if(isParent) {
                boolean found = false;
                for(int j=0;i<uniqueCol.size();j++) {
                    Outcome u = uniqueCol.get(j);
                    String uName = u.getNodeName();
                    String uOutcome = u.getNodeValue();                
                    if(uName.equals(currName)&&uOutcome.equals(currOutcome)) {
                        found = true;
                        break;
                    }
                }
                if(!found) uniqueCol.add(curr);       
            }
        }
        
        List<List<Outcome>> combinations = getPossibleCombinations(uniqueCol);
        System.out.println(combinations.toString());
        
        rows = new Outcome[uniqueRow.size()];
        rows = uniqueRow.toArray(rows);
        uniqueCol.add(0,new Outcome(null,null));
        cols = new Outcome[uniqueCol.size()];
        cols = uniqueCol.toArray(cols);
        //Arrays.sort(rows);
        //Arrays.sort(cols);
        cells = new int[rows.length][cols.length];
        for(int i=0;i<cells.length;i++) {
            for(int j=0;j<cells[i].length;j++)
                cells[i][j] = 0;   
        }        
        List<String[]> data = database.getTable();
        String[] vars = database.getVariables();
        
        // Generate frequency table
        
        // Find the column first of the variable that corresponds to nodeName
        int colNodeName = 0;
        while(colNodeName<vars.length) {
            if(vars[colNodeName].equals(nodeName)) {
                break;
            }                       
            colNodeName++;
        }
        if(colNodeName==vars.length) {
            System.out.println("Error");
            return;
        }
        
        // Comb through database
        for(int i=0;i<data.size();i++) {
            //System.out.println(i);
            String[] dataRow = data.get(i);
            
            // Find the appropriate row first (Note: row refers to table's row)
            int row = 0;
            while(row<rows.length) {
                Outcome currOutcome = rows[row];
                if(
                   currOutcome.getNodeName().equals(nodeName) &&
                   currOutcome.getNodeValue().equals(dataRow[colNodeName])
                ) break;
                else row++;
            }
            cells[row][0]++;
           
            // Now, increment cols[] whenever outcome was observed
            //for(String var: vars)                
            //    System.out.print(var+" ");
            //System.out.println(i);
            
            // Comb through dataRow
            for(int j=0;j<dataRow.length;j++) {
                String nodeReal = vars[j];
                String valReal = dataRow[j];
                
                // Search through list of cols
                int col = 1;
                while(col<cols.length) {
                    Outcome currOutcome = cols[col];
                    if(
                       currOutcome.getNodeName().equals(nodeReal) &&
                       currOutcome.getNodeValue().equals(valReal)
                    ) break;
                    else col++;
                }
                if(col<cols.length)
                    cells[row][col]++;
            }
        }
        
        int tot = 0;
        for(int i=0;i<rows.length;i++) {
            for(int j=0;j<cols.length;j++) {
                tot += cells[i][j];
            }
        }
        
        CPT = new double[rows.length][cols.length];
        for(int i=0;i<rows.length;i++) {
            for(int j=1;j<cols.length;j++) {
                CPT[i][j] = (double)cells[i][j]/tot;  
            }
        }
    }
    
    public void print() {
        if(cols.length/rows.length<3) {
            System.out.print("XXXXXXXXXXX\t");
            for(Outcome col : cols)
                System.out.print(col.toString()+"\t");
            System.out.println();
            for(int i=0;i<rows.length;i++) {
                System.out.print(rows[i].toString()+"\t");
                for(int j=0;j<cols.length;j++)
                    System.out.print(cells[i][j]+"\t");
                System.out.println();
            }
        } else {
            System.out.print("XXXXXXXXXXX\t");
            for(Outcome row : rows)
                System.out.print(row.toString()+"\t");
            System.out.println();
            for(int i=0;i<cols.length;i++) {
                System.out.print(cols[i].toString()+"\t");
                for(int j=0;j<rows.length;j++)
                    System.out.print(cells[j][i]+"\t");
                System.out.println();
            }            
            
            
        }
    }
    
    /**
     * @return the rows
     */
    public Outcome[] getRows() {
        return rows;
    }

    /**
     * @return the cols
     */
    public Outcome[] getColls() {
        return cols;
    }

    /**
     * @return the cells
     */
    public int[][] getCells() {
        return cells;
    }

    /**
     * @return the CPT
     */
    public double[][] getCPT() {
        return CPT;
    }

    public List<List<Outcome>> getPossibleCombinations(List<Outcome> parentOutcomes) {
        List<List<Outcome>> combinations = new ArrayList<List<Outcome>>();
        
        List<String> nodes = new ArrayList<String>();        
        for(int i=0;i<parentOutcomes.size();i++) {
            boolean found = false;
            String nodeName = parentOutcomes.get(i).getNodeName();
            for(int j=0;j<nodes.size();j++) {
                if(nodes.get(j).equals(nodeName)) {
                    found = true;
                    break;
                }
            }
            if(!found) nodes.add(nodeName);
        }
        
        List<List<String>> values = new ArrayList<List<String>>();
        for(int i=0;i<nodes.size();i++) {
            List<String> valueNode = new ArrayList<String>();
            for(int j=0;j<parentOutcomes.size();j++) {
                if(nodes.get(i).equals(parentOutcomes.get(j).getNodeName()))
                    valueNode.add(parentOutcomes.get(j).getNodeValue());
            }
            values.add(valueNode);
        }           
        
        //List<List<Integer>> bigList=Arrays.asList(Arrays.asList(1,2,3),Arrays.asList(3,4),Arrays.asList(5,6));
        //System.out.println(calculate(bigList));
        
        return permutate(combinations,nodes,values, 0);
    }

    public List<List<Outcome>> permutate (
        List<List<Outcome>> combinations,
        List<String> nodes, 
        List<List<String>> values,
        int i
    ) {
        System.out.println(i);
        if(i<nodes.size()) {
            if(combinations.size()==0) {
                for(int j=0;j<values.get(i).size();j++) {
                    List<Outcome> oList = new ArrayList<Outcome>();
                    Outcome o = new Outcome(nodes.get(i),values.get(i).get(j));
                    oList.add(o);
                    combinations.add(oList);                
                }
                System.out.println(combinations.toString());
                return permutate(combinations,nodes,values,i+1);
            } else {
                List<List<Outcome>> newComb = new ArrayList<List<Outcome>>();
                System.out.println("OLD "+newComb.toString());
                for(int j=0;j<values.get(i).size();j++) {
                    for(int k=0;k<combinations.size();k++) {
                        List<Outcome> oList = combinations.get(k);
                        System.out.println("O: "+oList.toString());
                        oList.add(new Outcome(nodes.get(i),values.get(i).get(j)));
                        System.out.println("E: "+oList.toString());
                        newComb.add(oList);
                    }
                    System.out.println();
                    System.out.println("N: "+newComb.toString());
                    System.out.println();
                }
                System.out.println("NEW "+newComb.toString());
                return permutate(newComb,nodes,values,i+1);
            }
        }
        return combinations;
    }
        
    public static List<List<Integer>> calculate(List<List<Integer>> input) {
        List<List<Integer>> result= new ArrayList<List<Integer>>();//

        if (input.isEmpty()) {  // If input is an empty list
            result.add(new ArrayList<Integer>());// then add empty list to the resultand return
            return result;
        } else {//here we have a non-empty list to process
            List<Integer> head = input.get(0);//get the first list as a head
            List<List<Integer>> tail= calculate(input.subList(1, input.size()));//recursion to calculate a tail list to calculate a tail list
            for (Integer h : head) {//we merge every head element with every tail list
                for (List<Integer> t : tail) {
                    List<Integer> resultElement= new ArrayList<Integer>();//here is a new element of our result list
                    resultElement.add(h);//firstly, add the head element to this tmp list
                    resultElement.addAll(t);//add all the element from the tail list
                    result.add(resultElement);
                }
            }
        }
        return result;
    }    
}
