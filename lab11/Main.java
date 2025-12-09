import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EmployeeDAO employeeDAO = new EmployeeDAO();
        TaskDAO taskDAO = new TaskDAO();
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== МЕНЮ ===");
                System.out.println("1. Список всiх спiвробiтникiв");
                System.out.println("2. Список всiх завдань");
                System.out.println("3. Список спiвробiтникiв вiддiлу");
                System.out.println("4. Додати завдання спiвробiтнику");
                System.out.println("5. Завдання спiвробiтника");
                System.out.println("6. Видалити спiвробiтника");
                System.out.println("0. Вихiд");

                System.out.print("Ваш вибiр: ");
                int choice = sc.nextInt();
                sc.nextLine(); // flush

                switch (choice) {

                    case 1 -> employeeDAO.getAllEmployees()
                            .forEach(System.out::println);

                    case 2 -> taskDAO.getAllTasks()
                            .forEach(System.out::println);

                    case 3 -> {
                        System.out.print("ID вiддiлу: ");
                        int depId = sc.nextInt();
                        employeeDAO.getEmployeesByDepartment(depId)
                                .forEach(System.out::println);
                    }

                    case 4 -> {
                        System.out.print("ID спiвробiтника: ");
                        int empId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Опис завдання: ");
                        String desc = sc.nextLine();
                        taskDAO.addTask(empId, desc);
                    }

                    case 5 -> {
                        System.out.print("ID спiвробiтника: ");
                        int empId = sc.nextInt();
                        taskDAO.getTasksOfEmployee(empId)
                                .forEach(System.out::println);
                    }

                    case 6 -> {
                        System.out.print("ID спiвробiтника: ");
                        int empId = sc.nextInt();
                        employeeDAO.deleteEmployee(empId);
                    }

                    case 0 -> {
                        System.out.println("Вихiд...");
                        return;
                    }
                }
            }
        }
    }
}
