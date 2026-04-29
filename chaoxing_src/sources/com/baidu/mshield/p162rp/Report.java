package com.baidu.mshield.p162rp;

import android.content.Context;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5065b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Report {
    private static Report mReporter;
    private Context mContext;

    public static synchronized Report getInstance(Context context) {
        try {
            if (mReporter == null) {
                mReporter = new Report(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mReporter;
    }

    /* renamed from: fr */
    public void m15362fr() {
        try {
            C5065b.m15520a(this.mContext).m15521a();
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: i */
    public void m15363i(String str, String str2, String str3, String str4, String str5) {
        try {
            C5064a.m15506a(this.mContext, str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: n */
    public void m15364n() {
        try {
            C5065b.m15520a(this.mContext).m15527c();
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: r */
    public void m15365r(boolean z11) {
        try {
            C5065b.m15520a(this.mContext).m15525a(z11);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: s */
    public void m15366s(String str) {
        try {
            C5036a.m15291b("send log : " + str);
            C5064a.m15512b(this.mContext, str);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: sr */
    public void m15367sr(String str) {
        try {
            C5036a.m15291b("send log : " + str);
            C5065b.m15520a(this.mContext).m15524a(str);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: w */
    public void m15368w(String str) {
        try {
            C5064a.m15505a(this.mContext, str);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    private Report(Context context) {
        this.mContext = context.getApplicationContext();
    }
}
