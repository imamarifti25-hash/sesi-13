public class Exponent {
    static int sum (int m, int n){
        if (n == 0){
            return 1;
        }return m * sum(m, n-1);}

        public static void main (String []args) throws Exception {
            int n = 5;
            int m = 2;
            System.out.println(sum(m,n));
    }
}
