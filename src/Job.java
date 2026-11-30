
// It is a job class Stored information about the job details. 
public class Job {
    // all variable are private so access inside clasonly using getter and setter
    // methods;
    private String company;
    private String role;
    private double minimumPercentage;
    private int maximumBacklogs;
    private int requiredGraduationYear;
    private String requiredSkills[];

    // create a contruct to initialize;
    Job(
            String company,
            String role,
            double minimumPercentage,
            int maximumBacklogs,
            int requiredGraduationYear,
            String requiredSkills[]) {
        this.company = company;
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maximumBacklogs = maximumBacklogs;
        this.requiredGraduationYear = requiredGraduationYear;
        this.requiredSkills = requiredSkills;
    }

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public double getMinimumPercentage() {
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }

    public String[] getRequiredSkills() {
        return requiredSkills;
    }
}
