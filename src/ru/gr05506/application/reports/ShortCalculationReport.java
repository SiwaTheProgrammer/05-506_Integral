package ru.gr05506.application.reports;

import ru.gr05506.domain.Calculation;

public class ShortCalculationReport extends CalculationReportGenerator{

    @Override
    protected CalculationFormatter createFormatter() {
        return new ShortFormatter();
    }

    private static class ShortFormatter implements CalculationFormatter {

        @Override
        public String format(Calculation calculation) {
            StringBuilder builder = new StringBuilder();
            builder.append("- ");
            builder.append(calculation.getFormula()).append(" | [");
            builder.append(calculation.getLower()).append(";");
            builder.append(calculation.getUpper()).append("], ");
            builder.append("Количество интервалов: ");
            builder.append(calculation.getIntervals()).append(", ");
            builder.append("Результат: ");
            builder.append(calculation.getResult());
            return builder.toString();
        }
    }
}
