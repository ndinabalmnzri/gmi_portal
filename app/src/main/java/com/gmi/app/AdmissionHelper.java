package com.gmi.app;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class AdmissionHelper {
    /** Official GMI online application form (the "APPLY NOW" link on www.gmi.edu.my). */
    public static final String APPLY_FORM_URL = "https://gmi.vialing.com/oa/login";
    public static final String WEBSITE_URL = "https://www.gmi.edu.my/";

    public static void openApplyForm(Context ctx) { openUrl(ctx, APPLY_FORM_URL); }

    public static void openUrl(Context ctx, String url) {
        try {
            ctx.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(ctx, "No browser app found", Toast.LENGTH_SHORT).show();
        }
    }
}
