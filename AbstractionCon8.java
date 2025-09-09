public abstract class AbstractionCon8{
class Inner{
public void show(){
System.out.println("Inner abstract class");
}
}
}

class OuterImpl extends AbstractionCon8{
class InnerImpl extends Inner{
}
public static void main(String[]args){
OuterImpl a=new OuterImpl();
AbstractionCon8.Inner in=a.new InnerImpl();
in.show();
}
}