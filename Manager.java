public class Manager extends Employee {
    int bonus;

    public Manager(String name, int salary, int bonus, String address){
        super(name, salary, address);
        this.bonus = bonus;
    }

    public void showManagerInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Bónus: " + bonus);
    }

}
