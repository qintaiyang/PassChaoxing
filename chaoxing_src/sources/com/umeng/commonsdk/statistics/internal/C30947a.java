package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.internal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30947a {

    /* renamed from: a */
    private static Context f119257a;

    /* renamed from: b */
    private String f119258b;

    /* renamed from: c */
    private String f119259c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.internal.a$a */
    public static class a {

        /* renamed from: a */
        private static final C30947a f119260a = new C30947a();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30947a m126275a(Context context) {
        if (f119257a == null && context != null) {
            f119257a = context.getApplicationContext();
        }
        return a.f119260a;
    }

    /* renamed from: b */
    public boolean m126281b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("t");
    }

    private C30947a() {
        this.f119258b = null;
        this.f119259c = null;
    }

    /* renamed from: f */
    private void m126276f(String str) {
        try {
            this.f119258b = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/") + "/Android " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f119257a));
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f119257a, th2);
        }
    }

    /* renamed from: g */
    private void m126277g(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C30777bt.f117973aW);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith("=")) {
                        strSubstring = strSubstring.replace("=", "");
                    }
                    sb2.append(strSubstring);
                }
            }
            this.f119259c = sb2.toString();
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f119257a, th2);
        }
    }

    /* renamed from: e */
    public void m126284e(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        m126277g(strSubstring);
        m126276f(strSubstring);
    }

    /* renamed from: b */
    public String m126280b() {
        return this.f119258b;
    }

    /* renamed from: c */
    public boolean m126282c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("z");
        }
        return false;
    }

    /* renamed from: d */
    public boolean m126283d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("h");
        }
        return false;
    }

    /* renamed from: a */
    public boolean m126279a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("a");
    }

    /* renamed from: a */
    public String m126278a() {
        return this.f119259c;
    }
}
