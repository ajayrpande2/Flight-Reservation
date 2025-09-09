public abstract class AbstractionCon5{
int i;
AbstractionCon5( int s){
	i= s;
System.out.println(i);
}
public abstract void get();

public String show(){
System.out.println("Accessing parent class");
return null;
}
}


class A19 extends AbstractionCon5{
A19(int a){
super(a);
}
public void get(){
System.out.println("A class");
}
 static public void main(String[] args){
A19 ab=new A19(10);

ab.get();
ab.show();


}
}