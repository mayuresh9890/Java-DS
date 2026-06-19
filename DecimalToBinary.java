public class DecimalToBinary {
    public static void main(String args[]) {
        int decNum = 5;
        int pow = 1;
        int result = 0;
        int rem = 0;
        while (decNum > 0){
            rem = decNum % 2;
            decNum = decNum / 2;
            result += rem * pow;
            pow = pow * 10;

        }
        System.out.println("Welcome to 2026");
        System.out.println("Result :: " + result);
    }
}