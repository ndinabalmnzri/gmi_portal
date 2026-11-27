package com.gmi.app;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class ContactActivity extends BaseActivity {
    private static final String PHONE = "0389219000";
    private static final String EMAIL = "marketing@gmi.edu.my";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);
        setTitle(R.string.menu_contact);

        findViewById(R.id.btnCall).setOnClickListener(v ->
                launch(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + PHONE))));
        findViewById(R.id.btnEmail).setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + EMAIL));
            i.putExtra(Intent.EXTRA_SUBJECT, "Enquiry from German-Malaysian Institute app");
            launch(i);
        });
        findViewById(R.id.btnMap).setOnClickListener(v ->
                launch(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:0,0?q=" + Uri.encode("German-Malaysian Institute, Kajang")))));

        link(R.id.btnWhatsApp, "https://wasap.my/+601156741706");
        link(R.id.btnWebsite, AdmissionHelper.WEBSITE_URL);
        link(R.id.btnFacebook, "https://www.facebook.com/germanmalaysianinstitute");
        link(R.id.btnInstagram, "https://instagram.com/germanmalaysianinstitute");
        link(R.id.btnTiktok, "https://www.tiktok.com/@germanmalaysianinstitute");
        link(R.id.btnYoutube, "https://youtube.com/channel/UCbMySMz4KlW8MSmGiW64bNw");
        link(R.id.btnLinkedin, "https://www.linkedin.com/company/gmi_official/");
        link(R.id.btnX, "https://twitter.com/gmiofficial92");
    }

    private void link(int id, String url) {
        findViewById(id).setOnClickListener(v -> AdmissionHelper.openUrl(this, url));
    }

    private void launch(Intent intent) {
        try { startActivity(intent); }
        catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app available for this action", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}