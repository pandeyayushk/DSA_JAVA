package BigNumbers;

import java.math.BigInteger;

public class BigInt {

    public static BigInteger Factorial(int num){
        BigInteger ans=BigInteger.valueOf(1);
        for(int i=2;i<=num;i++){
            ans=ans.multiply(BigInteger.valueOf(i));
        }
        return ans;
    }
    public static void main(String[] args) {
        BigInteger A= BigInteger.valueOf(11111111);
        BigInteger B= BigInteger.valueOf(11111111);
        //Constants
        BigInteger C= BigInteger.ONE;
        System.out.println(C);
        C=BigInteger.ZERO;
        System.out.println(C);
        C=BigInteger.TEN;
        System.out.println(C);
        BigInteger S=A.add(B);
        System.out.println(S);

        System.out.println(A.multiply(B));
        // For a large number outside the range of long pass as string
        BigInteger D=new BigInteger("2222222222222222222222222222");
        System.out.println(D.add(A));
        System.out.println(Factorial(232));
    }
    
}