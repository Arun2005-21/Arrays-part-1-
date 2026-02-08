    package Sorting;

    import java.util.Scanner;

    public class largest1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();
            int num3 = sc.nextInt();

            if(num1 >num2 && num1 > num3 ){
                System.out.println( "largest" + num1);

            }else if( num2 > num1 && num2 > num3){
                System.out.print("largest" + num2);
            }else{
                System.out.print("largest" + num3);
            }
        }
        
    }
