public abstract class AbstractionCon4{
int i;
AbstractionCon4(){
i= 100;
System.out.println(i);
}
public abstract void get();

public String show(){
System.out.println("Accessing parent class");
return null;
}
}


class A17 extends AbstractionCon3{
A17(int a){
super();
}
public void get(){
System.out.println("A class");
}
 static public void main(String[] args){
A17 a=new A17();

a.get();
a.show();


}
}