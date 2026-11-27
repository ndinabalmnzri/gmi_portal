package com.gmi.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class EligibilityActivity extends BaseActivity {
    private final Spinner[] spinners = new Spinner[EligibilityChecker.SUBJECTS.length];
    private final AutoCompleteTextView[] otherNames = new AutoCompleteTextView[3];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);
        setTitle(R.string.menu_eligibility);

        LinearLayout container = findViewById(R.id.subjectContainer);
        LayoutInflater inflater = LayoutInflater.from(this);
        ArrayAdapter<String> gradeAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, EligibilityChecker.GRADES);
        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, EligibilityChecker.OTHER_SUBJECT_SUGGESTIONS);

        for (int i = 0; i < spinners.length; i++) {
            boolean other = i >= EligibilityChecker.OTHER1;
            View row = inflater.inflate(other ? R.layout.item_subject_other : R.layout.item_subject_row,
                    container, false);
            ((TextView) row.findViewById(R.id.tvSubject)).setText(EligibilityChecker.SUBJECTS[i]);

            if (other) {
                // Student can type any subject or pick one from the list
                final AutoCompleteTextView et = row.findViewById(R.id.etSubjectName);
                et.setAdapter(subjectAdapter);
                et.setThreshold(1);
                et.setOnClickListener(v -> et.showDropDown());
                et.setOnFocusChangeListener((v, hasFocus) -> { if (hasFocus) et.showDropDown(); });
                otherNames[i - EligibilityChecker.OTHER1] = et;
            }

            Spinner sp = row.findViewById(R.id.spGrade);
            sp.setAdapter(gradeAdapter);
            sp.setSelection(EligibilityChecker.NOT_TAKEN);
            spinners[i] = sp;
            container.addView(row);
        }

        findViewById(R.id.btnCheck).setOnClickListener(v -> runCheck());
        findViewById(R.id.btnReset).setOnClickListener(v -> {
            for (Spinner sp : spinners) sp.setSelection(EligibilityChecker.NOT_TAKEN);
            for (AutoCompleteTextView et : otherNames) et.setText("", false);
        });
    }

    private void runCheck() {
        int[] grades = new int[spinners.length];
        boolean anyEntered = false;
        for (int i = 0; i < spinners.length; i++) {
            grades[i] = spinners[i].getSelectedItemPosition();
            if (grades[i] != EligibilityChecker.NOT_TAKEN) anyEntered = true;
        }
        if (!anyEntered) {
            Toast.makeText(this, "Please enter at least one grade", Toast.LENGTH_SHORT).show();
            return;
        }
        String[] names = new String[otherNames.length];
        for (int i = 0; i < names.length; i++) names[i] = otherNames[i].getText().toString().trim();

        List<Course> eligible = EligibilityChecker.check(grades, names);
        int[] ids = new int[eligible.size()];
        for (int i = 0; i < ids.length; i++) ids[i] = eligible.get(i).id;

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_IDS, ids);
        startActivity(intent);
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}