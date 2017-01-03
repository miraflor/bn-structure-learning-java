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
    protected List<Variable> variables;
    protected List<Outcome> uniqueOutcomes;
    protected List<List<Outcome>> events;
    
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
            for(int i=0;i<row.length;i++) {
                Variable currVar = variables.get(i);
                Outcome currOutcome = new Outcome(currVar.getName(),row[i]);
                event.add(currOutcome);
                if(!isUniqueOutcome(currVar.getName(),row[i]))
                    uniqueOutcomes.add(currOutcome);
            }            
            events.add(event);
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
    
    public void listVariables() {
        for(Variable variable : variables)
            System.out.println(variable.getName());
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
        if(isVariable(variableName)) {
            Outcome outcome = new Outcome(variableName,outcomeLabel);
            uniqueOutcomes.add(outcome);
        }
        sortUniqueOutcomes();
    }
    
    public void delUniqueOutcome(String variableName, String outcomeLabel) {
        Iterator<Outcome> outcomeIt = uniqueOutcomes.iterator();
        while (outcomeIt.hasNext()) {
            if(
                outcomeIt.next().getName().equals(variableName) &&
                outcomeIt.next().getValue().equals(outcomeLabel)
            ) {
                outcomeIt.remove();
                return;
            }
        }
        sortUniqueOutcomes();
    }

    public List<String> getUniqueOutcomes(String variableName) {
        List<String> valueNames = new ArrayList<String>();
        for(Outcome outcome : uniqueOutcomes) {
            if(outcome.getName().equals(variableName))
                valueNames.add(outcome.getValue());
        }
        return valueNames;
    }
    
    public void listUniqueOutcomes(String variableName) {
        List<String> valueNames = getUniqueOutcomes(variableName);        
        for(String valueName : valueNames) {
            System.out.println(variableName+"-"+valueName);
        }
    }
    
    public void listAllUniqueOutcomes() {
        for(Variable variable : variables)
            listUniqueOutcomes(variable.getName());
    }
    
    public void sortUniqueOutcomes() {
        Collections.sort(uniqueOutcomes, Outcome.ValueComparator);
        Collections.sort(uniqueOutcomes, Outcome.NameComparator);        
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
    
    public int countEvents(String eventDesc, String condKind) {
        //return database.countInstance(eventDesc,condKind);
        return 0;
    }    
        
    public int countInstance(String condText, String condKind) {
        String[] conditions = condText.split(",");
        String[] varCond = new String[conditions.length];
        String[] valCond = new String[conditions.length];
        
        for(int i=0;i<conditions.length;i++) {
            String[] condition = conditions[i].split("=");
            varCond[i] = condition[0];
            valCond[i] = condition[1];
        }
       
        int count = 0;
        for(List<Outcome> event : events) {
            boolean found = false;
            for(Outcome outcome : event) {
                for(int i=0;i<conditions.length;i++) {
                    if(varCond[i].equals(outcome.getName())) {
                        if(i==0 & condKind.equals("AND")) found = true; // default value
                        boolean found_ = outcome.getValue().equals(valCond[i]);
                        if(condKind.equals("OR"))
                            found = found | found_;
                        else if(condKind.equals("AND"))
                            found = found & found_;
                    }
                }                
            }
            if(found) count++;
        }            

        return count;
    }
    
    /* Admits only 1 variable as condText */
    public void genFreqTable(String condText, String givenText) {
        
    }

}
