// domain/FormulaParser.java
package ru.gr05506.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.DoubleUnaryOperator;

// Превращает текст формулы в функцию одной переменной x.
// При ошибке разбора бросает IllegalArgumentException
public interface FormulaParser {
    DoubleUnaryOperator parse(FunctionDefinition formula);

    default DoubleUnaryOperator parse(String formula){
        FunctionDefinition definition = FunctionDefinition
                .builder(formula)
                .build();
        return parse(definition);
    }

    default DoubleUnaryOperator parse(String formula, String variable, Map<String, Double> params){
        FunctionDefinition.Builder db = FunctionDefinition
                .builder(formula)
                .variable(variable);
        List<Map.Entry<String, Double>> tuples = new ArrayList<>(params.entrySet());

        for (Map.Entry<String, Double> tuple : tuples) {
            db.parameter(tuple.getKey(),tuple.getValue());
        }
        return parse(db.build());
    }
}