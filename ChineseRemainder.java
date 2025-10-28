/**
 * Class to calculate the chinese remainder
 */
public class ChineseRemainder {

    private int b1,b2,b3;
    private int n1,n2,n3;
    private int n;
    private int n1_,n2_,n3_;
    private int r1,r2,r3;
    private int x0;

    /**
     * Custom constructor to represent the form of
     * b1 mod n1, b2 mod n2, b3 mod n3
     * @param b1 integer number
     * @param n1 integer number, has to be coprime with n2 and n3
     * @param b2 integer number
     * @param n2 integer number, has to be coprime with n1 and n3
     * @param b3 integer number
     * @param n3 integer number, has to be coprime with n1 and n1
     */
    public ChineseRemainder(int b1, int n1, int b2, int n2, int b3, int n3) {
        this.b1 = b1;
        this.b2 = b2;
        this.b3 = b3;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        calculateChineseRemainder();
    }

    public static void main(String[] args) {
        if(args.length <= 5) {
            System.out.println("Use with 'b1' 'n1' 'b2' 'n2' 'b3' 'n3'");
            System.exit(0);
        }
        ChineseRemainder cr = new ChineseRemainder(Integer.valueOf(args[0]),
                                       Integer.valueOf(args[1]),
                                       Integer.valueOf(args[2]),
                                       Integer.valueOf(args[3]),
                                       Integer.valueOf(args[4]),
                                       Integer.valueOf(args[5]));
        System.out.println(cr.toString());
    }
    /**
     * Checks if all numbers given to the constructor are coprime
     * Exits program if one of the numbers are coprime with another 
     */
    private void isCoprime() {
        Euklid[] e = {new Euklid(n1, n2),
                      new Euklid(n1, n3),
                      new Euklid(n2, n3)};
        for(int i = 0; i < e.length; i++) {
            if(e[i].getGgd() != 1) {
                System.out.println(e[i].getFirstNumber()+" and "+e[i].getSecondNumber()+" are not coprime!"+
                " The use of the theorem is not possible!");
                System.exit(0);
            }
        }
    }
    /**
     * Method which calculates the chinese remainder. Checks also if all numbers are coprime
     */
    private void calculateChineseRemainder() {
        isCoprime();
        n = n1*n2*n3;
        n1_ = n/n1;
        n2_ = n/n2;
        n3_ = n/n3;

        Euklid e_r1 = new Euklid(n1,n1_);
        Euklid e_r2 = new Euklid(n2, n2_);
        Euklid e_r3 = new Euklid(n3, n3_);

        r1 = e_r1.getBezout()[1];
        r2 = e_r2.getBezout()[1];
        r3 = e_r3.getBezout()[1];

        x0 = b1*r1*n1_+b2*r2*n2_+b3*r3*n3_;
        
    }
    /**
     * toString() Method of the ChineseRemainder class. Outputs in the form:
     * (b1*r1*n1_)+(b2*r2*n2_)+(b3*r3*n3_) = x0
     */
    @Override
    public String toString() {
        String s = "("+String.valueOf(b1)+"*"+String.valueOf(r1)+"*"+String.valueOf(n1_)+")+("+
                    String.valueOf(b2)+"*"+String.valueOf(r2)+"*"+String.valueOf(n2_)+")+("+
                    String.valueOf(b3)+"*"+String.valueOf(r3)+"*"+String.valueOf(n3_)+")"+
                   " = "+x0;
        return s;
    }
}