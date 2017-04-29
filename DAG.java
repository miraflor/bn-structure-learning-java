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
    /*@Override
    public void addEdge(String nodeFromName, String nodeToName) {
        super.addEdge(nodeFromName,nodeToName);
        if(hasCycle(nodeFromName)) { 
            super.delEdge(nodeFromName,nodeToName);
            //System.out.println("Adding edge ("+nodeFromName+"->"+nodeToName+") will result in a cycle.");
        }
    }*/

    public boolean willCycle(String nodeFromName, String nodeToName) {
        boolean willCycle = false;
        super.addEdge(nodeFromName,nodeToName);
        if(hasCycle(nodeFromName)) willCycle = true;
        super.delEdge(nodeFromName,nodeToName);
        return willCycle;
    }    
    
    public boolean hasCycle(String startNode) {
        List<String> d_ = new ArrayList<String>();
        List<Integer> o_ = new ArrayList<Integer>();
        List<String> d = DFS(this, startNode, d_, 0);
        if(d.contains("&CYCLE&")) return true;
        return false;
    }
    
    public boolean hasCycle() {
        for(Node node : nodes) {
            if(hasCycle(node.getName()))
                return true;
        }
        return false;
    }
    
    public List<String> DFS(
            DirectedGraph g, 
            String startNode, 
            List<String> discovered, 
            int currentOrder
    ) {
        discovered.add(startNode+"_"+currentOrder);
        List<String> children = getChildrenOf(startNode);
        currentOrder++;
        for(String child : children) {
            boolean found = false;
            int order = 0;
            for(String d: discovered) {
                if(d.contains(child)&&!d.contains("&CYCLE&")) {
                    found = true;
                    order = Integer.parseInt(d.substring(d.lastIndexOf("_")+1));
                    if(order<currentOrder) discovered.add("&CYCLE&");
                    break;
                }
            }
            if(!found) discovered = DFS(g,child,discovered,currentOrder);
        }
        return discovered;
    }   
    
    
    public boolean graphWillCycle(String adjacency) {
        int cSize = adjacency.length();
        int splice = nodes.size()-1, slice = 0, start = 1;        
        DAG testDag = new DAG();
        for(Node n : nodes) testDag.addNode(n.getName());    
        
        do {            
            String from = nodes.get(start-1).getName();
            CharSequence edgeList = adjacency.subSequence(slice, slice+splice);             
            for(int i=0;i<edgeList.length();i++) {
                int edge = Integer.parseInt(edgeList.charAt(i)+"");
                if(edge>=1) {                    
                    String to = nodes.get(start+i).getName();
                    if(edge==1) {
                        if(testDag.willCycle(from,to)) return true;
                        else testDag.addEdge(from,to);
                    }
                    else if(edge==2)  {
                        if(testDag.willCycle(to,from)) return true;
                        else testDag.addEdge(to,from);
                    }
                }                
            }
            start++;
            slice += splice;
            splice--;            
        } while(slice<cSize);
        
        return false;
    }

    public void buildDAG(String adjacency) {
        edges.clear();
        int cSize = adjacency.length();
        int splice = nodes.size()-1, slice = 0, start = 1;
        do {
            String from = nodes.get(start-1).getName();
            CharSequence edgeList = adjacency.subSequence(slice, slice+splice);             
            for(int i=0;i<edgeList.length();i++) {
                int edge = Integer.parseInt(edgeList.charAt(i)+"");
                if(edge>=1) {                    
                    String to = nodes.get(start+i).getName();
                    if(edge==1) addEdge(from,to);
                    else if(edge==2) addEdge(to,from);
                }                
            }
            start++;
            slice += splice;
            splice--;            
        } while(slice<cSize);
    }
}
