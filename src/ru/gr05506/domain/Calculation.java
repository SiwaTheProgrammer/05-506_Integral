package ru.gr05506.domain;

import java.util.Map;

// Один расчёт: входные параметры и полученный ответ
public class Calculation {
    private final String formula;           // формула f(x), как её ввёл пользователь
    private String variable = null;   // переменная функции
    private Map<String, Double> params = null; // параметры функции
    private final double lower;             // нижний предел a
    private final double upper;             // верхний предел b
    private final int intervals;            // число отрезков n
    private final RealisationMethod method;
    private final double result;            // значение интеграла
    private final long elapsedNanoTime;


    public Calculation(String formula, String variable, Map<String, Double> params, double lower, double upper,
                       int intervals, RealisationMethod method, double result, long elapsedNanoTime) {
        if (formula == null || formula.isBlank())
            throw new IllegalArgumentException("Формула не может быть пустой");
        if (method == null)
            throw new IllegalArgumentException("Метод обязателен");
        this.formula = formula.trim();
        this.lower = lower;
        this.upper = upper;
        this.intervals = intervals;
        this.method = method;
        this.result = result;
        this.elapsedNanoTime = elapsedNanoTime;
        this.variable = variable;
        this.params = params;
    }

    public String getFormula()            { return formula; }
    public String getVariable()           { return variable; }
    public Map<String, Double> getParams(){ return params; }
    public double getLower()              { return lower; }
    public double getUpper()              { return upper; }
    public int getIntervals()             { return intervals; }
    public RealisationMethod getMethod()  { return method; }
    public double getResult()             { return result; }

    public long getElapsedNanoTime() {
        return elapsedNanoTime;
    }
}