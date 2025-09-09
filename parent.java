//Method Overriding

class parent{
void print(){
System.out.println("parent class");
}
}
class subclass1 extends parent{
void print(){
System.out.println("subclass 1");
}
}
class subclass2 extends parent{
void print(){
System.out.println("subclass 2");
}

public static void main(String[]a1){
parent p;

p=new subclass1();
p.print();
p=new subclass2();
p.print();
}
}