package com.gmi.app;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ResultActivity extends BaseActivity {
    public static final String EXTRA_IDS = "eligible_ids";
    private static final int REDIRECT_SECONDS = 5;

    private CountDownTimer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        setTitle("Your Results");

        int[] ids = getIntent().getIntArrayExtra(EXTRA_IDS);
        List<Course> eligible = new ArrayList<>();
        if (ids != null) {
            for (int id : ids) {
                Course c = CourseRepository.getById(id);
                if (c != null) eligible.add(c);
            }
        }

        TextView tvSummary = findViewById(R.id.tvSummary);
        View tvEmpty = findViewById(R.id.tvEmpty);
        RecyclerView rv = findViewById(R.id.rvEligible);
        rv.setLayoutManager(new LinearLayoutManager(this));

        if (eligible.isEmpty()) {
            tvSummary.setText("No eligible programmes found");
            tvEmpty.setVisibility(View.VISIBLE);
            return;
        }

        tvSummary.setText("You are eligible for " + eligible.size() + " programme(s)");
        rv.setAdapter(new CourseAdapter(eligible, new CourseAdapter.Listener() {
            @Override public void onApply(Course c) { AdmissionHelper.openApplyForm(ResultActivity.this); }
            @Override public void onDetails(Course c) { AdmissionHelper.openUrl(ResultActivity.this, c.url); }
        }));

        startRedirect();
    }

    /** Eligible: automatically redirect to GMI admission after a short countdown. */
    private void startRedirect() {
        final View banner = findViewById(R.id.bannerRedirect);
        final TextView tvRedirect = findViewById(R.id.tvRedirect);
        final View btnCancel = findViewById(R.id.btnCancelRedirect);
        banner.setVisibility(View.VISIBLE);

        findViewById(R.id.btnApplyNow).setOnClickListener(v -> {
            cancelTimer();
            AdmissionHelper.openApplyForm(this);
        });
        btnCancel.setOnClickListener(v -> {
            cancelTimer();
            btnCancel.setVisibility(View.GONE);
            tvRedirect.setText("You are eligible! Tap Apply Now whenever you are ready.");
        });

        timer = new CountDownTimer(REDIRECT_SECONDS * 1000L, 1000) {
            @Override public void onTick(long ms) {
                tvRedirect.setText("You are eligible! Redirecting to GMI admission in "
                        + ((ms + 999) / 1000) + "s...");
            }
            @Override public void onFinish() {
                tvRedirect.setText("Opening GMI admission...");
                btnCancel.setVisibility(View.GONE);
                AdmissionHelper.openApplyForm(ResultActivity.this);
            }
        }.start();
    }

    private void cancelTimer() {
        if (timer != null) { timer.cancel(); timer = null; }
    }

    @Override protected void onStop() { cancelTimer(); super.onStop(); }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}