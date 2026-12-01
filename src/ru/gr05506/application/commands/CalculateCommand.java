package ru.gr05506.application.commands;

import ru.gr05506.application.CalculationService;
import ru.gr05506.domain.Calculation;
import ru.gr05506.domain.FunctionDefinition;
import ru.gr05506.domain.RealisationMethod;

public class CalculateCommand implements Command{
    private final CalculationService service;
    private final FunctionDefinition definition;
    private final double lower;
    private final double upper;
    private final int intervals;
    private final RealisationMethod method;
    private Calculation calculation;

    public CalculateCommand(
            CalculationService service,
            FunctionDefinition definition,
            double lower,
            double upper,
            int intervals,
            RealisationMethod method
    ) {
        this.service = service;
        this.definition = definition;
        this.lower = lower;
        this.upper = upper;
        this.intervals = intervals;
        this.method = method;
    }

    @Override
    public void execute() {
        calculation = service.calculate(definition, lower, upper, intervals, method);
    }

    @Override
    public void undo() {
        service.delete(calculation);
    }

    @Override
    public boolean canExecute() {
        boolean result = isInBounds(lower) && isInBounds(upper) && isInBounds(intervals);
        result &= !(definition.getFormula().isBlank() || method == null);
        return result;
    }

    private boolean isInBounds(double number) {
        return Double.isFinite(number);
    }
}
