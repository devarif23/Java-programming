public class loopSum {

    public static void main(String[] args) {
        Add s1 = new Add();
        // System.out.println(s1);

        s1.Data();
    }

}

class Add {

    int sum = 1;

    public void Data() {
        for (int i = 1; i <= 5; i++) {
            sum = sum * i;
        }
        System.out.println(sum);
    }

}