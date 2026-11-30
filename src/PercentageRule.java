class PercentageRule extends EligibilityRule {
    @Override
    public String getRulename() {
        return "Cheack Percentage: ";
    }

    @Override
    public boolean check(Candidate candidate, Job job) {

        if (candidate.getPercentage() >= job.getMinimumPercentage()) {
            return true;
        } else {
            return false;
        }
    }
}
