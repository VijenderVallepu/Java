import java.util.Scanner;

public class Fac{

    public static int  rotial(int n){
        if(n==0 || n== 1){
            return 1;
        }
        
            return n*rotial(n-1);
        
    }
    

public static  void main(String[] args){
    int t=3;
    while(t-->0){
    Scanner sc = new Scanner(System.in);
    int ak = sc.nextInt();
    System.out.println("number"+rotial(ak));

}
}
}