package com.chaoxing.reader.util;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.EpubViewModel;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23883h {

    /* renamed from: a */
    public static long f89604a = 0;

    /* renamed from: b */
    public static final String f89605b = "yyyy年MM月dd日 HH:mm";

    /* renamed from: c */
    public static final int f89606c = 1024;

    /* renamed from: d */
    public static final int f89607d = 1;

    /* renamed from: e */
    public static final long f89608e = 1024;

    /* renamed from: f */
    public static final long f89609f = 1048576;

    /* renamed from: g */
    public static final long f89610g = 1073741824;

    /* renamed from: e */
    public static boolean m97084e(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        if (activity.isDestroyed()) {
            return true;
        }
        return activity.isFinishing();
    }

    /* renamed from: m */
    public static String m97092m(long size, int precision) {
        if (precision > 6) {
            precision = 6;
        } else if (precision < 0) {
            precision = 0;
        }
        String str = "%." + precision + "f %s";
        Double dValueOf = Double.valueOf(0.0d);
        String str2 = NBSSpanMetricUnit.Byte;
        if (size <= 0) {
            return String.format(str, dValueOf, NBSSpanMetricUnit.Byte);
        }
        long j11 = 1048576;
        if (size >= 1 && size < 1048576) {
            j11 = 1024;
            str2 = NBSSpanMetricUnit.Kilobytes;
        } else if (size < 1073741824) {
            str2 = NBSSpanMetricUnit.Megabytes;
        } else {
            j11 = 1;
        }
        double d11 = size / j11;
        double d12 = j11;
        return String.format(str, Double.valueOf(d11 + (((size * 1.0d) % d12) / d12)), str2);
    }

    /* renamed from: a */
    public static String m97080a(long time) {
        return new SimpleDateFormat(f89605b).format(new Date(time));
    }

    /* renamed from: b */
    public static boolean m97081b(EpubPage epubPage) {
        return epubPage == null || epubPage.m95183c() == null || epubPage.m95186f() == -1;
    }

    /* renamed from: c */
    public static synchronized boolean m97082c() {
        return m97083d(300L);
    }

    /* renamed from: d */
    public static synchronized boolean m97083d(long millis) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f89604a < millis) {
            return true;
        }
        f89604a = jCurrentTimeMillis;
        return false;
    }

    /* renamed from: h */
    public static boolean m97087h(EpubViewModel model) {
        return (model == null || model.m95276u() == null) ? false : true;
    }

    /* renamed from: i */
    public static boolean m97088i(EpubViewModel model) {
        return (model == null || model.m95276u() == null || !model.m95276u().m95583t()) ? false : true;
    }

    /* renamed from: j */
    public static boolean m97089j(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    /* renamed from: f */
    public static boolean m97085f() {
        return !TextUtils.isEmpty(CReader.get().getUserPuid());
    }

    /* renamed from: g */
    public static boolean m97086g(Context context) {
        return C33960f.m137136l(context);
    }

    /* renamed from: k */
    public static boolean m97090k() {
        return m97085f();
    }

    /* renamed from: l */
    public static String m97091l(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.startsWith("\"")) {
            str = str.substring(1, str.length());
        }
        if (str.endsWith("\"")) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    /* renamed from: n */
    public static String m97093n(Long size) {
        return m97092m(size.longValue(), 2);
    }
}
