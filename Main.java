class Animal{
	void sound(){
	System.out.println("Animal make sound");
}
}
class Dog extends Animal{
 	void sound(){
  System.out.println("dog barks");
}
}

class Calculater{
  int sum(int a, int b){
	return a+b;
}
 double sum(double a, double b, double c){
 return a+b+c;
}
}
public class Main{
	public static void main(String[] args){
	Animal animal = new Animal();
	animal.sound();
	Animal mydog = new Dog();
	mydog.sound();
       Calculater cal = new Calculater();
    System.out.println("sum : "+cal.sum(20,30));
   System.out.println("sum :"+cal.sum(34.2,36.4,40.2));
}
}