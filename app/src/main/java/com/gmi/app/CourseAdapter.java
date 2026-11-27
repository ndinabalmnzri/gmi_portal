package com.gmi.app;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/** Shows a plain list of course cards (no section headers). */
public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseVH> {
    public interface Listener {
        void onApply(Course course);
        void onDetails(Course course);
    }

    private final List<Course> items = new ArrayList<>();
    private final Listener listener;

    public CourseAdapter(List<Course> data, Listener listener) {
        this.listener = listener;
        setData(data);
    }

    public void setData(List<Course> data) {
        items.clear();
        items.addAll(data);
        notifyDataSetChanged();
    }

    @Override public int getItemCount() { return items.size(); }

    @NonNull @Override
    public CourseVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseVH h, int position) {
        final Course c = items.get(position);
        h.tvCategory.setText(c.tag());
        ((GradientDrawable) h.tvCategory.getBackground().mutate()).setColor(colorFor(c.category));
        h.tvName.setText(c.name);
        h.tvDetails.setText("Duration: " + c.duration + "\nFees: " + c.fees + "\nIntake: " + c.intake);
        h.tvRequirement.setText("Entry requirement:\n" + c.requirement);
        h.btnApply.setOnClickListener(v -> listener.onApply(c));
        h.btnDetails.setOnClickListener(v -> listener.onDetails(c));
    }

    static int colorFor(String category) {
        switch (category) {
            case Course.CAT_PRE_UNI: return Color.parseColor("#0A3A8C");
            case Course.CAT_DEGREE:  return Color.parseColor("#062561");
            case Course.CAT_DIPLOMA: return Color.parseColor("#D71920");
            case Course.CAT_SHORT:   return Color.parseColor("#000000");
            default:                 return Color.parseColor("#A30F15");
        }
    }

    static class CourseVH extends RecyclerView.ViewHolder {
        final TextView tvCategory, tvName, tvDetails, tvRequirement;
        final Button btnApply, btnDetails;
        CourseVH(@NonNull View v) {
            super(v);
            tvCategory = v.findViewById(R.id.tvCategory);
            tvName = v.findViewById(R.id.tvName);
            tvDetails = v.findViewById(R.id.tvDetails);
            tvRequirement = v.findViewById(R.id.tvRequirement);
            btnApply = v.findViewById(R.id.btnApply);
            btnDetails = v.findViewById(R.id.btnDetails);
        }
    }
}
