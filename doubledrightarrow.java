public class doubledrightarrow {
    public static void main(String[] args) {
         for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if(i==2&&j<=3||i==4&&j<=3||i==3&&j==0||j==3&&i!=3||j-i==3||i+j==9){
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
    

