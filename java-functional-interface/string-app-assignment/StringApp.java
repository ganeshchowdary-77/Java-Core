package StringApp;

import java.util.Scanner;

public class StringApp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String input = in.next();
        StringManipulator sm = new StringManipulator();
        StringOperation so = new StringOperation() {
            @Override
            public String operate(String s) {
                throw new UnsupportedOperationException("Unimplemented method 'operate'");
            }
            
        };

        for(;;){
           System.out.println("1. Shout");
           System.out.println("2. Sleep");
           System.out.println("3. Reverse");
           System.out.println("4. Exit"); 
            System.out.print("Enter choice : ");
            int val = in.nextInt();
            switch (val) {
                case 1:
                    so =  (str) -> str.toUpperCase()+"!!!" ;
                    break;
                
                case 2:
                    so = (str) -> str.toLowerCase()+":(" ;
                    break;
            
                case 3:
                    so =  (str) -> {
                        char[] reversed = str.toCharArray();
                        int n = reversed.length - 1;
                        int i = 0;
                        while( i <= n){
                            char c = reversed[n];
                            reversed[n] = reversed[i];
                            reversed[i] = c;

                            i++;
                            n--;
                        }
                        return new String(reversed);
                    };
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
                    break;
            }

            String res = sm.convert(input, so);
            System.out.println("Result : " + res);
        }
    }
}
