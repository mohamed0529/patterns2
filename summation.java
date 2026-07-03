public class summation {
    public static void main(String[] args) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 5; j++) {
                if (i==0||i==8||i==j&&i<=4||i+j==8){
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
