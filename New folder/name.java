public class name {
    public static void main(String[] args) {
        for (int i = 1; i <=6; i++) {
            for(int j=1;j<=31;j++){
                if((i==1&& (j!=6)&&j<=10||j==3||j==12||j==15||i==3&&j>=12 &&j<=15||i==5&& j<=10&&j!=6||i+j==22||j-i==20||i==3&&j>=19&&j<=23||j==30||j==27||(i==5||i==1)&&j>=27&&j<=30||j==7&&i<=3||j==10&&i>=3||i==3&&j>=7&&j<=10) &&i<=5||j-i==25&&i>=4){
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
