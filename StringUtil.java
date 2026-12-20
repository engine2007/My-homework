public class StringUtil {
    //1
    public static String str(String a, String b) {
        return a+b;
    }
    public static String str(int a, int b, String c) {
        return a+b+c;
    }
    public static String str(String a, int b, String c) {
        return a+b+c;
    }
    public static String str(String a, int b, int c, String d) {
        return a+b+c+d;
    }
    //2
    public static String str(String a) {
        return a.replace(' ', '\n');
    }
    //3
    public static String reverse(String a) {
        String b="";
        for (int i = a.length() - 1; i >= 0; i--) b += a.charAt(i);
        return b;
    }
    //4
    public static int count(String line, String token) {
        int count = 0;
        for (int i = 0; i < line.length() - 1; i++) {
            if(line.charAt(i)=='i'&&line.charAt(i+1)=='n'){
                count++;
            }
        }
        return count;
    }
    //5
    public static String upper(String a) {
        String b=a.toUpperCase();
        return b;
    }
    public static StringBuilder upperb(StringBuilder a){
        StringBuilder b=new StringBuilder(a.toString().toUpperCase());
        return b;
    }
    //6
    public static void counter(String h, int a) {
        System.out.print(h);
        for(int i=0;i<20-a;i++){
            System.out.print('*');
        }
    }
    //7
    public static void remove(String h) {
        for(int i=0;i<h.length();i++){
            if(h.charAt(i)!='a'){
                System.out.print(h.charAt(i));
            }
        }
    }
    public static void remove(StringBuilder h) {
        for(int i=0;i<h.length();i++){
            if(h.charAt(i)!='a'){
                System.out.print(h.charAt(i));
            }
        }
    }
    //8
    public static void replace(String h) {
        for(int i=0;i<h.length();i++){
            if(h.charAt(i)=='a'){
                System.out.print('*');
            }else{
                System.out.print(h.charAt(i));
            }
        }
    }
    //9
    public static void bigger(String h) {
        int count=0;
        int m=0;
        int index=0;
        for(int i=0;i<h.length();i++){
            if(h.charAt(i)==' '||i==h.length()-1){
                if(count>m){
                    m=count;
                    index=i;
                }
                count=0;
            }else{
                count++;
            }
        }
        for(int i=index-m;i<index+1;i++){
            System.out.print(h.charAt(i));
        }
    }
    //10
    public static int index(String h, String c) {
        for(int i=0;i<h.length();i++){
            if(h.charAt(i)==c.charAt(0)){
                return i;
            }
        }
        return -1;
    }
    //11
    public static void printSubLine(String h, int n) {
        for(int i=0;i<n;i++){
            System.out.print(h.charAt(i));
        }
    }
    public static void printSubLine(StringBuilder h,int n) {
        for(int i=0;i<n;i++){
            System.out.print(h.charAt(i));
        }
    }
    //12
    public static boolean notempty(String line) {
        return line != null && !line.isEmpty();
    }
    //13
    public static void longer(String h) {
        int count=0;
        int m=0;
        int index=0;
        for(int i=0;i<h.length();i++){
            if(h.charAt(i)==','||i==h.length()-1){
                if(count>m){
                    m=count;
                    index=i;
                }
                count=0;
            }else{
                count++;
            }
        }
        for(int i=index-m;i<index;i++){
            System.out.print(h.charAt(i));
        }
        if(index+1==h.length()){
            System.out.print(h.charAt(index));
        }
    }
    public static void main(String[] args) {
        //1
        System.out.println(str("hello", "world"));
        System.out.println(str(1, 2, "hello"));
        System.out.println(str("1", 2, "hello"));
        System.out.println(str("hello", 1, 2, "world"));
        //2
        String A = "We are living in";
        System.out.println(str(A));
        //3
        String actual = "sample";
        System.out.println(reverse(actual));
        //4
        String line= "We are living in an yellow submarine. We don't  have anything";
        String token = "in";
        System.out.println(count(line, token));
        //5 string
        String a="hello world";
        System.out.println(upper(a));
        //5 stringbuild
        StringBuilder a1=new StringBuilder("hello world");
        System.out.println(upperb(a1));
        //6
        String h="Armenia";
        counter(h, h.length());
        System.out.println(" ");
        //7
        String h1="We are living in an yellow submarine. We don't  have anything";
        remove(h1);
        System.out.println(" ");
        StringBuilder a2=new StringBuilder("We are living in an yellow submarine. We don't  have anything");
        remove(a2);
        System.out.println(" ");
        //8
        replace(h1);
        System.out.println(" ");
        //9
        bigger(h1);
        System.out.println(" ");
        //10
        System.out.println(index(h1, "a"));
        //11
        printSubLine(h1,8);
        System.out.println(" ");
        printSubLine(a2,9);
        System.out.println(" ");
        //12
        System.out.println(notempty(h1));
        //13
        String h5="We, are, living, in an, yellow, submarine, We don't,  have anything";
        longer(h5);
    }
}
