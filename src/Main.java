import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try {
            NaturalInteger naturalInteger = new NaturalInteger(7);
            System.out.println(naturalInteger.decramentTheNumberByurChoice(9));

        }catch (NegativeNumberException e){
            System.out.println(e.getMessage() );
            System.out.println("error number = " + e.geterrorN());
        }
    }



}
