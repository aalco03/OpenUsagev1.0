package com.openusage.app.AppUtils;

import android.app.Activity;
import android.view.View;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import com.openusage.app.R;

import java.util.Locale;

/**
 * Small helper that shows a language chooser dialog (English / Português (Brasil))
 * and applies the selection via AndroidX per-app locales. With no explicit choice,
 * the app follows the device language. The user's choice is persisted automatically
 * by the AppLocalesMetadataHolderService declared in the manifest.
 */
public class LanguagePicker {

    private static final String[] LANGUAGE_TAGS = {"en", "pt-BR"};

    private LanguagePicker() {
    }

    /**
     * Wires up a view (e.g. the globe icon) so tapping it opens the language chooser.
     */
    public static void attach(Activity activity, View trigger) {
        trigger.setOnClickListener(v -> showDialog(activity));
    }

    private static void showDialog(Activity activity) {
        String[] labels = {
                activity.getString(R.string.language_english),
                activity.getString(R.string.language_portuguese)
        };

        new AlertDialog.Builder(activity)
                .setTitle(R.string.language_select_title)
                .setSingleChoiceItems(labels, currentIndex(), (dialog, which) -> {
                    dialog.dismiss();
                    AppCompatDelegate.setApplicationLocales(
                            LocaleListCompat.forLanguageTags(LANGUAGE_TAGS[which]));
                })
                .show();
    }

    private static int currentIndex() {
        LocaleListCompat locales = AppCompatDelegate.getApplicationLocales();
        Locale locale = locales.isEmpty() ? Locale.getDefault() : locales.get(0);
        return locale != null && "pt".equals(locale.getLanguage()) ? 1 : 0;
    }
}
