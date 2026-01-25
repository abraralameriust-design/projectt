package AI_jazeerahcomDAO;

import AL_jazeerahcommodel.Employee;
import Data.SinglyLinkedList;

import java.util.List;

public class EmployeeDAO {

    // 🔹 التخزين داخل الذاكرة
    private SinglyLinkedList<Employee> employeeList;

    // 🔹 عداد ID بسيط بدل Auto Increment
    private int idCounter = 1;

    public EmployeeDAO() {
        employeeList = new SinglyLinkedList<>();
    }

    // إضافة موظف
    public void addemployee(Employee employee) {

        // إعطاء ID تلقائي
        employee.setEmployeeId(idCounter++);
        employeeList.addLast(employee);
    }

    // جلب جميع الموظفين
    public List<Employee> getAllEmployees() {
        return employeeList.toList();
    }

    // حذف موظف
    public void deleteEmployee(int id) {
        employeeList.removeIf(e -> e.getEmployeeId() == id);
    }

    // تحديث موظف باستخدام ID
    public void updateEmployee(int id, Employee newEmployee) {

        // نحافظ على نفس الـ ID
        newEmployee.setEmployeeId(id);

        employeeList.updateIf(
                e -> e.getEmployeeId() == id,
                newEmployee
        );
    }

    // عرض (للتجربة)
    public void display() {
        getAllEmployees().forEach(e ->
                System.out.println(
                        e.getEmployeeId() + " | " +
                                e.getName() + " | " +
                                e.getjobTitle()
                )
        );
    }
}