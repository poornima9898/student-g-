class Student {

    private int rollNo;
    private String studentName;
    private double percentage;

    // Constructor
    Student(int rollNo, String studentName, double percentage) {
        this.rollNo = rollNo;
        this.studentName = studentName;
        setPercentage(percentage); // validation through setter
    }

    // Getter methods
    public int getRollNo() {
        return rollNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getPercentage() {
        return percentage;
    }

    // Setter method with validation
    public void setPercentage(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            this.percentage = percentage;
        } else {
            System.out.println("Invalid percentage");
        }
    }

    // Display method
    public void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + studentName);
        System.out.println("Percentage: " + percentage);
    }

    public static void main(String[] args) {

        Student st = new Student(21, "Neha", 78);

        System.out.println("Before Update:");
        st.displayStudent();

        st.setPercentage(85);   // update value using setter

        System.out.println("\nAfter Update:");
        st.displayStudent();
    }
}
