public class Wpattern {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            
            for (int j = 0; j < 9; j++) {
              
                if(j==0||j==8 ||i+j==4||j-i==4){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
               
                
            }
            System.out.println();
        }
    }
    
}
