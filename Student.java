// public class Student {

//     public static void main(String[] args) {
//         ClassRoom s1 = new ClassRoom();
//         // method Access
//         s1.Data();
//         s1.Sum();
//         // vaiable access
//         int output = s1.a;
//         System.out.println(output + "\n");
//     }
// }

// // New Class

// class ClassRoom {

//     int a = 100;
//     int b = 200;

//     // Method
//     public void Data() {
//         int c = a + b;
//         System.out.println(c);
//     }

//     public void Sum() {
//         System.out.println(10 + 10);
//     }
// }

// Class Use kore duita vaibale er moddhe sum, sub, mul, div

public class Student {

    public static void main(String[] args) {

        Sum s1 = new Sum();
        Sub s2 = new Sub();
        Mul s3 = new Mul();
        Div s4 = new Div();

        // Method Access with arguments

        s1.data(10, 20);
        s2.data(10, 20);
        s3.data(10, 20);
        s4.data(10, 20);

    }
}

// Classes
class Sum {

    // Method call with parameteres
    public void data(int a, int b) {
        // System.out.println(a + b);
    }
}

class Sub {

    public void data(int a, int b) {
        // System.out.println(a - b);
    }
}

class Mul {

    public void data(int a, int b) {
        // System.out.println(a * b);
    }
}

class Div {

    public void data(int a, int b) {
        // System.out.println(a / b);
    }
}