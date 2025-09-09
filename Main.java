class Animal{
void makeSound(){
System.out.println("Making sound");

}

}

class Dog extends Animal{
void makeSound(){
System.out.println("barking");

}	
}

class Cat extends Animal{
void makeSound(){
System.out.println("Meowing");
}
}
class Main{
public static void main(String[]a1){
Animal animal1=new Dog();
animal1.makeSound();
Animal animal2=new Cat();
animal2.makeSound();
}

}