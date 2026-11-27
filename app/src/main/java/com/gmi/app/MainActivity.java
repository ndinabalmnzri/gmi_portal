package com.gmi.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.material.card.MaterialCardView;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this,
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final View hero = findViewById(R.id.hero);
        final View root = findViewById(R.id.mainRoot);
        final int heroTop = hero.getPaddingTop();
        final int rootBottom = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            hero.setPadding(hero.getPaddingLeft(), heroTop + bars.top, hero.getPaddingRight(), hero.getPaddingBottom());
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), rootBottom + bars.bottom);
            return insets;
        });

        setupCard(R.id.cardCourses, R.drawable.ic_school, R.string.menu_courses, R.string.menu_courses_sub,
                CourseListActivity.class);
        setupCard(R.id.cardEligibility, R.drawable.ic_check, R.string.menu_eligibility, R.string.menu_eligibility_sub,
                EligibilityActivity.class);
        setupCard(R.id.cardContact, R.drawable.ic_phone, R.string.menu_contact, R.string.menu_contact_sub,
                ContactActivity.class);
        setupCard(R.id.cardAbout, R.drawable.ic_info, R.string.menu_about, R.string.menu_about_sub,
                AboutActivity.class);
    }

    private void setupCard(int cardId, int iconRes, int titleRes, int subRes, Class<?> target) {
        View card = findViewById(cardId);
        ((ImageView) card.findViewById(R.id.ivIcon)).setImageResource(iconRes);
        ((TextView) card.findViewById(R.id.tvCardTitle)).setText(titleRes);
        ((TextView) card.findViewById(R.id.tvCardSub)).setText(subRes);
        card.setOnClickListener(v -> startActivity(new Intent(this, target)));
    }
}