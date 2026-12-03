package TryAndError;

class DepartmentServise {
    public void showDepartments() {
        System.out.println("It, Sales , Banking") ;
    }
}

class EmployeeService {
    DepartmentServise departmentServise ;

    public EmployeeService(DepartmentServise departmentServise) {
        this.departmentServise = departmentServise ;
    }

    public void showEmployee() {
        System.out.println("Peter") ;
        departmentServise.showDepartments() ;
    }
}






public class Demo {

   public static void main(String[] args) {

       DepartmentServise d = new DepartmentServise() ;
       EmployeeService e = new EmployeeService(d) ;
       e.showEmployee() ;



    }
}
