package week1.basics;

public class factorial {
    public static void main(String[] args) {
        int n=6;
        int result=1;
        for (int i=1;i<=n;i++){
            result*=i;
        }
        System.out.println(result);
    }
}
