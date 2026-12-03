package intoductionToJava;

class Student {
    static {
        System.out.println("1 : Static bloc execution ") ;
    }

    Student() {
        System.out.println("2 : Student constuctor execution ") ;
    }
}
public class ExecutionFlow {

    public static void main(String[] args) {
        System.out.println(" Main method Execution ") ;

        Student s = new Student() ;

        System.out.println("Object creation") ;
    }
}
