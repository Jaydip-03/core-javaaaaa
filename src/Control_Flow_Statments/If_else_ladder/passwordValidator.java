package Control_Flow_Statments.If_else_ladder;

import java.util.Scanner;

public class passwordValidator {
    static void main(String[] args) {

        String storedPass = "abc123" ;

        String pass = new Scanner(System.in).next() ;

        if (storedPass.equals(pass)) {
            System.out.println("Congratution Login Successfully") ;
        }
        else {
            System.out.println("invalid password")  ;
        }
    }
}
