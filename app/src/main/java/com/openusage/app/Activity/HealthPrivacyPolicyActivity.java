package com.openusage.app.Activity;

import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.Gravity;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.openusage.app.R;

/**
 * HealthPrivacyPolicyActivity
 *
 * Mandatory rationale/privacy-policy screen for Health Connect. Health Connect will not
 * grant health permissions unless the app declares an activity that handles the rationale
 * intent (Android 13 and lower) or the permission-usage intent (Android 14+). This screen
 * explains how the study uses step data.
 *
 * Both intent filters are declared in AndroidManifest.xml and point here.
 */
public class HealthPrivacyPolicyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scrollView = new ScrollView(this);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        scrollView.setPadding(pad, pad, pad, pad);

        TextView textView = new TextView(this);
        textView.setText(R.string.health_privacy_text);
        textView.setTextSize(16f);
        textView.setGravity(Gravity.START);
        textView.setMovementMethod(new ScrollingMovementMethod());

        scrollView.addView(textView);
        setContentView(scrollView);

        setTitle(R.string.health_privacy_title);
    }
}
