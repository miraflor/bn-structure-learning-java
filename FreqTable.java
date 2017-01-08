/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.List;

/**
 *
 * @author default
 */
public class FreqTable {
    private List<List<Outcome>> rows;
    private List<List<Outcome>> cols;    
    private int[][] freqTable;

    public FreqTable(
        List<List<Outcome>> rows,
        List<List<Outcome>> cols, 
        int[][] freqTable
    ) {
        this.rows = rows;
        this.cols = cols;
        this.freqTable = freqTable;
    }
        
    /**
     * @return the rows
     */
    public List<List<Outcome>> getRows() {
        return rows;
    }

    /**
     * @return the cols
     */
    public List<List<Outcome>> getCols() {
        return cols;
    }

    /**
     * @return the freqTable
     */
    public int[][] getFreqTable() {
        return freqTable;
    }
 
    /**
     * print the freqTable
     */
    public void print() {
        for(int i=-1;i<rows.size();i++) {
            for(int j=-1;j<cols.size();j++) {
                if(i<0 && j<0) {
                    System.out.print("Table: \t");
                }
                else if(i<0) {
                    //System.out.print("Col "+(j+1)+"\t");
                    String colName = "[ ";
                    List<Outcome> col = cols.get(j);
                    for(Outcome outcome : col)
                        colName += outcome.getName()+"="+outcome.getValue()+" ";
                    colName += "]\t";
                    System.out.print(colName);                    
                }
                else if(j<0) {
                    //System.out.print("Row "+(i+1)+"\t");
                    String rowName = "[ ";
                    List<Outcome> row = rows.get(i);
                    for(Outcome outcome : row)
                        rowName += outcome.getName()+"="+outcome.getValue()+" ";
                    rowName += "]\t";
                    System.out.print(rowName);
                }
                else {
                    System.out.print(freqTable[i][j]+"\t");
                }
            }
            System.out.println();
        }
    }
    
}
