package com.gmi.app;

import java.util.ArrayList;
import java.util.List;

public class EligibilityChecker {
    public static final int BM = 0, ENG = 1, MATH = 2, ADDMATH = 3, PHY = 4, CHEM = 5,
            OTHER1 = 6, OTHER2 = 7, OTHER3 = 8;
    public static final String[] SUBJECTS = {
            "Bahasa Melayu", "English", "Mathematics", "Additional Mathematics",
            "Physics", "Chemistry", "Other subject 1", "Other subject 2", "Other subject 3"};

    public static final String[] GRADES = {"A+", "A", "A-", "B+", "B", "C+", "C", "D", "E", "G", "Not taken"};
    public static final int CREDIT_MAX = 6;   // C is the lowest credit
    public static final int PASS_MAX = 8;     // E is the lowest pass
    public static final int NOT_TAKEN = GRADES.length - 1;

    /** Suggestions for the "Other subject" boxes. The student can also type any subject. */
    public static final String[] OTHER_SUBJECT_SUGGESTIONS = {
            "Biology", "Science", "Computer Science", "Engineering Technology", "Engineering Drawing",
            "Technical / Vocational subject", "Agriculture",
            "Sejarah (History)", "Pendidikan Islam", "Pendidikan Moral", "Geography",
            "Principles of Accounting", "Economics", "Business", "Art", "Literature in English",
            "Bahasa Cina", "Bahasa Tamil", "Bahasa Arab"};

    // A typed/chosen subject counts as "Science / Technical" if its name contains one of these.
    private static final String[] SCIENCE_KEYWORDS = {
            "science", "sains", "biolog", "technical", "teknikal", "technology", "teknologi",
            "engineering", "kejuruteraan", "computer", "komputer", "ict", "drawing", "lukisan",
            "electric", "electron", "mechanic", "automotive", "agricultur", "pertanian"};

    private static boolean isScienceTech(String name) {
        if (name == null) return false;
        String n = name.toLowerCase();
        for (String k : SCIENCE_KEYWORDS) if (n.contains(k)) return true;
        return false;
    }

    private static boolean credit(int[] g, int s) { return g[s] <= CREDIT_MAX; }
    private static boolean pass(int[] g, int s)   { return g[s] <= PASS_MAX; }

    private static int creditCount(int[] g) {
        int n = 0;
        for (int v : g) if (v <= CREDIT_MAX) n++;
        return n;
    }

    public static boolean isEligible(Course c, int[] g, boolean otherScience) {
        switch (c.rule) {
            case Course.RULE_DIPLOMA_STD:
            case Course.RULE_DIPLOMA_STD_ENG:
                boolean sciTech = credit(g, PHY) || credit(g, CHEM) || otherScience;
                boolean ok = credit(g, MATH) && sciTech && creditCount(g) >= 3;
                if (c.rule == Course.RULE_DIPLOMA_STD_ENG) ok = ok && pass(g, ENG);
                return ok;
            case Course.RULE_DIPLOMA_ANY:
                return creditCount(g) >= 3;
            case Course.RULE_GUFP:
                return credit(g, BM) && credit(g, MATH) && credit(g, ENG)
                        && credit(g, ADDMATH) && credit(g, PHY) && credit(g, CHEM);
            case Course.RULE_GAPP:
                boolean core = credit(g, ENG) && credit(g, MATH) && credit(g, ADDMATH)
                        && credit(g, PHY) && credit(g, CHEM);
                int others = 0;
                int[] extra = {BM, OTHER1, OTHER2, OTHER3};
                for (int s : extra) if (credit(g, s)) others++;
                return core && others >= 2;
            default:
                return false;   // RULE_NONE: not checked by the app
        }
    }

    public static List<Course> check(int[] grades, String[] otherNames) {
        boolean otherScience = false;
        for (int i = 0; i < otherNames.length; i++)
            if (credit(grades, OTHER1 + i) && isScienceTech(otherNames[i])) otherScience = true;

        List<Course> eligible = new ArrayList<>();
        for (Course c : CourseRepository.getAll())
            if (c.rule != Course.RULE_NONE && isEligible(c, grades, otherScience)) eligible.add(c);
        return eligible;
    }
}