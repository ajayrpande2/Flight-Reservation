// Method overloading By using
// Different Types of Arguments

class calc{
static int multiply(int a, int b){
return a*b;
}


static double multiply(double a, double b){
return a*b;
}

public static void main(String[]a1){
System.out.println(calc.multiply(2,4));
System.out.println(calc.multiply(2.2,4.4));
}
}

