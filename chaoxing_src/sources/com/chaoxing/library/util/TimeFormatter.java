package com.chaoxing.library.util;

import com.google.android.material.timepicker.TimeModel;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TimeFormatter {

    /* renamed from: a */
    public static final int f26562a = 3;

    /* renamed from: b */
    public static final int f26563b = 2;

    /* renamed from: c */
    public static final int f26564c = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Format {
        T,
        TT
    }

    /* renamed from: e */
    public static String m31326e(long duration, Format format) {
        return m31327f(duration, format, 0);
    }

    /* renamed from: a */
    public static StringBuilder m31322a(StringBuilder timeBuilder, long t11, Format format, int level) {
        if (format == Format.T) {
            if (t11 > 0 || level >= 3) {
                timeBuilder.append(t11);
                return timeBuilder;
            }
        } else if (format == Format.TT && (t11 > 0 || level >= 3)) {
            timeBuilder.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(t11)));
        }
        return timeBuilder;
    }

    /* renamed from: b */
    public static StringBuilder m31323b(StringBuilder timeBuilder, long t11, Format format, int level) {
        if (format == Format.T) {
            if (timeBuilder.length() > 0) {
                timeBuilder.append(String.format(":%02d", Long.valueOf(t11)));
                return timeBuilder;
            }
            if (t11 > 0 || level >= 2) {
                timeBuilder.append(t11);
                return timeBuilder;
            }
        } else if (format == Format.TT) {
            if (timeBuilder.length() > 0) {
                timeBuilder.append(String.format(":%02d", Long.valueOf(t11)));
                return timeBuilder;
            }
            if (t11 > 0 || level >= 2) {
                timeBuilder.append(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Long.valueOf(t11)));
            }
        }
        return timeBuilder;
    }

    /* renamed from: c */
    public static StringBuilder m31324c(StringBuilder timeBuilder, long t11, Format format, int level) {
        if (format == Format.T) {
            if (timeBuilder.length() > 0) {
                timeBuilder.append(String.format(":%02d", Long.valueOf(t11)));
                return timeBuilder;
            }
            timeBuilder.append(t11);
            return timeBuilder;
        }
        if (format == Format.TT) {
            if (timeBuilder.length() > 0) {
                timeBuilder.append(String.format(":%02d", Long.valueOf(t11)));
                return timeBuilder;
            }
            if (t11 < 10 && level < 1) {
                timeBuilder.append(t11);
                return timeBuilder;
            }
            timeBuilder.append(String.format(":%02d", Long.valueOf(t11)));
        }
        return timeBuilder;
    }

    /* renamed from: f */
    public static String m31327f(long duration, Format format, int level) {
        if (duration < 0) {
            duration = 0;
        }
        Format formatM31325d = m31325d(format);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(duration);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        long minutes = timeUnit.toMinutes(duration - timeUnit2.toMillis(hours));
        long seconds = timeUnit.toSeconds((duration - timeUnit2.toMillis(hours)) - TimeUnit.MINUTES.toMillis(minutes));
        StringBuilder sb2 = new StringBuilder();
        m31322a(sb2, hours, formatM31325d, level);
        m31323b(sb2, minutes, formatM31325d, level);
        m31324c(sb2, seconds, formatM31325d, level);
        return sb2.toString();
    }

    /* renamed from: g */
    public static int m31328g(long duration) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(duration);
        if (hours > 0) {
            return 3;
        }
        return timeUnit.toMinutes(duration - TimeUnit.HOURS.toMillis(hours)) > 0 ? 2 : 1;
    }

    /* renamed from: d */
    public static Format m31325d(Format format) {
        boolean z11 = false;
        for (Format format2 : Format.values()) {
            if (format2 == format) {
                z11 = true;
            }
        }
        if (!z11) {
            return Format.T;
        }
        return format;
    }
}
