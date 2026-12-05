package intoductionToJava;

public class JVMExecutionDemo {

    static String company = "OpenAI";

    public static void main(String[] args) {

        int a = 10 ;
        int b = 20 ;


        Students s1 = new Students("Jay" , 23) ;

        int result = calculate(a, b) ;

        System.out.println(s1.name);
        System.out.println(result);

        s1 = null ;
    }

    static int calculate(int x, int y) {

        int sum = x + y;

        return sum;
    }
}

class Students {

    String name ;
    int age ;

    Students(String name , int age) {
        this.name = name ;
        this.age = age ;
    }
        }
