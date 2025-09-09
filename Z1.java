interface x{
public String show();
}

interface y{
public void get(int a);
}

class Z1 implements x,y{
public String show(){
System.out.println("Hello");
return null;
}
public void get(int a){
System.out.println("Hi");
}

public static void main(String[]args){
Z1 z=new Z1();
z.show();
z.get(10);
}
}