import java.util.*;

public class functions {

    public static void print(){
        System.out.println("Hello World");
    }
    public static void calcuateSum(){
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= a+b;

        System.out.println("Sum is "+c);
        sc.close();
    }
    public static int product(int a, int b){
        return a*b;
    }
    public static int factorial(int a){
        int result=1;
        for(int i=1; i<= a; i++){
            result *= i;  
        }
        return result;
    }
    public static int binomialCoefficient(int n, int r){
        int c;
        int nfact = factorial(n);
        int rfact = factorial(r);
        int nmrfact = factorial(n-r);
        c = nfact/(rfact*nmrfact);
        return c;
    }

    public static void main(String[] args) {
        
        System.out.println("Binomial coefficient is "+binomialCoefficient(5,2));
    }
}
