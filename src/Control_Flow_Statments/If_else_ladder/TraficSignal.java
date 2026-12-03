package Control_Flow_Statments.If_else_ladder;

public class TraficSignal {
    public static void main(String[] args) {

        System.out.println("Please use seatbelt while driving : ") ;
        System.out.println("Please use helmate while riding bike : ") ;

        String singnal = "" ;
        int no = 0 ;
        while (true) {
            no = (int) Math.random() * 10 ;
            System.out.println(no) ;
            if (no >=1 && no <= 3)
                break ;
        }

        if (no == 1){
            singnal = "red" ;
            System.out.println("Stop , dont move forward" + singnal) ;
        } else if (no == 2) {
            singnal = "yello" ;
            System.out.println("Get ready for move forward" + singnal) ;
        }
        else {
            singnal = "Green" ;
            System.out.println("You can go now" + singnal ) ;
        }

    }
}
