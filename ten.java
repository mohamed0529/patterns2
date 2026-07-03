public class ten {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                if(j==2||i==4 &&j<=4||i+j==2||(j>5&& (i==0||i==4))||j==6||j==9){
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
