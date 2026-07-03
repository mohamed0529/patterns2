public class doubledleftarrow {
    public static void main(String[] args) {
         for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {
                if(j>=4&&(i==2||i==4)||i==3&&j==5||j==3&&i!=3||i+j==3||i-j==3){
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
