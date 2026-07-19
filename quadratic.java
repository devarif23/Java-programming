import java.util.Scanner;

public class quadratic {
    public static void main() {
        Equetion obj = new Equetion();

        obj.Data();

    }
}

class Equetion {
    double a, b, c, d, X1, X2;

    public void Data() {

        Scanner keyBord = new Scanner(System.in);

        System.out.println("Enter a: ");
        a = keyBord.nextDouble();
        System.out.println("Enter b: ");
        b = keyBord.nextDouble();
        System.out.println("Enter c: ");
        c = keyBord.nextDouble();

        d = (b * b) - (4 * a * c);
        if (d > 0) {
            // x1 = (-b + Math.sqrt(d)) / (2 * a);
            // x2 = (-b - Math.sqrt(d)) / (2 * a);
            X1 = -b + Math.sqrt(d) / 2 * a;
            X2 = -b + Math.sqrt(d) / 2 * a;

            System.out.println("First Root = " + X1);
            System.out.println("Second Root = " + X2);
        }

        else if (d == 0) {
            X1 = -b / 2 * a;
            System.out.println("Root 2 :  " + X1);
        }

        else {
            System.out.print("Root hbe nah ");
        }
        keyBord.close();
    }

}
