class Animal{
public void animalSound(){
System.out.println("My pet");
return null;
}

}

class Dog extends Animal{
public void animalSound(){
System.out.println("sleeps");
return null;
}

}

public static void main(String[]a1){
Animal a=new Animal();
Animal mydog =new Dog();
a.animalSound();
mydog.animalSound();
}