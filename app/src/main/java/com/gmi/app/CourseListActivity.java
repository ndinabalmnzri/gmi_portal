package com.gmi.app;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CourseListActivity extends BaseActivity {
    private static final String[] TABS = {"Diploma", "GAPP", "GUFP"};

    private CourseAdapter adapter;
    private RecyclerView rv;
    private ChipGroup chipCategories, chipGroups;
    private View scrollGroups;
    private String currentTab = TABS[0];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);
        setTitle(R.string.menu_courses);

        rv = findViewById(R.id.rvCourses);
        chipCategories = findViewById(R.id.chipCategories);
        chipGroups = findViewById(R.id.chipGroups);
        scrollGroups = findViewById(R.id.scrollGroups);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CourseAdapter(new ArrayList<>(), new CourseAdapter.Listener() {
            @Override public void onApply(Course c) { AdmissionHelper.openApplyForm(CourseListActivity.this); }
            @Override public void onDetails(Course c) { AdmissionHelper.openUrl(CourseListActivity.this, c.url); }
        });
        rv.setAdapter(adapter);

        for (String tab : TABS) {
            Chip chip = newChip(tab);
            chip.setTag(tab);
            chipCategories.addView(chip);
        }
        chipCategories.setOnCheckedStateChangeListener((g, ids) -> {
            if (ids.isEmpty()) return;
            Chip c = findViewById(ids.get(0));
            currentTab = (String) c.getTag();
            buildGroupChips();
        });
        ((Chip) chipCategories.getChildAt(0)).setChecked(true);
    }

    /** Only Diploma / GAPP / GUFP programmes are listed. */
    private List<Course> coursesForTab(String tab) {
        List<Course> out = new ArrayList<>();
        for (Course c : CourseRepository.getAll()) {
            if (tab.equals("Diploma") && Course.CAT_DIPLOMA.equals(c.category)) out.add(c);
            else if (tab.equals("GAPP") && c.rule == Course.RULE_GAPP) out.add(c);
            else if (tab.equals("GUFP") && c.rule == Course.RULE_GUFP) out.add(c);
        }
        return out;
    }

    private void buildGroupChips() {
        List<Course> inTab = coursesForTab(currentTab);
        Set<String> groups = new LinkedHashSet<>();
        for (Course c : inTab) if (!c.group.isEmpty()) groups.add(c.group);

        chipGroups.setOnCheckedStateChangeListener(null);
        chipGroups.removeAllViews();
        if (groups.size() < 2) {
            scrollGroups.setVisibility(View.GONE);
            showCourses(inTab);
            return;
        }

        scrollGroups.setVisibility(View.VISIBLE);
        Chip first = null;
        for (String g : groups) {
            Chip chip = newChip(chipLabel(g));
            chip.setTag(g);
            chipGroups.addView(chip);
            if (first == null) first = chip;
        }
        chipGroups.setOnCheckedStateChangeListener((g, ids) -> {
            if (ids.isEmpty()) return;
            Chip c = findViewById(ids.get(0));
            filterByGroup((String) c.getTag());
        });
        first.setChecked(true);
    }

    private void filterByGroup(String group) {
        List<Course> out = new ArrayList<>();
        for (Course c : coursesForTab(currentTab)) if (c.group.equals(group)) out.add(c);
        showCourses(out);
    }

    private void showCourses(List<Course> data) {
        adapter.setData(data);
        rv.scrollToPosition(0);
    }

    private Chip newChip(String text) {
        Chip chip = (Chip) getLayoutInflater().inflate(R.layout.chip_gmi, chipCategories, false);
        chip.setText(text);
        chip.setId(View.generateViewId());
        return chip;
    }

    /** Short label for the department chips. */
    private static String chipLabel(String group) {
        switch (group) {
            case "Electrical Engineering":   return "EED";
            case "Mechanical Engineering":   return "MED";
            case "Computer and Information": return "CID";
            default: return group;
        }
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}