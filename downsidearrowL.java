public class downsidearrowL {
public static void main(String[] args) {
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <=5; j++) {
                if (j==3||i+j==4||j-i==2||i+j==11||i-j==5){
                    System.out.print("* ");
                    
                }
                else{
                    System.out.print("  ");
                }

                
            }
            System.out.println();
            
        }
    }
    
}
