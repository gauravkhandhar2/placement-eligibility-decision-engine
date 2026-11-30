public class EligibilityChecker {
    private EligibilityRule[] rules;

    public EligibilityChecker() {
        rules = new EligibilityRule[] {
                new PercentageRule(),
                new BacklogsRule(),
                new GraduationYearRule(),
                new SkillRule()
        };
    }

    public boolean evaluate(Candidate candidate, Job job) {
        boolean eligible = true;

        for (int i = 0; i < rules.length; i++) {
            boolean pass = rules[i].check(candidate, job);

            if (pass) {
                System.out.println(rules[i].getRulename() + "Pass");
            } else {
                System.out.println(rules[i].getRulename() + "Fail");
                eligible = false;
            }
        }

        return eligible;
    }
}