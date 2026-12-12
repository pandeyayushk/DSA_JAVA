package LargeString;

import java.util.Random;

public class SB {

    //Mutable , efficient and thread safe
    //Different with String Builder is thread safety
    //String Builder is generally faster as thread safety make string buffer slower
    public static void main(String[] args) {
        StringBuffer sB=new StringBuffer();
        sB.append("Hello");
        sB.insert(5, " World");
        sB.replace(6, sB.length(), "wORLD");
        String str=sB.toString();
        System.out.println(str);
        String rstr=generate(10);
        System.out.println(rstr);

        // Replacing white spaces

        String wsstr="hhr  f gd gfd  g d g dgfg";
        System.out.println(wsstr);
        System.out.println(wsstr.replaceAll("\\s", ""));
    }
    static String generate(int size){
        StringBuffer sB=new StringBuffer();
        Random random=new Random();
        for (int i = 0; i < size; i++) {
            int randomChar=97+(int)(random.nextFloat()*26);
            sB.append((char)randomChar);
        }
        return sB.toString();
    }
}
