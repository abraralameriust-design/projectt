
package AL_jazeerahcommodel;
import AI_jazeerahcomDAO.EmployeeDAO;
import AI_jazeerahcomDAO.ProductDAO;

import java.time.LocalDate;
import java.util.Arrays;


public class AL_jazeerahComModel {


    public static void main(String[] args) {

        // كل الكود الاختبارى هنا
        Employee emp1 = new Employee(1, "Ali", "1111111", "ali@email.com", "Sales", "N1", 5000);
        Employee emp2 = new Employee(2, "ahmwd", "222222", "ahmed@email.com", "Sales", "N2", 10000);
        Employee emp3 = new Employee(3, "mohammed", "333333", "mohmmed@email.com", "par", "N3", 400);
        Employee emp4 = new Employee(4, "alaa", "4444444", "alaa@email.com", "menger", "N4", 20000);

        Customer cust = new Customer("Sara", "055987654", "Riyadh");

        ProductDetails pd = new ProductDetails(1,"hhh","Phone", "Galaxy S24", "Samsung", "Black", "Korea", "256", "12");
        Product p1 = new Product(1, 3500.0, 0, pd); // الكمية 0 بالبداية

        // شراء من المورد يزيد المخزون
        Supplier sup = new Supplier("Mohammed","055123456","ABC Electronics","011234567");
        PurchaseInvoice purchase = new PurchaseInvoice(202, LocalDate.now(), sup, emp1);
        purchase.addItem(1,p1, 10, p1.getPrice()); // يضيف 10 ويزيد المخزون
        System.out.println("Stock after purchase: " + p1.getQuantityInStock());

        // بيع للعميل ينقص المخزون
        SaleInvoice sale = new SaleInvoice(101, LocalDate.now(), emp1, cust, "Cash");
        sale.addItem(2,p1, 3, p1.getPrice()); // ينقص 3
        sale.printInvoice();
        System.out.println("Stock after sale: " + p1.getQuantityInStock());
    //تجربه استخدام الدوال
        EmployeeDAO empdao =new EmployeeDAO();
        empdao.addemployee(emp1);
        empdao.addemployee(emp2);
        empdao.addemployee(emp3);
        empdao.addemployee(emp4);
        empdao.updateEmployee(1,emp2);
        empdao.deleteEmployee(4);
        empdao.display();

       // System.out.println(" All Employees:");
       // empdao.getAllEmployees().forEach(emp ->
            //    System.out.println(emp.getEmployeeId() + " " + emp.getName())

       // );

    }
}

