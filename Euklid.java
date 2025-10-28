import java.util.ArrayList;

/**
 * Class Euklid calculates the GGD of two numbers
 */
public class Euklid {

    private int firstNumber;
    private int secondNumber;
    private int ggd;
    private ArrayList<int[]> arr;
    private int[] bezout;
    /**
     * Custom Constructor, takes two numbers and calculates ggd and bezout coeffizient
     * @param firstNumber first number to be used to calculate the ggd (a)
     * @param secondNumber second number to be used to calculate the ggd (b)
     */
    public Euklid(int firstNumber, int secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.arr = new ArrayList<int[]>();
        this.bezout = new int[2];
        calculateGGD();
        calculateBezout();
    }

    public static void main(String[] args) {
        if(args.length <= 0) {
            System.out.println("Use with 'Euklid 'first number' 'second number'");
            System.exit(0);
        }
        Euklid e = new Euklid(Integer.valueOf(args[0]), Integer.valueOf(args[1]));
        System.out.println(e.toString());
        System.exit(0);
    }

    /**
     * Method which calculates the greatest common divisor of the two numbers
     * given to the constructor
     */
    private void calculateGGD() {
        int i = 1;
        int a = firstNumber;
        int b = secondNumber;
        while(true) {
            int q = 0;
            int r = a % b;
            if(i != 1) {
                a = b;
                b = r;
                r = a % b;
            }
            int tmp = b;
            while(a >= tmp) {
                q++;
                tmp += b;
            }
            int[] iArr = new int[6];
            iArr[0] = a;
            iArr[1] = b;
            iArr[2] = q;
            iArr[3] = r;
            i++;
            arr.add(iArr);
            if(r == 0) {
                break;
            }
        }
        ggd = arr.get(arr.size()-1)[1];
    }
    /**
     * This method calculates the bezout coeffizient of the two numbers given to the constructor
     * The ggd must be calculated before
     */
    private void calculateBezout() {
        int i = arr.size()-1;
        while(i >= 0) {
            if(i == arr.size()-1) {
                bezout[0] = 0;
                bezout[1] = 1;
                arr.get(i)[4] = 0;
                arr.get(i)[5] = 1;
            }
            else {
                int tmp = bezout[0];
                bezout[0] = bezout[1];
                bezout[1] = tmp - arr.get(i)[2]*bezout[1];
                arr.get(i)[4] = bezout[0];
                arr.get(i)[5] = bezout[1];
            }
            i--;
        }
    }

    /**
     * The toString() Method of this class. Represents the ggd as a table with all necessary steps
     * Also this method returns the bezout coeffizient and the final form of the formula
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("");
        s.append(String.format("|%-4s|%-4s|%-4s|%-4s|%-4s|%-4s|%-4s|\n","i","a","b","q","r","x","y"));
        for(int i = 0; i < arr.size(); i++) {
            s.append(String.format("|%-4d|%-4d|%-4d|%-4d|%-4d|%-4s|%-4s|\n",i+1,arr.get(i)[0],arr.get(i)[1],
                                    arr.get(i)[2],arr.get(i)[3],arr.get(i)[4],arr.get(i)[5]));
        }
        s.append("The ggt of "+firstNumber+" and "+secondNumber+" is "+ggd+"\n");
        s.append("The bezout coefficient are "+bezout[0]+" and "+bezout[1]+"\n");
        s.append("The whole formula has the form: "+firstNumber+"*"+bezout[0]+"+"+secondNumber+"*"+bezout[1]);
        return s.toString();
    }
    /**
     * Getter for the ggd
     * @return the ggd of the two numbers given to the constructor
     */
    public int getGgd() {
        return ggd;
    }
    /**
     * Getter method for the first number (a)
     * @return the first number (a)
     */
    public int getFirstNumber() {
        return firstNumber;
    }
    /**
     * Getter method for the second number (a)
     * @return the second number (b)
     */
    public int getSecondNumber() {
        return secondNumber;
    }
    /**
     * Getter method for the bezout coeffizient
     * @return an array, [0] is the first bezout coeffizient [1] the second bezout coeffizient
     */
    public int[] getBezout() {
        return bezout;
    }
}