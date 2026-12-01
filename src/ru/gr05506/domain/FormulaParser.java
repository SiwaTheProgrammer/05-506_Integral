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
}