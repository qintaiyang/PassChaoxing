package com.chaoxing.study.screencast.controllerpanel;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.controllerpanel.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24777h {

    /* renamed from: a */
    public static long f94172a;

    /* renamed from: b */
    public static void m101310b(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: c */
    public static synchronized boolean m101311c() {
        return m101312d(300L);
    }

    /* renamed from: d */
    public static synchronized boolean m101312d(long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f94172a < j11) {
            return true;
        }
        f94172a = jCurrentTimeMillis;
        return false;
    }

    /* renamed from: a */
    public static int m101309a(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
