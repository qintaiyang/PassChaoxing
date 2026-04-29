package com.google.android.material.slider;

import androidx.annotation.NonNull;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class BasicLabelFormatter implements LabelFormatter {
    private static final int BILLION = 1000000000;
    private static final int MILLION = 1000000;
    private static final int THOUSAND = 1000;
    private static final long TRILLION = 1000000000000L;

    @Override // com.google.android.material.slider.LabelFormatter
    @NonNull
    public String getFormattedValue(float f11) {
        return f11 >= 1.0E12f ? String.format(Locale.US, "%.1fT", Float.valueOf(f11 / 1.0E12f)) : f11 >= 1.0E9f ? String.format(Locale.US, "%.1fB", Float.valueOf(f11 / 1.0E9f)) : f11 >= 1000000.0f ? String.format(Locale.US, "%.1fM", Float.valueOf(f11 / 1000000.0f)) : f11 >= 1000.0f ? String.format(Locale.US, "%.1fK", Float.valueOf(f11 / 1000.0f)) : String.format(Locale.US, "%.0f", Float.valueOf(f11));
    }
}
