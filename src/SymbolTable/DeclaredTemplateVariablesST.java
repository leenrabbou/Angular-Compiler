package SymbolTable;

import java.util.*;

public class DeclaredTemplateVariablesST {
    private final Set<String> declaredVariables;
    private final Map<String, List<Integer>> usedTemplateVariables;

    public DeclaredTemplateVariablesST() {
        declaredVariables = new HashSet<>();
        usedTemplateVariables = new LinkedHashMap<>();
    }

    public void addDeclaredVariable(String variable) {
        declaredVariables.add(variable);
    }

    public void addTemplateVariable(String variable, int lineNumber) {
        usedTemplateVariables
                .computeIfAbsent(variable, k -> new ArrayList<>())
                .add(lineNumber);
    }

    public Map<String, List<Integer>> getUndeclaredVariables() {
        Map<String, List<Integer>> undeclared = new LinkedHashMap<>();
        for (Map.Entry<String, List<Integer>> entry : usedTemplateVariables.entrySet()) {
            if (!declaredVariables.contains(entry.getKey())) {
                undeclared.put(entry.getKey(), entry.getValue());
            }
        }
        return undeclared;
    }

    public Set<String> getDeclaredVariables() {
        return declaredVariables;
    }

    public Map<String, List<Integer>> getUsedTemplateVariables() {
        return usedTemplateVariables;
    }
}
