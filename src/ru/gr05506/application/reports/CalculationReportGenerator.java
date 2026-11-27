package ru.gr05506.application.reports;

import ru.gr05506.domain.Calculation;

import java.util.List;

public abstract class CalculationReportGenerator {

    protected interface CalculationFormatter {
        String format(Calculation calculation);
    }

    protected abstract CalculationFormatter createFormatter();

    public String generate(List<Calculation> calculations) {
        CalculationFormatter formatter = createFormatter();
        StringBuilder report = new StringBuilder();
        report.append("Отчет о вычислениях интегралов\n\n");

        for (var calculation : calculations) {
            report.append(formatter.format(calculation));
            report.append("\n");
        }

        report.append("\n Произведено вычислений: ");
        report.append(calculations.size());

        return report.toString();
    }
}
