import java.util.Scanner;
import java.time.LocalDate;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception 
    {
        String welcomeMsg = "\t Welcome to the Student Enrollment System";
        String fName = "", lName = "", studentNumber = "", enrolledCourse = "";
        String[] coursesOptions = {"Computer Science", "Electrical Engineering", "Medicine", "Teaching", "Mechanical Engineering"};
        int courseChoice;

        Scanner input = new Scanner(System.in);
        LocalDate date = LocalDate.now();
        Random random = new Random();

        System.out.println("=========================================================");
        System.out.println(welcomeMsg.toUpperCase());
        System.out.println("=========================================================");

        do
        {
            System.out.print("Please enter your First Name: \t");
            fName = input.nextLine().trim();

            if(fName.isBlank() || fName.length() < 3) {
                System.out.println("Error! Your First Name must be more than 2 characters: \t");
            }
        }
        while(fName.isBlank() || fName.length() < 3);

        do
        {
            System.out.print("Please enter your Last Name: \t");
            lName = input.nextLine().trim();

            if(lName.isBlank() || lName.length() < 3) {
                System.out.println("Error! Your Last Name must be more than 2 characters: \t");
            }
        }
        while(lName.isBlank() || lName.length() < 3);

        studentNumber = String.valueOf(date.getYear() + "" + (100000 + random.nextInt(999999)));

        System.out.println("Please choose a course below:");
        for(int i = 0; i < coursesOptions.length; i++)
        {
            System.out.println("\t" + i + ". " + coursesOptions[i]);
        }

        do {
            System.out.print("Your selection choice (0 - 4): \t");
            courseChoice = input.nextInt();

            if(courseChoice < 0 || courseChoice > 4)
            {
                System.out.println("Error! Your Must Choose from (0 - 4): \t");
            }
            
        } while (courseChoice < 0 || courseChoice > 4);

        enrolledCourse = coursesOptions[courseChoice];

        Student student = new Student(fName, lName, studentNumber, enrolledCourse);

        System.out.println("=========================================================");
        System.out.println("\t Congrtulations! Your application is submitted. \t".toUpperCase());
        System.out.println("=========================================================");

        student.studentDetails();
        System.out.println("=========================================================");

        input.close();
    }
}
