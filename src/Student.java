public class Student 
{
    private String fName, lName, studentNumber, enrolledCourse;

    public Student(String fName, String lName, String studentNumber, String enrolledCourse)
    {
        this.fName = fName;
        this.lName = lName;
        this.studentNumber = studentNumber;
        this.enrolledCourse  = enrolledCourse;
    }

    public void studentDetails()
    {
        System.out.print("Registered Student First Name: \t");
        System.out.println(fName);

        System.out.print("Registered Student Last Name: \t");
        System.out.println(lName);

        System.out.print("Registered Student Number: \t");
        System.out.println(studentNumber);

        System.out.print("Enrolled Student Course: \t");
        System.out.println(enrolledCourse);
    }
}
