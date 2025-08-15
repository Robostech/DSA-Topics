public class reverseNumber {
    public static void main(String[] args) {

        int number = 20042004;

        int finalNum = 0;

        while (number > 0) {

            int lastDigit = number % 10;

            // System.out.print(lastDigit);

            finalNum = finalNum * 10 + lastDigit;

            number = number / 10;

        }
        System.out.println(finalNum);
    }
}
