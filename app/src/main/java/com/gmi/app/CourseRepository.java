package com.gmi.app;

import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    private static final String BASE = "https://www.gmi.edu.my/";
    private static final String REFER = "Refer to GMI";

    private static final String STD_REQ =
            "SPM: at least 3 credits including Mathematics, 1 Science/Technical subject and 1 other subject.";
    private static final String STD_ENG_REQ = STD_REQ + " Must also pass English.";
    private static final String ANY_REQ = "SPM or equivalent: at least 3 credits in any subjects.";
    private static final String SEE_PAGE = "See the GMI programme page for entry requirements.";
    private static final String D_DUR = "3 years (full-time)";
    private static final String D_FEE = "approx. RM33,324";
    private static final String D_INTAKE = "Jan / Jul";

    private static final String G_FOUNDATION = "Foundation";
    private static final String G_GAPP = "German University Preparatory Programme (GAPP)";
    private static final String G_ALEVEL = "GCE A Level";
    private static final String G_ELEC = "Electrical Engineering";
    private static final String G_MECH = "Mechanical Engineering";
    private static final String G_COMP = "Computer and Information";

    private static List<Course> cache;
    private static int nextId;

    private static void add(List<Course> l, String cat, String group, String name, String dur,
                            String fee, String intake, String req, int rule, String path) {
        l.add(new Course(++nextId, cat, group, name, dur, fee, intake, req, rule, BASE + path));
    }

    public static List<Course> getAll() {
        if (cache != null) return cache;
        List<Course> l = new ArrayList<>();
        nextId = 0;

        // ---- Pre-University Programmes ----
        add(l, Course.CAT_PRE_UNI, G_FOUNDATION, "GMI-UTP Foundation Programme (GUFP)",
                "1 year (full-time)", "approx. RM17,100", "Apr / Jul",
                "SPM: minimum Grade C in Bahasa Melayu, Mathematics, English, Additional Mathematics, Physics and Chemistry.",
                Course.RULE_GUFP, "gmi-utp-foundation-studies-programme/");
        add(l, Course.CAT_PRE_UNI, G_GAPP, "German University Preparatory Programme (GAPP)",
                "22 months at GMI + 6 months German language training in Germany",
                "approx. RM40,000", REFER,
                "SPM or equivalent: Grade C in English, Mathematics, Additional Mathematics, Physics, Chemistry and 2 other subjects (sponsored candidates: Grade A).",
                Course.RULE_GAPP, "pre-university-programme/german-a-level-preparatory-programme-gapp/");
        add(l, Course.CAT_PRE_UNI, G_ALEVEL, "GCE A Level (Cambridge A-Level)",
                REFER, REFER, REFER, SEE_PAGE, Course.RULE_NONE,
                "technology-center/examcenter-cambridge-a-level/");

        // ---- Degree Programme ----
        add(l, Course.CAT_DEGREE, "", "Bachelor of Electrical Engineering Technology with Honours (BELT)",
                REFER, REFER, REFER, SEE_PAGE, Course.RULE_NONE,
                "bachelor-electrical-engineering-technology-belt/");

        // ---- Diploma Programmes: Electrical Engineering ----
        add(l, Course.CAT_DIPLOMA, G_ELEC, "Diploma of Mechatronics Engineering Technology",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD, "electrical-engineering/mechatronics/");
        add(l, Course.CAT_DIPLOMA, G_ELEC, "Diploma of Engineering Technology (Instrumentation & Control)",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD, "electrical-engineering/process-instrumentation-control/");
        add(l, Course.CAT_DIPLOMA, G_ELEC, "Diploma of Electronics Engineering Technology (Computer)",
                REFER, REFER, D_INTAKE, SEE_PAGE, Course.RULE_NONE, "electrical-engineering/electric-information-technology/");
        add(l, Course.CAT_DIPLOMA, G_ELEC, "Diploma in Autotronics Engineering Technology",
                D_DUR, D_FEE, D_INTAKE, STD_REQ + " Must pass a medical examination and urine test.",
                Course.RULE_DIPLOMA_STD, "electrical-engineering/autotronics-engineering-technology/");
        add(l, Course.CAT_DIPLOMA, G_ELEC, "Diploma in Engineering Technology (Sustainable Energy & Power Distribution)",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD, "electrical-engineering/sustainable-energy-power-distribution/");

        // ---- Diploma Programmes: Mechanical Engineering ----
        add(l, Course.CAT_DIPLOMA, G_MECH, "Diploma of Mechanical Engineering Technology (CNC Precision)",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD, "mechanical-engineering/cnc-precision-technology/");
        add(l, Course.CAT_DIPLOMA, G_MECH, "Diploma of Mechanical Engineering Technology (Manufacturing)",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD, "mechanical-engineering/manufacturing-system/");
        add(l, Course.CAT_DIPLOMA, G_MECH, "Diploma in Industrial Quality Engineering Technology",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD, "mechanical-engineering/industrial-quality-engineering/");
        add(l, Course.CAT_DIPLOMA, G_MECH, "Diploma in Engineering Technology (Industrial Design)",
                D_DUR, D_FEE, D_INTAKE,
                "SPM: at least 3 credits in any subjects. No colour blindness or physical disability that hinders practical work.",
                Course.RULE_DIPLOMA_ANY, "mechanical-engineering/industrial-design-2/");
        add(l, Course.CAT_DIPLOMA, G_MECH, "Diploma in Innovative Product Design Engineering Technology",
                REFER, REFER, D_INTAKE, STD_ENG_REQ, Course.RULE_DIPLOMA_STD_ENG, "mechanical-engineering/innovative-product-design/");
        add(l, Course.CAT_DIPLOMA, G_MECH, "Diploma in Precision Tooling Engineering Technology",
                REFER, REFER, D_INTAKE, STD_ENG_REQ, Course.RULE_DIPLOMA_STD_ENG, "mechanical-engineering/precision-tooling");

        // ---- Diploma Programmes: Computer and Information (CID) ----
        add(l, Course.CAT_DIPLOMA, G_COMP, "Diploma in Software Engineering",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD,
                "computer-and-information/software-engineering/");
        add(l, Course.CAT_DIPLOMA, G_COMP, "Diploma in Creative Multimedia",
                D_DUR, D_FEE, D_INTAKE, ANY_REQ, Course.RULE_DIPLOMA_ANY,
                "computer-and-information/creative-multimedia/");
        add(l, Course.CAT_DIPLOMA, G_COMP, "Diploma in Cyber Security Technology",
                D_DUR, D_FEE, D_INTAKE, STD_REQ, Course.RULE_DIPLOMA_STD,
                "computer-and-information/cyber-security-technology/");

        // ---- Short Courses ----
        add(l, Course.CAT_SHORT, "", "Short Term and Customized Courses",
                "Varies by course", REFER, "Throughout the year",
                "Open to individuals and companies. See the GMI page for the course list.", Course.RULE_NONE,
                "short-term-customized-courses/");
        add(l, Course.CAT_SHORT, "", "IELTS Preparatory Course",
                REFER, REFER, REFER, SEE_PAGE, Course.RULE_NONE, "ielts-preparatory-course/");
        add(l, Course.CAT_SHORT, "", "GMI Industries 4.0 (i4.0)",
                REFER, REFER, REFER, SEE_PAGE, Course.RULE_NONE, "programmes/gmi-industrie4-0-initiatives/");

        // ---- German Dual Vocational Training ----
        add(l, Course.CAT_GDVT, "", "German Dual Vocational Training (GDVT)",
                REFER, REFER, REFER, SEE_PAGE, Course.RULE_NONE, "german-dual-vocational-training-gdvt/");

        cache = l;
        return l;
    }

    public static List<Course> getByCategory(String category) {
        List<Course> out = new ArrayList<>();
        for (Course c : getAll()) if (c.category.equals(category)) out.add(c);
        return out;
    }

    public static Course getById(int id) {
        for (Course c : getAll()) if (c.id == id) return c;
        return null;
    }
}
