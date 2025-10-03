import java.util.ArrayList;
import java.util.List;

public class EmployeeSystem {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Worker("Сундет Сумая", 1, "HR-Manager", 100.0, 160));
        employees.add(new Manager("Мадияр Серкебаев", 2, "Sys-Admin", 50000.0, 10000.0));
        employees.add(new Manager("Женис Айтбаев", 4, "Директор", 80000.0, 20000.0));
        employees.add(new Worker("Дильназ Самалбекова", 3, "Уборщица", 120.0, 150));

        employees.forEach(emp -> {
            System.out.println("Информация о сотруднике:");
            System.out.println(emp);
            System.out.println("==========================");
        });
    }
}