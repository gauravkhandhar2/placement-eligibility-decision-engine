
// its inherite the behaviour from abstract class that iseligibiltyRule  
class BacklogsRule extends EligibilityRule {
    public String getRulename() {
        return "Backlogs: "; // it return a statement
    }

    public boolean check(Candidate candidate, Job job) {
        //// it cheack the user backlog les than equal to company backlog
        if (candidate.getBacklogs() <= job.getMaximumBacklogs()) {
            return true; // if yes ther return true
        } else {
            return false; // if no return false
        }
    }
}
