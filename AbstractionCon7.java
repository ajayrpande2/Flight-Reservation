public abstract class AbstractionCon7{
abstract class Inner{
public void show(){
System.out.println("Inner abstract class");
}
}
}

class OuterImpl extends AbstractionCon7{
class InnerImpl extends Inner{
public void show(){
System.out.println("Inner child class");
}
}
public static void main(String[]args){
OuterImpl a=new OuterImpl();
AbstractionCon7.Inner in=a.new InnerImpl();
in.show();
}
}