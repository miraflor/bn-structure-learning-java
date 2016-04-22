package bayesiannetworktest;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author default
 */
public class Network {
    protected List<Node> nodes;
    protected List<Edge> edges;

    Network() {
        this.nodes = new ArrayList<Node>();
        this.edges = new ArrayList<Edge>();
    }
    
    public boolean isNode(String nodeName) {
        for(int i=0;i<nodes.size();i++)
            if(nodes.get(i).getNodeName().equals(nodeName)) return true;        
        return false;
    }

    public boolean isEdge(String nodeFromName, String nodeToName) {
        for(int i=0;i<edges.size();i++)
            if(
                edges.get(i).getFromNode().equals(nodeFromName) &&
                edges.get(i).getToNode().equals(nodeToName)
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
        for(int i=0;i<edges.size();i++) {
            Edge edge = edges.get(i);
            if(
                edge.getFromNode().equals(nodeName)||
                edge.getToNode().equals(nodeName)
            ) edges.remove(i);
        }        
        // Finally, remove node
        for(int i=0;i<nodes.size();i++) {
            Node node = nodes.get(i);
            if(node.getNodeName().equals(nodeName)) 
                nodes.remove(i);
        }                
    }

    public void delEdge(String nodeFromName, String nodeToName) {
        for(int i=0;i<edges.size();i++) {
            Edge edge = edges.get(i);
            if(
                edge.getFromNode().equals(nodeFromName)&&
                edge.getToNode().equals(nodeToName)
            ) edges.remove(i);
            return;
        }
    }
    
    public List<String> getParentsOf(String nodeName) {
        List<String> parents = new ArrayList<String>();
        for(int i=0;i<edges.size();i++) {
            String parentName = edges.get(i).getToNode();
            if(parentName.equals(nodeName)) {
                parents.add(edges.get(i).getFromNode());
            }
        }
        return parents;
    }

    public List<String> getChildrenOf(String nodeName) {
        List<String> children = new ArrayList<String>();
        for(int i=0;i<edges.size();i++) {
            String childName = edges.get(i).getFromNode();
            if(childName.equals(nodeName)) {
                children.add(edges.get(i).getToNode());
            }
        }
        return children;
    }
    
    public void listNodes() {
        for(int i=0;i<nodes.size();i++) {
            System.out.println(nodes.get(i).getNodeName());
        }
    }
    
    public void listEdges() {
        for(int i=0;i<edges.size();i++) {
            Edge edge = edges.get(i);
            System.out.println(edge.getFromNode()+"->"+edge.getToNode());
        }
    }    
}
