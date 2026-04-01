
//☐  Class name: ReverseDisplay
//☐  Declare: int[] scores = {10, 25, 47, 38, 62, 55, 83}
//☐  Print the array in normal order first
//☐  Then print the same array in reverse order using a for loop starting from the last index
//☐  Do NOT use Arrays.sort() or any method that modifies the array
//📤  Expected Output
//Original order : 10  25  47  38  62  55  83
//Reverse order  : 83  55  62  38  47  25  10
//🏆  Bonus:  Also find and print the sum of the first half and second half of the array separately.
public class ReverseDisplay {
    public static void main(String[]args){
        int[] scores = {10,25,47,38,62,55,83};
        System.out.println("Original Order:");
        for(int a:scores){
            System.out.print( " " + a);
        }

        System.out.println();

      System.out.println("Reverse Order");
            for(int i=scores.length-1; i>=0;i--){
            System.out.print(" " +scores[i]);
        }

        //🏆  Bonus:  Also find and print the sum of the first half and second half of the array separately.
        //total sum
        int sum =0;
       for(int i=0; i<scores.length; i++){
           sum=sum+scores[i];
       }
       System.out.println(" ");
        System.out.println("sum:" +sum);

        //----------------------------------------------
        //1st indexx to mid index
        int sum1 =0;
        for(int i=0; i<scores.length/2; i++){
            sum1=sum1+scores[i];
        }
        System.out.println(" ");
        System.out.println("sum:" +sum1);

      //----------------------------------------------
        //below loop print the mid value to end value
        int sum2 =0;
       int  mid = scores.length/2;
        for(int i=mid;  i<scores.length; i++){
            sum2=sum2+scores[i];
        }
        System.out.println(" ");
        System.out.println("sum:" +sum2);


    }
}
