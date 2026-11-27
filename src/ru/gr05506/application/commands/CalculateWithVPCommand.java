package ru.gr05506.application.commands;

import ru.gr05506.application.CalculationService;
import ru.gr05506.domain.Calculation;
import ru.gr05506.domain.RealisationMethod;

import java.util.Map;

public class CalculateWithVPCommand extends CalculateCommand{
    private final CalculationService service;
    private final String formula;
    private final String variable;
    private final Map<String, Double> params;
    private final double lower;
    private final double upper;
    private final int intervals;
    private final RealisationMethod method;
    private Calculation calculation;

    public CalculateWithVPCommand(CalculationService service, String formula, String variable, Map<String, Double> params, double lower, double upper, int intervals, RealisationMethod method) {
        super(service,formula,lower,upper,intervals,method);
        this.service = service;
        this.formula = formula;
        this.variable = variable;
        this.params = params;
        this.lower = lower;
        this.upper = upper;
        this.intervals = intervals;
        this.method = method;
    }


    @Override
    public void execute() {
        calculation = service.calculate(formula,variable, params, lower, upper, intervals, method);
    }
}
