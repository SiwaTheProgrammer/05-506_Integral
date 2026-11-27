// ui/CalculationListPresenter.java
package ru.gr05506.ui;

import ru.gr05506.application.CalculationService;
import ru.gr05506.application.CalculationsChangeListener;
import ru.gr05506.application.commands.CommandHistory;
import ru.gr05506.application.commands.DeleteCommand;
import ru.gr05506.application.reports.CalculationReportGenerator;
import ru.gr05506.domain.Calculation;

import java.util.List;

public class CalculationListPresenter implements CalculationsChangeListener {
    private final CalculatorView view;
    private final CalculationService service;
    private final CommandHistory history;
    private CalculationReportGenerator shortReport = null;
    private CalculationReportGenerator detailedReport = null;

    public CalculationListPresenter(
            CalculatorView view,
            CalculationService service,
            CommandHistory history,
            List<CalculationReportGenerator> reportGens
    ) {
        this.view = view;
        this.service = service;
        this.history = history;
        if (!reportGens.isEmpty()) shortReport = reportGens.get(0);
        if (reportGens.size() > 1) detailedReport = reportGens.get(1);
    }

    public void start() {
        service.addChangeListener(this);
        refresh();
    }

    public void refresh() {
        view.showCalculations(service.getAll());
    }

    public void deleteSelected() {
        Calculation calculation = view.getSelected();
        if (calculation == null) {
            view.showError("Выберите расчёт в списке");
            return;
        }
        //service.delete(calculation);
        history.execute(new DeleteCommand(service, calculation));
    }

    public boolean isAnySelected() {
        return view.getSelected() != null;
    }

    @Override
    public void calculationsChanged() {
        refresh();
    }

    public void showShortReport(){
        showReport(shortReport);
    }

    public void showDetailedReport(){
        showReport(detailedReport);
    }

    private void showReport(CalculationReportGenerator generator){
        var tasks = service.getAll();
        var report = generator.generate(tasks);
        view.showReport(report);
    }
}