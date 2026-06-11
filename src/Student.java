public class Student {

    private String name;
    private String rollNo;
    private double mathMarks;
    private double scienceMarks;
    private double englishMarks;

    // Constructor
    public Student(String name, String rollNo, double mathMarks,
                   double scienceMarks, double englishMarks) {
        this.name = name;
        this.rollNo = rollNo;
        this.mathMarks = mathMarks;
        this.scienceMarks = scienceMarks;
        this.englishMarks = englishMarks;
    }

    // Percentage calculate karo
    public double getPercentage() {
        return (mathMarks + scienceMarks + englishMarks) / 3;
    }

    // Grade decide karo
    public String getGrade() {
        double p = getPercentage();
        if      (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= 45) return "D";
        else              return "F";
    }

    // Getters
    public String getName()            { return name; }
    public String getRollNo()          { return rollNo; }
    public double getMathMarks()       { return mathMarks; }
    public double getScienceMarks()    { return scienceMarks; }
    public double getEnglishMarks()    { return englishMarks; }

    // Console mein display ke liye
    @Override
    public String toString() {
        return String.format(
                "Roll: %-5s | Name: %-15s | Math: %5.1f | Sci: %5.1f | Eng: %5.1f | Avg: %5.1f%% | Grade: %s",
                rollNo, name, mathMarks, scienceMarks, englishMarks, getPercentage(), getGrade()
        );
    }
}