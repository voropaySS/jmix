package com.company.competitions.view.employee;

import com.company.competitions.app.GetEmployersFromDep;
import com.company.competitions.app.GreedySolutionBean;
import com.company.competitions.entity.Employee;
import com.company.competitions.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.textfield.TypedTextField;
import io.jmix.flowui.component.upload.FileUploadField;
import io.jmix.flowui.kit.action.ActionPerformedEvent;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.view.*;
import jakarta.annotation.PostConstruct;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.management.Notification;
import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Random;


@Route(value = "employees", layout = MainView.class)
@ViewController(id = "comp_Employee.list")
@ViewDescriptor(path = "employee-list-view.xml")
@LookupComponent("employeesDataGrid")
@DialogMode(width = "64em")
public class EmployeeListView extends StandardListView<Employee> {
    @Autowired
    private DataManager dataManager;

    @ViewComponent
    private FileUploadField fileUpload;

    @Autowired
    private Notifications notifications;

    @Subscribe(id = "loadButton", subject = "clickListener")
    public void onLoadButtonClick(final ClickEvent<JmixButton> event) {

        byte[] fileContent = fileUpload.getValue();
        if (fileContent == null || fileContent.length == 0) {
            notifications.show("Файл не выбран");
            return;
        }
        try {
            processExcelFile(new ByteArrayInputStream(fileContent));
            notifications.show("Данные успешно загружены");
        } catch (Exception e) {
            notifications.show("Ошибка при обработке файла: " + e.getMessage());
        }
    }

    private void processExcelFile(InputStream inputStream) throws Exception {
        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // пропускаем заголовок

            String username = getCellString(row.getCell(0));
            String fullName = getCellString(row.getCell(1));
            String email = getCellString(row.getCell(2));

            // Предположим, у вас есть сущность User
           Employee user = dataManager.load(Employee.class)
                    .query("e.shortName = :username")
                    .parameter("username", username)
                    .optional()
                    .orElse(null);

            if (user == null) {
                user = dataManager.create(Employee.class);
                user.setShortName(username);
            }
            user.setLongName(fullName);
            user.setEmail(email);
            dataManager.save(user);
        }
        workbook.close();
    }



    private String getCellString(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
}
























//    @Autowired
//    private GetEmployersFromDep getEmployersFromDep;
//    @ViewComponent
//    private TypedTextField<Double> maxBudget;
//    @Autowired
//    private GreedySolutionBean greedySolutionBean;
//    @ViewComponent
//    private CollectionContainer<Employee> employeesDc;
//
//    GreedySolutionBean.Solution initialSolution = null;
//    @Subscribe("employeesDataGrid.greedySolution")
//    public void onEmployeesDataGridGreedySolution(final ActionPerformedEvent event) {
//        if (maxBudget.getTypedValue() != null) {
//            GreedySolutionBean.Solution res = greedySolutionBean.getResult(employeesDc.getMutableItems(), maxBudget.getTypedValue());;
//            employeesDc.setItems(res.getTeam());
//            initialSolution = greedySolutionBean.getResult(employeesDc.getMutableItems(), maxBudget.getTypedValue());;
//
//        }
//
//    }
//
//    @Subscribe(id = "otzhigButton", subject = "clickListener")
//    public void onOtzhigButtonClick(final ClickEvent<JmixButton> event) {
//        GreedySolutionBean.Solution current = initialSolution;
//        GreedySolutionBean.Solution best = initialSolution;
//
//        int maxIterations = 1000;
//        double temperature = 1000;
//        double coolingRate = 0.95;
//        Random rand = new Random();
//
//        List<Employee> employeesAll = dataManager.load(Employee.class).all().list();
//        for (int i = 0; i < maxIterations; i++) {
//            GreedySolutionBean.Solution neighbor = greedySolutionBean.generateNeighbor(current, employeesAll, maxBudget.getTypedValue(), rand);
//            int delta = neighbor.getTotalEffectiveness() - current.getTotalEffectiveness();
//
//            // Решение принимается с вероятностью
//            if (delta > 0 || Math.exp(delta / temperature) > rand.nextDouble()) {
//                current = neighbor;
//                if (current.getTotalEffectiveness() > best.getTotalEffectiveness()) {
//                    best = current;
//                }
//            }
//            // Охлаждаем
//            temperature *= coolingRate;
//        }
//
//        System.out.println("\nЛучшее решение после отжига:" + best.getTeam());
//        for (Employee e: best.getTeam()) {
//            System.out.println("\n" + e.getEffectivity() + " " + e.getLongName() + " "
//            + e.getShortName());
//        }
//        employeesDc.setItems(best.getTeam());
//    }





    
    
    




