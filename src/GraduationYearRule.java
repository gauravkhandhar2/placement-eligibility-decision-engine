// main purpose is to cheack graduation year of user is same as company required graduation year;
class GraduationYearRule extends EligibilityRule { // it used the method in EligibilbityRule class
    public String getRulename() {
        return "Cheack GraduationYear: ";
    }

    public boolean check(Candidate candidate, Job job) {
    // it cheack that graduation year is same as company required graduation year     
        if (candidate.getGraduationYear() == job.getRequiredGraduationYear()) {
            return true; //if same then return true 
        } else {
            return false; //if not same then return false;  
        }
    }
}
