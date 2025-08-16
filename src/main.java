import java.util.Scanner;

public class Calculator {
    public static float add(float a,float b) {return a+b;}
    public static float sub(float a,float b) {return a-b;}
    public static float mul(float a,float b) {return a*b;}
    public static float div(float a,float b) {
        if(b == 0.0) {
            System.out.println("Error: Division by 0!");
            System.exit(1);
        }
        return a/b;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("\nPick one: ");
        if(!scan.hasNextInt()) {
            System.out.println("Error: Invalid input");
            System.exit(1);
        }
        int choise = scan.nextInt();

        if(choise < 1 || choise > 4) {
            System.out.println("Error: Invalid choise");
            System.exit(1);
        }
        
        System.out.print("Enter 1st number: ");
        if(!scan.hasNextFloat()) {
            System.out.println("Error: Invalid input");
            System.exit(1);
        }
        float num1 = scan.nextFloat();

        System.out.print("Enter 2nd number: ");
        if(!scan.hasNextFloat()) {
            System.out.println("Error: Invalid input");
            System.exit(1);
        }
        float num2 = scan.nextFloat();

        scan.close();
        switch (choise) {
            case 1: System.out.println(num1+" + "+num2+" = "+add(num1,num2)); break;
            case 2: System.out.println(num1+" - "+num2+" = "+sub(num1,num2)); break;
            case 3: System.out.println(num1+" * "+num2+" = "+mul(num1,num2)); break;
            case 4: System.out.println(num1+" / "+num2+" = "+div(num1,num2)); break;
        }
    }
}
