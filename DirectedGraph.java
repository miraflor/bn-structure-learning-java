package bayesiannetworktest;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Directed Graph
 * @author default
 */
public class DirectedGraph {
    protected List<Node> nodes;
    protected List<Edge> edges;

    DirectedGraph() {
        this.nodes = new ArrayList<Node>();
        this.edges = new ArrayList<Edge>();
    }
    
    public boolean isNode(String nodeName) {
        for(Node node : nodes)
            if(node.getName().equals(nodeName)) return true;
        return false;
    }

    public boolean isEdge(String nodeFromName, String nodeToName) {
        for(Edge edge : edges)
            if(
                edge.getFromNode().equals(nodeFromName) &&
                edge.getToNode().equals(nodeToName)
            ) return true;        
        return false;
    }
        
    public void addNode(String nodeName) {
        if(!isNode(nodeName)) {
            Node node = new Node(nodeName);
            nodes.add(node);
        }
    }

    public void addEdge(String nodeFromName, String nodeToName) {
        if(
            !isEdge(nodeFromName,nodeToName) &&
            isNode(nodeFromName)&&isNode(nodeToName)
        ) {
            Edge edge = new Edge(nodeFromName,nodeToName);
            edges.add(edge);
        }
    }
    
    public void delNode(String nodeName) {  
        // Remove edges
        Iterator<Edge> edgeIt = edges.iterator();
        while (edgeIt.hasNext()) {
            Edge edge = edgeIt.next();
            if(
                edge.getFromNode().equals(nodeName)||
                edge.getToNode().equals(nodeName)
            ) edgeIt.remove();
        }
        
        // Finally, remove node
        Iterator<Node> nodeIt = nodes.iterator();
        while (nodeIt.hasNext()) {
            if(nodeIt.next().getName().equals(nodeName)) 
                nodeIt.remove();
        }           
    }

    public void delEdge(String nodeFromName, String nodeToName) {
        Iterator<Edge> edgeIt = edges.iterator();
        while (edgeIt.hasNext()) {
            Edge edge = edgeIt.next();
            if(
                edge.getFromNode().equals(nodeFromName)&&
                edge.getToNode().equals(nodeToName)
            ) edgeIt.remove();
        }
    }
    
    public List<String> getParentsOf(String nodeName) {
        List<String> parents = new ArrayList<String>();
        for(Edge edge : edges) {
            String parentName = edge.getToNode();
            if(parentName.equals(nodeName)) {
                parents.add(edge.getFromNode());
            }
        }
        return parents;
    }

    public List<String> getChildrenOf(String nodeName) {
        List<String> children = new ArrayList<String>();
        for(Edge edge : edges) {
            String childName = edge.getFromNode();
            if(childName.equals(nodeName)) {
                children.add(edge.getToNode());
            }
        }
        return children;
    }
    
    public void listNodes() {
        for(Node node : nodes) {
            System.out.println(node.getName());
        }
    }
    
    public void listEdges() {
        for(Edge edge :edges)
            System.out.println(edge.getFromNode()+"->"+edge.getToNode());
    }   
    
    public void buildGraphLong(String adjacency) {
        edges.clear();
        int numVar = nodes.size(), cSize = adjacency.length();
        int splice = cSize/numVar, slice = 0;        
        do {
            CharSequence edgeList = adjacency.subSequence(slice, slice+splice);
            for(int i=0;i<edgeList.length();i++) {
                if(Integer.parseInt(edgeList.charAt(i)+"")==1) {
                    String from = nodes.get(slice/splice).getName();
                    String to = nodes.get(i).getName();                    
                    addEdge(from,to);                    
                }                
            }            
            slice += splice;            
        } while(slice<cSize);
    }

    // Skips building i,i edges
    public void buildGraph(String adjacency) {
        edges.clear();
        int numVar = nodes.size(), cSize = adjacency.length();
        int splice = cSize/numVar, slice = 0;        
        do {
            CharSequence edgeList = adjacency.subSequence(slice, slice+splice);
            for(int i=0;i<edgeList.length();i++) {
                if(Integer.parseInt(edgeList.charAt(i)+"")==1) {
                    String to, from = nodes.get(slice/splice).getName();
                    if((slice/splice)>i) to = nodes.get(i).getName();
                    else to = nodes.get(i+1).getName();
                    addEdge(from,to);                    
                }                
            }            
            slice += splice;            
        } while(slice<cSize);
    }
    
}
