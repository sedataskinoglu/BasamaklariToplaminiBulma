import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int result=0;

        Scanner sc = new Scanner(System.in);
        System.out.print("bir sayi giriniz:");
        int number = sc.nextInt();

        int tempNum=number;

        while (tempNum != 0){
            int temp = tempNum % 10;
            result += temp;
            tempNum /= 10;
        }
        System.out.println("basamaklari toplami:" +result);

    }
}