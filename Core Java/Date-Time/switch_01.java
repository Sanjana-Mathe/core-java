import java.util.Scanner;

public class switch_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Enter number :");
        int day = sc.nextInt();
       

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
    }
  }
}




// String day = "Thursday";

//         switch (day) {
//             case "Monday":
//                 System.out.println("Start of the work week!");
//                 break;
//             case "Tuesday":
//                 System.out.println("Second day of the work week.");
//                 break;
//             case "Wednesday":
//                 System.out.println("Midweek day.");
//                 break;
//             case "Thursday":
//                 System.out.println("Almost Friday!");
//                 break;
//             case "Friday":
//                 System.out.println("It's finally Friday!");
//                 break;
//             case "Saturday":
//                 System.out.println("Weekend has begun!");
//                 break;
//             case "Sunday":
//                 System.out.println("Relax, it's Sunday!");
//                 break;
//             default:
//                 System.out.println("Invalid day!");
    
