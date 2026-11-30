import java.util.*;

public class Main {
    public static void main(String arg[]) {

        // take a input from user name , percentage , backlogs , graduationYear
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student detail: name , percentage , backlogs , graduationYear");
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        System.out.println("enter the cout of skill");
        int skillCount = sc.nextInt();

        String skills[] = new String[skillCount];

        for (int i = 0; i < skillCount; i++) {
            System.out.println("Add Skill");
            skills[i] = sc.next();
        }

        // crate candidate object to assign value to candidate class
        Candidate candidate = new Candidate(
                name,
                percentage,
                backlogs,
                graduationYear,
                skills);

        System.out.println("Enter job Count");
        int jobCount = sc.nextInt();

        Job jobs[] = new Job[jobCount];

        for (int i = 0; i < jobs.length; i++) {

            System.out.println(
                    "Company, Role , Minumum Percentage, Maximum Backlogs, Requires Graduation year , required skill count ");
            String company = sc.next();
            String role = sc.next();
            double minumumPercentage = sc.nextDouble();
            int maximumBacklogs = sc.nextInt();
            int requiresGraduationYear = sc.nextInt();
            int requiredSkillCount = sc.nextInt();
            String[] requiredSkills = new String[requiredSkillCount];

            for (int j = 0; j < requiredSkillCount; j++) {
                System.out.println("Add required Skill");
                requiredSkills[i] = sc.next();
            }

            jobs[i] = new Job(
                    company,
                    role,
                    minumumPercentage,
                    maximumBacklogs,
                    requiresGraduationYear,
                    requiredSkills);
        }

        System.out.println();
        System.out.println("Available Job: ");

        for (int i = 0; i < jobs.length; i++) {
            System.out.println(i + 1 + ". " + jobs[i].getCompany() + " - " + jobs[i].getRole());
        }

        int selectedJobNumber = sc.nextInt();
        Job selectedJob = jobs[selectedJobNumber - 1];

        EligibilityChecker checker = new EligibilityChecker();

        // print the result
        System.out.println("===============================");
        System.out.println("Placement Eligible Result");
        System.out.println("------------------------------");

        System.out.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + selectedJob.getCompany());
        System.out.println("Role: " + selectedJob.getRole());
        System.out.println();

        boolean eligible = checker.evaluate(candidate, selectedJob);
        System.out.println();

        if (eligible) {
            // print if user eligible for company drive;
            System.out.println("You are eligible for Company");
        } else {
            // print if user not eligible for company drive
            System.out.println("You are not eligible for Company");
        }

        System.out.println("===============================");
        sc.close();
    }
}
