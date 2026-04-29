package com.chaoxing.mobile.live;

import android.content.Context;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16689r1 {

    /* renamed from: a */
    public static final int f59479a = 0;

    /* renamed from: b */
    public static final int f59480b = 1;

    /* renamed from: c */
    public static final int f59481c = 2;

    /* renamed from: d */
    public static boolean f59482d = false;

    /* renamed from: e */
    public static int f59483e = -1;

    /* renamed from: a */
    public static void m64769a() {
        f59483e = -1;
    }

    /* renamed from: b */
    public static int m64770b() {
        return f59483e;
    }

    /* renamed from: c */
    public static boolean m64771c() {
        return f59482d;
    }

    /* renamed from: d */
    public static void m64772d(boolean isFloatViewLiveFlag) {
        f59482d = isFloatViewLiveFlag;
    }

    /* renamed from: e */
    public static void m64773e(int i11) {
        f59483e = i11;
    }

    /* renamed from: f */
    public static void m64774f(Context context) {
        Context applicationContext = context.getApplicationContext();
        int i11 = f59483e;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            C6518a.m23606k(applicationContext, context.getResources().getString(C8207R.string.live_type_error)).m23623s();
        } else {
            C6518a.m23606k(applicationContext, context.getResources().getString(C8207R.string.live_other_living)).m23623s();
        }
    }
}
