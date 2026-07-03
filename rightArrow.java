public class rightArrow {
    public static void main(String[] args) {
         for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                if(i==2||j-i==3||i+j==7){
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
