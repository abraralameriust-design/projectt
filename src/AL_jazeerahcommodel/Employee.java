package AL_jazeerahcommodel;

public class Employee extends Person {
    private int employeeId;
    private String email;
    private String jobTitle;
    private String nationalId;
    private double salary;

    public Employee(int employeeId, String name, String phone, String email,
                    String jobTitle, String nationalId, double salary) {
        super(name, phone);
        this.employeeId = employeeId;
        this.email = email;
        this.jobTitle = jobTitle;
        this.nationalId = nationalId;
        this.salary = salary;
    }


    public Employee( String name, String phone, String email,
                     String jobTitle, String nationalId, double salary) {
        super(name, phone);

        this.email = email;
        this.jobTitle = jobTitle;
        this.nationalId = nationalId;
        this.salary = salary;
    }



    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getemail() { return email; }
    public void setemail(String email) { this.email = email; }

    public String getjobTitle() { return jobTitle; }
    public void setjobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getnationalId() { return nationalId; }
    public void setnationalId(String nationalId) { this.nationalId= nationalId;}

    public double getSalary() { return salary;}

    public void setSalary(double salary) {this.salary = salary;}





    @Override
    public boolean displayInfo() {
        System.out.println("Employee: " + getName() + ", Job: " + jobTitle + ", Salary: " + salary);
        return false;
    }
}


