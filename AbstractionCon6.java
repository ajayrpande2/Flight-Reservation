public abstract class AbstractionCon6{
abstract class Inner{
public void show(){
System.out.println("Inner abstract class");
}
}
}

class OuterImpl extends AbstractionCon6{
class InnerImpl extends Inner{

}
public static void main(String[]args){
OuterImpl a=new OuterImpl();
AbstractionCon6.Inner in=a.new InnerImpl();
in.show();
}
}