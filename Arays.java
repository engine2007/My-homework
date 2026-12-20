import java.util.Arrays;
public class Arays {
    //1
    public static void drakan(int [] a){
        for(int i=0;i<a.length;i++){
            if(a[i]>0){
                System.out.print(a[i]);
                System.out.print(" ");
            }
        }
        System.out.println(" ");
    }
    //2
    public static void reverse(short [] a){
        for(int i=a.length-1;i>=0;i--){
            System.out.print(a[i]);
            System.out.print(" ");
        }
        System.out.println(" ");
    }
    //3
    public static long biggest(long [] a){
        long m=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>m){
                m=a[i];
            }
        }
        return m;
    }
    //4
    public static float smallest(float [] a){
        float m=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]<m){
                m=a[i];
            }
        }
        return m;
    }
    //5
    public static void copy(int [] a, int [] b){
        for(int i=0;i<a.length;i++){
            b[i]=a[i];
        }
        for(int i=0;i<b.length;i++){
            System.out.print(b[i]+" ");
        }
        System.out.println(" ");
    }
    //6
    public static void gumar(int [] a, int [] b){
        int [] c=new int[a.length];
        for(int i=0;i<a.length;i++){
            c[i]=a[i]+b[i];
            System.out.print(c[i]+" ");
        }
        System.out.println(" ");
    }
    //7
    public static int count(int [] a, int k){
        int count=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==k){
                count++;
            }
        }
        return count;
    }
    //8
    public static void triples(int [] a){
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                for(int k=j+1;k<a.length;k++){
                    System.out.print(a[i]+","+a[j]+","+a[k]+"\n");
                }
            }
        }
    }
    //9
    public static void sort(int [] b){
        int []a=new int[b.length];
        for(int i=0;i<b.length;i++){
            a[i]=b[i];
        }
        Arrays.sort(a);
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println(" ");
    }
    //10
    public static void order(int [] a){
        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                System.out.print(a[i]+" ");
            }
        }
        for(int i=0;i<a.length;i++){
            if(a[i]%2!=0){
                System.out.print(a[i]+" ");
            }
        }
        System.out.println(" ");
    }
    //11
    public static void removezero(int [] a){
        for(int i=0;i<a.length;i++){
            if(a[i]!=0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println(" ");
    }
    //12
    public static void bigorder(int[] a) {
        int m=0;
        int count=0;
        int index=0;
        for(int i=0;i<a.length-1;i++){
            if(a[i]<=a[i+1]){
                count++;
            }else if(a[i]>a[i+1]||i==a.length-2){
                if(count>m){
                    m=count;
                    index=i+1;
                }
                count=0;
            }
        }
        for(int i=index-m-1;i<index;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println(" ");
    }
    //13
    public static int binary(int [] a){
        int m=0;
        for(int i=0;i<a.length;i++){
            int b=1;
            for(int j=1;j<a.length-i;j++){
                b=b*2;
            }
            b=b*a[i];
            m+=b;
        }
        return m;
    }
    //14
    public static void mainankyun(int [][] a){
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println(" ");
        }
    }
    //15
    public static void reverse2(int [][] a){
        int [][]b=new int[a.length][a.length];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                b[i][j]=a[j][i];
            }
        }
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                System.out.print(b[i][j]+" ");
            }
            System.out.println(" ");
        }
    }
    //16
    public static boolean check(int [][] a){
        for(int i=0;i<a.length;i++){
            int m=0;
            for(int j=0;j<a.length;j++){
                m+=a[i][j];
            }
            if(m%2!=0)
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        //1
        int [] n = {-1,2,3,-4,5};
        drakan(n);
        //2
        short [] s = {-1,2,3,-4,5};
        reverse(s);
        //3
        long [] l={-1,2,3,-4,5};
        System.out.println(biggest(l));
        //4
        float [] f = {-1.5f,2,3f,-4.5f};
        System.out.println(smallest(f));
        //5
        int [] m = new int[n.length];
        copy(n,m);
        //6
        gumar(m,n);
        //7
        System.out.println(count(m,3));
        //8
        triples(n);
        //9
        sort(n);
        //10
        order(n);
        //11
        int[] arr={1,1,0,0,1,1};
        removezero(arr);
        //12
        bigorder(n);
        //13
        System.out.println(binary(arr));
        //14
        int [][]a={{1,2,3},{4,5,6},{7,8,9}};
        mainankyun(a);
        //15
        reverse2(a);
        //16
        System.out.println(check(a));
    }
}
