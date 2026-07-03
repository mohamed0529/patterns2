public class house {
    
    
 public static void main(String[] args) {
         for (int i = 0; i < 9; i++) {
             for (int j = 0; j < 9; j++) {
                if(i+j==4||j-i==4||(j==1||j==7)&&i>=3||i==8&&j!=0&&j!=8||i==4||i>=5&&i<=7&&j>=3&&j<=5&&!(i==6&&j==4)){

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

