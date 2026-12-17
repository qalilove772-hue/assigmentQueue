package assigments;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        circularArray<Job> jobs = new circularArray<>();
        int jobCounter = 101;
        String again = "";
        do {
            System.out.println("==========================");
            System.out.println("====PRINT JOB MANAGEMENT SYSTEM====");
            System.out.println("==========================");
            System.out.println("1: Add print job");
            System.out.println("2: process print job");
            System.out.println("3: display all jobs");
            System.out.println("4: check queue size");
            System.out.println("5: check if queue is empty");
            System.out.println("6: Expand Capacity");
            System.out.println("7: check if the queue is full");
            System.out.println("0: Exit");

            System.out.print("enter your choice: ");
            int choose = input.nextInt();
            input.nextLine();
            switch (choose){
                case 1:
                    String  jobID = "J"+jobCounter;
                    jobCounter++;
                    System.out.print("enter student Name: ");
                    String studentName = input.nextLine();
                    while(studentName.trim().isEmpty()){
                        System.out.println("names cannot be empty");
                        System.out.print("enter student Name: ");
                        studentName = input.nextLine();
                    }
                    System.out.print("enter document Name: ");
                    String documentName = input.nextLine();
                    while(documentName.trim().isEmpty()){
                        System.out.println("document cannot be empty");
                        System.out.print("enter document Name: ");
                        documentName = input.nextLine();
                    }
                    System.out.print("enter the pages of the doc: ");
                    int pages = input.nextInt();
                    while(pages <= 0){
                        System.out.println("pages must be positive");
                        System.out.print("enter the pages of the doc: ");
                        pages = input.nextInt();
                    }
                    jobs.enqueue(new Job(jobID , studentName , documentName , pages));
                    break;
                case 2:
                    System.out.println("==== the processed jobs ====");
                    jobs.dequeue();
                    break;
                case 3:
                    System.out.println("================");
                    System.out.println("displaying jobs");
                    jobs.displayQueue();
                    System.out.println("================");
                    break;
                case 4:
                    System.out.println("display the remaining ojobs");
                    System.out.println("the amount of remaining jobs: " + jobs.size());
                    break;
                case 5:
                    System.out.println("isEmpty: " + jobs.isEmpty());
                    break;
                case 6:
                    System.out.println("expand the capacity:");
                    jobs.expandCapacity();
                    break;
                case 7:
                    System.out.println("isFull: " + jobs.isFull());
                    break;
                case 0:
                    System.out.println("program clossed");
                    again = "no";
                    break;
                default:
                    System.out.println("try again");
            }
            if (choose != 0) {
                System.out.print("enter (yes or no) to run the program again: ");
                again = input.next();
            }

        }
        while (again.equals("yes"));
    }
}

