public class Qpattern {
    public static void main(String[] args) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if(i==0&&j<5||i==4&&j<5||j==0&&i<5||j==4&&i<5||i==j&& i>=2){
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
