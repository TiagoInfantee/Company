import java.lang.reflect.Array;

public class EmployeesReturnerServiceImpl implements EmployeesReturnerService {

    public EmployeesReturnerServiceImpl() {

    }

    @Override
    public Employee[] getEmployees(){
        Employee tiago = new Employee("Tiago", 1000, "Av S.João");
        Employee daniel = new Employee("Daniel", 1200, "Av dos Quintais");
        Employee joao = new Employee("João", 1500, "Rua Manuel 3º");

        return new Employee[]{tiago, daniel, joao};
    }

    @Override
    public void showReturn() {

        Employee[] employees = getEmployees();

        for (int i = 0; i < Array.getLength(employees); i++) {
            System.out.println("Name: " + employees[i].name);
            System.out.println("Salary: " + employees[i].salary);
            System.out.println("Address: " + employees[i].address);
        }

    }


}

