class zigzag{
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 13; j++) {
                if(i+j==4||j-i==4||i+j==12){
                    System.out.print(" *");
                }
                else{
                    System.out.print("  ");

                }
                
                
            }
            System.out.println();
            
        }
        
    }
    
}