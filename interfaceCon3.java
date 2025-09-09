interface interfaceCon3{

public void show();
default void get(){
System.out.println("yes we can write body inside interface using default");
}
static void find(){
System.out.println("yes we can write body inside interface using static keyword");
}
default abstract static void getAll();
}