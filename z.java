interface x{
void show();
}

interface y{
void show(int a);
}

class Z implements x,y{
public void show(){
System.out.println("Hello");
}
public void show(int a){
System.out.println("Hi");
}

public static void main(String[]args){
Z z=new Z();
z.show();
z.show(10);
}
}