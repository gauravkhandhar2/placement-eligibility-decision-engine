 // we create abstract class with two abstrac method
 // eery rule written in seperate class . this class inherite the elbility rule class
public abstract class EligibilityRule {
    public abstract String getRulename(); 

    // abstract class for cheack user eligible for condition 
    public abstract boolean check(Candidate candidate, Job job);
}
