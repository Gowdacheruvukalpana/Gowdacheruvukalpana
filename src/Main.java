//☐  Class name: TemperatureDisplay
//☐  Declare: int[] temp = {32, 35, 29, 33, 37, 31}
//☐  Use a for loop to print each element with its index
//☐  Use a for-each loop to print the same values again without the index
//Day 1 [index 0] : 32°C
public class Main {
    public static void main(String[] args) {
        int[] temp = {32,35,29,33,37,31};
        for(int i =0; i<temp.length;i++){
            System.out.println("Day"  +(i+1)+ "  index" + i + ": " + temp[i]+"°C");
        }
        System.out.println( );

    }
}