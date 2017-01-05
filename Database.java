package bayesiannetworktest;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author default
 */
public class Database {
    private List<Variable> variables;
    private List<Outcome> uniqueOutcomes;
    private List<List<Outcome>> events;
    
    public Database() {
        variables = new ArrayList<>();
        uniqueOutcomes = new ArrayList<>();
        events = new ArrayList<>();                
    }
    
    public Database(String path) {
        this();
        try {
            loadData(path);
        } catch(Exception e) {
            System.out.println("Error reading file.");
        }        
    }

    public void loadData(String path) throws IOException {
        FileReader fr = new FileReader(path);
        BufferedReader textReader = new BufferedReader(fr);
        
        // Get row names, Generate variable from row names
        String line = textReader.readLine();
        String[] varNames = line.split(",");
        for(String var : varNames)
            addVariable(var);
                        
        // Get the rest of the data, fill table        
        while((line = textReader.readLine()) != null) {
            String[] row = line.split(",");
            List<Outcome> event = new ArrayList<>();            
            for(int i=0;i<row.length;i++)
                event.add(new Outcome(variables.get(i).getName(),row[i]));
            addEvent(event);
        }
        
        // Sort Unique Outcomes
        sortUniqueOutcomes(); 
    }
    
    public boolean isVariable(String variableName) {
        for(Variable variable : variables)
            if(variable.getName().equals(variableName)) return true;        
        return false;
    }    
    
    public void addVariable(String variableName) {
        if(!isVariable(variableName)) {
            Variable variable = new Variable(variableName);
            variables.add(variable);
        }
    }
    
    public void delVariable(String variableName) {
        // Remove unique outcomes
        Iterator<Outcome> outcomeIt = uniqueOutcomes.iterator();
        while(outcomeIt.hasNext()) {
            if(outcomeIt.next().getName().equals(variableName)) 
                outcomeIt.remove();
        }
        refreshUniqueOutcomes();
        sortUniqueOutcomes();
        // Remove outcome from events
        for(List<Outcome> event : events) {
            outcomeIt = event.iterator();
            while(outcomeIt.hasNext()) {
                if(outcomeIt.next().getName().equals(variableName)) 
                    outcomeIt.remove();
            }            
        }        
        // Finally, remove variable
        Iterator<Variable> varIt = variables.iterator();
        while (varIt.hasNext()) {
            if(varIt.next().getName().equals(variableName)) 
                varIt.remove();
        }
    }
    
    public List<Variable> getVariables() {
        return variables;
    }
    
    public void printVariables() {
        System.out.print("Variables: { ");
        for(Variable variable : variables)
            System.out.print(variable.getName()+" ");
        System.out.print("} ");
        System.out.println();
    }
    
    public boolean isUniqueOutcome(String variableName, String outcomeLabel) {
        if(isVariable(variableName)) {
            for(Outcome outcome : uniqueOutcomes) {
                if(
                    outcome.getName().equals(variableName) &&
                    outcome.getValue().equals(outcomeLabel)                    
                ) return true;
            }
        }
        return false;
    }
    
    public void addUniqueOutcome(String variableName, String outcomeLabel) {
        addVariable(variableName);
        if(!isUniqueOutcome(variableName,outcomeLabel)) {
            Outcome outcome = new Outcome(variableName,outcomeLabel);
            uniqueOutcomes.add(outcome);
            sortUniqueOutcomes();
        }
    }
    
    public void delUniqueOutcome(String variableName, String outcomeLabel) {
        Iterator<Outcome> outcomeIt = uniqueOutcomes.iterator();
        while (outcomeIt.hasNext()) {
            Outcome o = outcomeIt.next();
            if(
                o.getName().equals(variableName) &&
                o.getValue().equals(outcomeLabel)
            ) {
                outcomeIt.remove();
                sortUniqueOutcomes();
                // Delete from events
                delEvent(variableName+"="+outcomeLabel);
                return;
            }     
        }
    }

    public List<String> getUniqueOutcomes(String variableName) {
        List<String> valueNames = new ArrayList<String>();
        for(Outcome outcome : uniqueOutcomes) {
            if(outcome.getName().equals(variableName))
                valueNames.add(outcome.getValue());
        }
        return valueNames;
    }

    public void printUniqueOutcomes(String variableName) {
        printUniqueOutcomes(variableName,false);
    }
    
    public void printUniqueOutcomes(String variableName, boolean terminal) {
        List<String> valueNames = getUniqueOutcomes(variableName);
        String to_print;
        if(terminal) to_print = "Unique Outcomes for "+variableName+": { ";
        else to_print = "{ ";
        for(String valueName : valueNames)
            to_print += variableName+"="+valueName+" ";
        if(terminal) System.out.println(to_print+"} ");
        else System.out.print(to_print+"} ");
    }
    
