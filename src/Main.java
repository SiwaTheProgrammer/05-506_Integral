import ru.gr05506.application.CalculationService;
import ru.gr05506.application.commands.CommandHistory;
import ru.gr05506.application.reports.CalculationReportGenerator;
import ru.gr05506.application.reports.DetailedCalculationReport;
import ru.gr05506.application.reports.ShortCalculationReport;
import ru.gr05506.infrastructure.Exp4jFormulaParser;
import ru.gr05506.infrastructure.InMemoryCalculationRepository;
import ru.gr05506.ui.CalculatorWindow;

void main() {
    CalculationService service = new CalculationService(
            new InMemoryCalculationRepository(),
            new Exp4jFormulaParser()
    );
    List<CalculationReportGenerator> reports = new ArrayList<>();
    reports.add(new ShortCalculationReport());
    reports.add(new DetailedCalculationReport());

    CommandHistory history = new CommandHistory();
    new CalculatorWindow(service, history, reports).setVisible(true);
}