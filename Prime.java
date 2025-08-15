import java.util.Scanner;
public class Prime{
public static void main(String[] args){
for(int num=2; num<100; num++){
	Boolean isprime = true;
	for(int divisior=2; divisior<=Math.sqrt(num); divisior++){
		if(num % divisior ==0){
			isprime=false;
			break;
		}
	}
	if(isprime){
		System.out.print(num+" ");
	}
}
}
}
