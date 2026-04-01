//☐  Class name: PriceAccess
//☐  Declare: double[] prices = {299.99, 149.50, 499.00, 89.99, 199.00, 349.75, 649.00}
//☐  Print the first element using index 0
//☐  Print the last element using index (length - 1) — do NOT hardcode the index number
//☐  Print the middle element (index = length / 2)
//☐  Print the length of the array
//output --------------------
//Array length   : 7
//First price	: Rs.299.99
//Last price 	: Rs.649.00
//Middle price   : Rs.89.99
//bonus :   Print all prices that are below Rs.300 using a for loop.



public class PriceAccess {

    public static void main(String[] args){
        double[] prices = {299.99, 149.50, 499.00, 89.99, 199.00, 349.75, 649.00 };
        System.out.println(prices.length);
        System.out.println("First Price :" +prices[0]);
        System.out.println("Last Price:" +prices[prices.length-1]);
        System.out.println("Middle Price:" +prices[prices.length/2]);

     for(int i=0; i<prices.length;i++){
         if(prices[i]<=300.00){
             System.out.println(" prices less than 300:" +prices[i]);
         }
     }
    }
}



