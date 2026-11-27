package com.gmi.app;

public class Course {
    // Categories - same as the GMI website "Programmes" menu
    public static final String CAT_PRE_UNI = "Pre-University Programmes";
    public static final String CAT_DEGREE  = "Degree Programme";
    public static final String CAT_DIPLOMA = "Diploma Programmes";
    public static final String CAT_SHORT   = "Short Courses";
    public static final String CAT_GDVT    = "German Dual Vocational Training (GDVT)";

    // Eligibility rules (RULE_NONE = not checked by the app, see programme page)
    public static final int RULE_NONE = 0;
    public static final int RULE_DIPLOMA_STD = 1;
    public static final int RULE_DIPLOMA_STD_ENG = 2;
    public static final int RULE_DIPLOMA_ANY = 3;
    public static final int RULE_GUFP = 4;
    public static final int RULE_GAPP = 5;

    public final int id;
    public final String category, group, name, duration, fees, intake, requirement, url;
    public final int rule;

    public Course(int id, String category, String group, String name, String duration,
                  String fees, String intake, String requirement, int rule, String url) {
        this.id = id; this.category = category; this.group = group; this.name = name;
        this.duration = duration; this.fees = fees; this.intake = intake;
        this.requirement = requirement; this.rule = rule; this.url = url;
    }

    /** Label shown on the small tag of each course card. */
    public String tag() {
        switch (group) {
            case "Electrical Engineering":    return "Electrical Engineering (EED)";
            case "Mechanical Engineering":    return "Mechanical Engineering (MED)";
            case "Computer and Information":  return "Computer & Information (CID)";
            default: return group.isEmpty() ? category : group;
        }
    }
}
