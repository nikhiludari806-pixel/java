package programs;

class Student {
    int id;
    String name;
    double fee;
    String coursename;

    public Student(int id, String name, double fee, String coursename) {
        this.id = id;
        this.name = name;
        this.fee = fee;
        this.coursename = coursename;
    }
}

class Marks extends Student {
    int s1, s2, s3;

    public Marks(int id, String name, double fee, String coursename, int s1, int s2, int s3) {
        super(id, name, fee, coursename); 
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    public void printResult() {
        System.out.println(id + "\t" + name + "\t" + fee + "\t" + coursename);
        int total = s1 + s2 + s3;
        double avg = total / 3.0;
        String grade = null;

        if (avg >= 70) {
            grade = "A";
        } else if (avg >= 60) {
            grade = "B";
        } else if (avg >= 50) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        System.out.println("Total: " + total + "\tAverage: " + avg + "\tGrade: " + grade);
    }
}

public class Singlelevel {
    public static void main(String[] args) {
        Marks m1 = new Marks(77, "Nikhil", 50000000.0, "Java", 97, 99, 95);
        m1.printResult();
    }
}
