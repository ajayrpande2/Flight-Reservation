//Method Overriding

class parent{
void print(){
System.out.println("parent class");
}
}
class subclass1 extends parent{
void print(){
System.out.println("child 1");
}
}
class subclass2 extends parent{
void print(){
System.out.println("child 2");
}
}
class parent1{
public static void main(String[]a1){
parent p;

p=new subclass1();
p.print();
p=new subclass2();
p.print();
}
}