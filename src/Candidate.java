public class Candidate { // this is a simple pojo class
    private String name;
    private double percentage;
    private int backlogs;
    private int graduationYear;
    private String[] skills;

    // initializing the varible;
    Candidate(
            String name,
            double percentage,
            int backlogs,
            int graduationYear,
            String skills[]) {
        this.name = name;
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationYear = graduationYear;
        this.skills = skills;
    }

    public String getName() {
        return name; // return name of user
    }

    public double getPercentage() {
        return percentage; // return percentage of user
    }

    public int getBacklogs() {
        return backlogs; // return backlog of user
    }

    public int getGraduationYear() {
        return graduationYear; // return graduation year of user;
    }

    public String[] getSkills() {
        return skills;
    }

    public boolean hasSkill(String jobSkill) {
        for (int i = 0; i < skills.length; i++) {
            if (skills[i].equalsIgnoreCase(jobSkill)) {
                return true;
            }
        }
        return false;
    }
}
