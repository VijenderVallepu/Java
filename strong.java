import java.io.*;
import java.util.*;
class strong{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n,sum=0,st,i;
System.out.println("eneter the value");
n=sc.nextInt();
int temp=n;
while(n!=0){
int d=n%10;
int fact=1;
for(i=0; i<d; i++){
fact=fact+fact*i;
}
sum=sum+fact;
n=n/10;
}
if(sum==temp)
{
System.out.println("It is strong number");
}
else{
System.out.println("it is not a strong number");
}


}
}