    public void printAllUniqueOutcomes() {
        System.out.print("All Unique Outcomes: { ");
        for(Variable variable : variables)
            printUniqueOutcomes(variable.getName(),false);
        System.out.print("} ");
        System.out.println();
    }
    
    public void sortUniqueOutcomes() {
        // Sort unique outcomes
        Collections.sort(uniqueOutcomes, Outcome.ValueComparator);
        Collections.sort(uniqueOutcomes, Outcome.NameComparator); 
    }
    
    public void refreshUniqueOutcomes() {
        // Delete all unique outcomes that doesn't have an event anymore      
        Iterator<Outcome> outcomeIt = uniqueOutcomes.iterator();
        while (outcomeIt.hasNext()) {
            Outcome o = outcomeIt.next();
            if(!isEvent(o.getName()+"="+o.getValue()))
                outcomeIt.remove();      
        }    
    }
    
    public int countUniqueOutcomes(String variableName) {
        int countOutcomes = 0;
        for(Outcome outcome : uniqueOutcomes) {
            if(outcome.getName().equals(variableName))
                countOutcomes++;
        }
        return countOutcomes;
    }   
    
    public int countAllUniqueOutcomes() {
        return uniqueOutcomes.size();
    }    

    public boolean isEventSubset(List<Outcome> event1, List<Outcome> event2) {
        for(Outcome o1 : event1) {
            boolean match = true;       
            for(Outcome o2: event2) {
                if(o1.getName().equals(o2.getName())) {
                    boolean eq = o1.getValue().equals(o2.getValue());
                    match = match && eq;
                    break;
                }
            }
            if(!match) return false;
        }        
        return true;
    }
    
    public boolean intersectsEvent(List<Outcome> event1, List<Outcome> event2) {
        for(Outcome o1 : event1) {
            for(Outcome o2: event2) {
                if(o1.getName().equals(o2.getName())) {
                    if(o1.getValue().equals(o2.getValue())) 
                        return true;
                }
            }
        }        
        return false;
    }
    
    public List<Outcome> stringToOutcomeSet(String event) {
        String[] conditions = event.split(",");
        List<Outcome> outcomeSet = new ArrayList<>();        
        for (String condition : conditions) {
            String[] cond = condition.split("=");
            outcomeSet.add(new Outcome(cond[0],cond[1]));
        }
        return outcomeSet;
    }
    
    public boolean isEvent(String event) {
        return isEvent(stringToOutcomeSet(event));
    }
    
    public boolean isEvent(List<Outcome> conditions) {
        for(List<Outcome> event : events)
            if(isEventSubset(event,conditions)) 
                return true;
        return false;
    }

    public void addEvent(String event) {
        addEvent(stringToOutcomeSet(event));
    }
    
    public void addEvent(List<Outcome> event) {
        sortEvent(event);
        events.add(event);
        for(Outcome outcome : event)
            addUniqueOutcome(outcome.getName(),outcome.getValue()); 
    }
    
    public void delEvent(String event) {
        delEvent(stringToOutcomeSet(event));
    }

    public void delEvent(List<Outcome> eventToDelete) {
        Iterator<List<Outcome>> eventTable = events.iterator();
        while (eventTable.hasNext()) {            
            List<Outcome> event = eventTable.next();
            if(isEventSubset(event,eventToDelete)) eventTable.remove();
        }
        refreshUniqueOutcomes();
        sortUniqueOutcomes();
    }
    
    public void sortEvent(List<Outcome> event) {
        Collections.sort(event, Outcome.ValueComparator);
        Collections.sort(event, Outcome.NameComparator);
    }
    
    public int countEvents(String event) {
        return countEvents(stringToOutcomeSet(event));
    }    
    
    public int countEvents(List<Outcome> eventToSearch) {
        int count = 0;
        for(List<Outcome> event : events)
            if(isEventSubset(event,eventToSearch)) 
                count++;
        return count;
    }

    public int countEventsOR(String event) {
        return countEventsOR(stringToOutcomeSet(event));
    } 
    
    public int countEventsOR(List<Outcome> eventToSearch) {
        int count = 0;
        for(List<Outcome> event : events)
            if(intersectsEvent(event,eventToSearch)) 
                count++;
        return count;
    }    
        
    /* Admits only 1 variable as condText */
    public void genFreqTable(String condText, String givenText) {
        
    }

    public void print() {
        Iterator<List<Outcome>> eventIt = events.iterator();
        while (eventIt.hasNext()) {
            List<Outcome> currEvent = eventIt.next();
            String to_print = "";                    
            for(Outcome o_currEvent : currEvent)
                to_print += o_currEvent.getName()+"="+o_currEvent.getValue()+"\t";
            System.out.println(to_print);
        }
    }
}
