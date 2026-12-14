package BigNumbers;

import java.math.BigDecimal;

public class Decimal {
    public static void main(String[] args) {
        double a=0.03;
        double b=0.04;
        System.out.println(b-a);
        BigDecimal A=new BigDecimal("0.03");
        BigDecimal B=new BigDecimal("0.04");
        System.out.println(B.subtract(A));
    }
}
