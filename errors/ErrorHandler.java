package errors;

import java.util.*;

public class ErrorHandler {
    private List<String> errors = new ArrayList<>();
    
    public void add(String message, int line) {
        errors.add("Erreur L" + line + ": " + message);
    }
    
    public boolean hasErrors() {
        return !errors.isEmpty();
    }
    
    public void printErrors() {
        for (String error : errors) {
            System.err.println(error);
        }
    }
}