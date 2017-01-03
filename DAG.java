/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bayesiannetworktest;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author default
 */
public class DAG extends DirectedGraph {
    @Override
    public void addEdge(String nodeFromName, String nodeToName) {
        super.addEdge(nodeFromName,nodeToName);
        if(hasCycle()) { 
            super.delEdge(nodeFromName,nodeToName);
            System.out.println("Adding edge ("+nodeFromName+"->"+nodeToName+") will result in a cycle.");
        }
    }
       
    public boolean hasCycle() {
        List<String> d_ = new ArrayList<String>();
        List<String> d = this.DFS(this, "A", d_);
        if(d.contains("&CYCLE&")) return true;
        else return false;        
    }
}
