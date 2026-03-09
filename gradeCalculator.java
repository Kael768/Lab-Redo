import java.util.Scanner;

public class gradeCalculator{
    public static void main(String[] args) {
        result();
    }

    public static double AttendenceLab(int labsAttended, int total, double homeworkRule){
        if (labsAttended < (total/2)){
            homeworkRule = homeworkRule * 0.9; // 10% deduction
        }
        else if (labsAttended == total){
            homeworkRule = homeworkRule + 5; // extra credit
        }
        return homeworkRule;
    }
    
    public static double homework(int total, int homeworkScore, int labsAttended, double hwWeight){
        if(total <= 0){
            return 0;
        }

        // Calculate homework points first
        double homeworkRule = (homeworkScore * 10 + 4 * labsAttended);

        // Apply attendance adjustment to points BEFORE weighting
        homeworkRule = AttendenceLab(labsAttended, total, homeworkRule);

        // Now apply the weight
        homeworkRule = hwWeight * homeworkRule / (total * 10 + 4 * 10);

        return homeworkRule;
    }
    
    public static double exam01(int examScore1, double weight){

        if(examScore1 > 100){
            examScore1 = 100;
        }

        if(examScore1 < 0){
            examScore1 = 0;
        }

        return weight * examScore1 / 100.0;
    }
    
    public static double exam02(int examScore2, double weight){

        if (examScore2 > 94){
            examScore2 += 10;
        }

        if(examScore2 > 100){
            examScore2 = 100;
        }

        if(examScore2 < 0){
            examScore2 = 0;
        }

        return weight * examScore2 / 100.0;
    }
    
    public static double finals(double homework, double exam01, double exam02){
        double finalScore = homework + exam01 + exam02;
        return finalScore;
    }

    public static void result(){

        Scanner input = new Scanner(System.in);

        double hwWeight;
        System.out.print("Enter homework weight: ");
        hwWeight = input.nextDouble();
        while(hwWeight < 0){
            System.out.print("Invalid. Enter homework weight again: ");
            hwWeight = input.nextDouble();
        }

        double exam1Weight;
        System.out.print("Enter exam1 weight: ");
        exam1Weight = input.nextDouble();
        while(exam1Weight < 0){
            System.out.print("Invalid. Enter exam1 weight again: ");
            exam1Weight = input.nextDouble();
        }

        double exam2Weight;
        System.out.print("Enter exam2 weight: ");
        exam2Weight = input.nextDouble();
        while(exam2Weight < 0){
            System.out.print("Invalid. Enter exam2 weight again: ");
            exam2Weight = input.nextDouble();
        }

        int total;
        System.out.print("Total labs and homework: ");
        total = input.nextInt();
        while(total <= 0){
            System.out.print("Invalid. Enter total labs again: ");
            total = input.nextInt();
        }

        int labsAttended;
        System.out.print("Enter number of labs attended: ");
        labsAttended = input.nextInt();
        while(labsAttended < 0 || labsAttended > total){
            System.out.print("Invalid. Enter labs attended again: ");
            labsAttended = input.nextInt();
        }

        int homeworkScore;
        System.out.print("Enter total homework score: ");
        homeworkScore = input.nextInt();
        while(homeworkScore < 0){
            System.out.print("Invalid. Enter homework score again: ");
            homeworkScore = input.nextInt();
        }

        int lateDays;
        System.out.print("Enter late days: ");
        lateDays = input.nextInt();
        while(lateDays < 0){
            System.out.print("Invalid. Enter late days again: ");
            lateDays = input.nextInt();
        }

        if(lateDays > 0){
            homeworkScore -= lateDays * 5;
        }

        if(homeworkScore < 0){
            homeworkScore = 0;
        }

        int examScore1;
        System.out.print("Enter Exam 1 score: ");
        examScore1 = input.nextInt();
        while(examScore1 < 0){
            System.out.print("Invalid. Enter Exam 1 score again: ");
            examScore1 = input.nextInt();
        }

        int examScore2;
        System.out.print("Enter Exam 2 score: ");
        examScore2 = input.nextInt();
        while(examScore2 < 0){
            System.out.print("Invalid. Enter Exam 2 score again: ");
            examScore2 = input.nextInt();
        }

        double homework = homework(total, homeworkScore, labsAttended, hwWeight);
        double exam01 = exam01(examScore1, exam1Weight);
        double exam02 = exam02(examScore2, exam2Weight);

        double finalScore = finals(homework, exam01, exam02);

        if(finalScore > 100){
            finalScore = 100;
        }

        System.out.println("Final score: " + finalScore);

        input.close();
    }
}