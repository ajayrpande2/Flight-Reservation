public abstract class AbstractionCon2{
abstract public void get();
public String show(){
System.out.println("accessing parent method ");
return null;
}
}

class A16 extends AbstractionCon2{
public void get(){
System.out.println("A class");
}
public static void main(String[] args){
AbstractionCon2 a=new A16();
a.show();
a.get();

}

}