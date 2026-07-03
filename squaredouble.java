 class squaredouble{
    public static void main(String[] args) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 8; j++) {
                if (i==0||j==0||i==8||j==7||(i==2||i==6)&&(j>=2&&j<=5)||(j==2||j==5)&&(i>=2&&i<=6)){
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