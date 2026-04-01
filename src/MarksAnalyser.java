//☐  Class name: MarksAnalyser
//☐  Declare: int[] marks = {85, 92, 47, 78, 55, 91, 63, 70}
//☐  Calculate and display: Total marks, Average marks (2 decimal places)
//☐  Find and display: Highest mark and Lowest mark
//☐  Count: Number of students who passed (marks >= 50) and failed (marks < 50)
//☐  Display all results in a formatted report card
//
//
//📤  Expected Output
//======= EXAM RESULT SUMMARY =======
//Marks 	: 85 92 47 78 55 91 63 70
//Total 	: 581
//Average   : 72.63
//Highest   : 92
//Lowest	: 47
//Passed	: 7 students
//Failed	: 1 student
//====================================

public class MarksAnalyser {
    public static void main(String[] args){
        int[] marks = {85, 92, 47, 78, 55, 91, 63, 70};
        int passed = 0;
        int fail = 0;
        int sum = 0;
        int avg=0;
        int highest=marks[0];
        int lowest = marks[0];
        System.out.print("Marks:");

        for(int i=0; i<marks.length;i++){
            System.out.print( marks[i]+" ");
            sum = sum+marks[i];
            avg = sum/marks.length;

            if(highest<marks[i]){
                highest= marks[i];
            } else if (lowest>marks[i]){
                lowest = marks[i];
            }

            if (marks[i]>=50){
                passed = passed+1;
            }

            if (marks[i]<=50){
                fail = fail+1;
            }

        }
        System.out.println(" ");

        System.out.println("SUM:" +sum);
        System.out.println("AVG:" +avg);
        System.out.println("Higest:" +highest);
        System.out.println("lowest:" +lowest);
        System.out.println("Passed:" +passed);
        System.out.println("fail:" +fail);



    }

}
