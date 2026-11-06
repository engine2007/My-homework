public class Operators {
    public static void main(String[] args) {
        //1-3
        int a=8;
        int b=6;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        double c=6.4;
        double d=0.03;
        System.out.println(c+d);
        System.out.println(c-d);
        System.out.println(c*d);
        System.out.println(c/d);
        System.out.println(c%d);
        int x=2*((5+3)*4-8);
        int y=2*5+3*4-8;
        System.out.println(x);
        System.out.println(y);
        //4
        int e=10;
        int f=-88;
        boolean n1=true;
        System.out.println(-e);
        System.out.println(-f);
        System.out.println(92-e);
        System.out.println(!n1);
        System.out.println(!(!n1));
        int x1=3;
        int y1= ++x * 5/x-- + --x;
        System.out.println("x is " + x1);
        System.out.println("y is " + y1);
        //5
        int x2=(int)1.0;
        short y2=(short)1921222;
        System.out.print(2147483647+1);
        long y3=(x2=3);
        boolean a1=false;
        System.out.println(x2);
        System.out.println(y3);
        //6
        int X=10;
        int Y=20;
        System.out.println(X<Y);
        System.out.println(X<=Y);
        System.out.println(X>=Y);
        System.out.println(X>Y);
        //8-10
        int A=10,B=5;
        A=A+B;
        B=A-B;
        A=A-B;
        System.out.println(A);
        int C=101*50;
        System.out.println(C);
        //Bitwise & Logical Operators
        int A1=8;
        int B1=3;
        System.out.println(A1&B1);
        System.out.println(A1^B1);
        System.out.println(A1|B1);
        System.out.println(~A1);
        System.out.println(true||(A1<4));
        System.out.println((B1>=6)||(++A1<=7));
        System.out.println((A1<B1)?A1:B1);
        System.out.println(B1^B1);
        //shift operator
        System.out.println(10<<2);
        System.out.println(-10<<3);
        System.out.println(20>>2);
        System.out.println(15>>3);
        int intel=50;
        System.out.println(intel<<3);
        System.out.println(intel<<4);
    }
}
