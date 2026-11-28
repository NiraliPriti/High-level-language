import java.util.*;

class loop {
    public static void main(String args[]){
        // for (int i = 0; i< 11; i++){
        //     System.out.print(i);
        // }

        // int i = 0;
        // while(i< 11) {
        //     System.out.println(i);
        //     i = i + 1;
        // }
        // int i = 0;
        // do { 
        //     System.out.println(i);
        //     i++;
        // }while(i < 10);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter input for sum : ");
        int n = sc.nextInt();

        int sum = 0;
        for ( int i = 0; i <= 10; i++){
            System.out.println(i*n);
        }
    }
}