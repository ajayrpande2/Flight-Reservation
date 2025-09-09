interface interfaceCon{

private void show(){
System.out.println("priavte method");
}
default  void get(){
System.out.println("yes we can write body inside interface using default keyword");
}
static void find(){
System.out.println("yes we can write body inside interface using static keyword from java 1.8");
}
//static void getAll();

}