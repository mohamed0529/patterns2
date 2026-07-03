public class nandupattern {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                if (i==j&&i<=2||i==2&&(j<6&&j>1)||i+j==7&&i<=2||j-i==3&&i>=2||i+j==4&&i>=2){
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
