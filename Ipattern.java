public class Ipattern {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            for (int j = 0; j <5 ; j++) {
                if(i==4||j==2||i==0){
                    System.out.print(" *");
                }
                else{
                    System.err.print("  ");
                }
                
            }
            System.out.println();
           
        }
    }
    
}
