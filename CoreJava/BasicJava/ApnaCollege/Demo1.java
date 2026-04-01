package ApnaCollege;


class Employee
{
    String name;
    int ID;
    int salary;

    public void getDetails(String name, int ID, int salary, String Department)
    {
        System.out.println(" Name : " + name + ", ID : " + ID + ", salary :" + salary + ", and Department " + Department);
    }

    public void calculateSalary(int baseSalary,int bonus)
    {
        System.out.println("Employee total salary " + (baseSalary+bonus));
    }
}

class manager extends Employee
{
    String Department;
    public void getDetails(String name,int ID,int salary,String Department)
    {
        System.out.println("Manager Name : " + name + ", ID : "+ ID +", salary :" +salary+ ", and Department " + Department );
    }
}

class Developer extends Employee
{
    String programmingLaunguage;
    public void calculateSalary(int baseSalary,int bonus)
    {
        System.out.println(" Developer Total Gross salary : "+ (baseSalary+bonus));
    }
    
    public void getDetails(String name, int ID, int salary, String programmingLaunguage) {
        System.out
                .println(" Name : " + name + ", ID : " + ID + ", salary :" + salary + ", and Programming language " + programmingLaunguage);
    }
}
public class Demo1 
{
    public static void main(String[] args) 
    {
        manager m = new manager();
        m.getDetails("Atanu",223,1000,"CSE");

        Developer d = new Developer();
        d.getDetails("Tanmoy",215,5000,"C++");
        d.calculateSalary(10000, 4000);
    }
}
