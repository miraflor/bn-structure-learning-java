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
    private String rowName = "";
    private String colName = "";    
    private final List<List<Outcome>> rows;
    private final List<List<Outcome>> cols;    
    private final int[][] freqTable;
   
    /**
     *
     * @param rowName
     * @param colName
     * @param rows
     * @param cols
     * @param freqTable
     */
    public FreqTable(
        String rowName,
        String colName,
        List<List<Outcome>> rows,
        List<List<Outcome>> cols, 
        int[][] freqTable
    ) {
        this.rowName = rowName;
        this.colName = colName;
        this.rows = rows;
        this.cols = cols;
        this.freqTable = freqTable;        
    }


    /**
     * @return the rowName
     */
    public String getRowName() {
        return rowName;
    }

    /**
     * @return the number of rows
     */
    public int getRowSize() {
        return rows.size();
    }    
    
    /**
     * @return the colName
     */
    public String getColName() {
        return colName;
    }

    /**
     * @return the number of cols
     */
    public int getColSize() {
        return cols.size();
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
        int rowSize = rows.size()>0 ? rows.size() : 1;
        int colSize = cols.size()>0 ? cols.size() : 1;        
        for(int i=-1;i<rowSize;i++) {
            for(int j=-1;j<colSize;j++) {
                if(i<0 && j<0) {
                    System.out.print("Table: \t");
                }
                else if(i<0) {
                    //System.out.print("Col "+(j+1)+"\t");
                    String colName = "[ ";
                    if(j<cols.size()) {
                        List<Outcome> col = cols.get(j);
                        for(Outcome outcome : col)
                            colName += outcome.getName()+"="+outcome.getValue()+" ";
                    } else colName +="Total ";
                    colName += "]\t";
                    System.out.print(colName);
                    
                }
                else if(j<0) {
                    //System.out.print("Row "+(i+1)+"\t");
                    String rowName = "[ ";
                    if(i<rows.size()) {
                        List<Outcome> row = rows.get(i);
                        for(Outcome outcome : row)
                            rowName += outcome.getName()+"="+outcome.getValue()+" ";
                    } else rowName +="Total ";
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
    
    public void marginalize() {
        
    }
}
