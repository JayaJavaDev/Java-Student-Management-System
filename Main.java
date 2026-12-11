class Student {
    int id;
    String name;
    int mark;
}

public class Main {
    public static void main(String[] args) {

        //  Array + Iteration

        int[] marks = {80, 75, 60, 40, 35};

        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;

        System.out.println("===ARRAY + ITERATION ===");

        System.out.println("Student Marks:");

        for (int i = 0; i < marks.length; i++) {

            System.out.println(marks[i]);

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }

            sum = sum + marks[i];
        }

        double average = (double) sum / marks.length;

        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Average Mark: " + average);


        //Enhanced For Loop

        System.out.println("\n====ENHANCED FOR LOOP =====");

        for (int mark : marks) {
            System.out.println(mark);
        }


        //Multidimensional Array

        System.out.println("\n==== MULTIDIMENSIONAL ARRAY====");

        int[][] studentMarks = {
            {80, 75, 90},
            {65, 70, 72},
            {95, 88, 91}
        };

        for (int i = 0; i < studentMarks.length; i++) {

            int total = 0;

            for (int j = 0; j < studentMarks[i].length; j++) {

                System.out.print(studentMarks[i][j] + " ");

                total = total + studentMarks[i][j];
            }

            System.out.println();
            System.out.println("Student " + (i + 1) + " Total: " + total);
        }


        //Jagged Array

        System.out.println("\n===== JAGGED ARRAY =====");

        int[][] jaggedMarks = {
            {80, 75},
            {65, 70, 72},
            {95, 88, 91, 85}
        };

        for (int i = 0; i < jaggedMarks.length; i++) {

            System.out.print("Student " + (i + 1) + ": ");

            for (int j = 0; j < jaggedMarks[i].length; j++) {

                System.out.print(jaggedMarks[i][j] + " ");
            }

            System.out.println();
        }


        // Array of Objects

        System.out.println("\n===== ARRAY OF OBJECTS =====");

        Student[] students = new Student[5];

        students[0] = new Student();
        students[0].id = 101;
        students[0].name = "Arun";
        students[0].mark = 85;

        students[1] = new Student();
        students[1].id = 102;
        students[1].name = "jaya";
        students[1].mark = 92;

        students[2] = new Student();
        students[2].id = 103;
        students[2].name = "Kumar";
        students[2].mark = 78;

        students[3] = new Student();
        students[3].id = 104;
        students[3].name = "Divya";
        students[3].mark = 95;

        students[4] = new Student();
        students[4].id = 105;
        students[4].name = "Ravi";
        students[4].mark = 88;

        Student highestStudent = students[0];

        for (int i = 0; i < students.length; i++) {

            System.out.println("ID: " + students[i].id);
            System.out.println("Name: " + students[i].name);
            System.out.println("Mark: " + students[i].mark);

            if (students[i].mark > highestStudent.mark) {
                highestStudent = students[i];
            }
        }

        System.out.println("\nHighest Mark Student:");
        System.out.println("ID: " + highestStudent.id);
        System.out.println("Name: " + highestStudent.name);
        System.out.println("Mark: " + highestStudent.mark);

    }
}
