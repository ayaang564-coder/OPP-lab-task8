public class Calculator2 {

    class Calculator {

        void sub() {
            int a, b, c;
            a = 5;
            b = 6;
            c = a - b;
            System.out.println("The result is " + c);
        }

        void sub(int a, int b) {
            int c = a - b;
            System.out.println("The result is " + c);
        }

        void sub(float a, int b) {
            double c = a - b;
            System.out.println("The result is " + c);
        }

        void sub(int a, int b, int c) {
            int res = a - b - c;
            System.out.println("The result is " + res);
        }
    }

} //MUHAMAD AYAAN SAP_ID 74107