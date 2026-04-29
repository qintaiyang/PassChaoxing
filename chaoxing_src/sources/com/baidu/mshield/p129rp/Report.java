package com.baidu.mshield.p129rp;

import android.content.Context;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4539b;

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
        } catch (Throwable th) {
            throw th;
        }
        return mReporter;
    }

    /* renamed from: fr */
    public void m12081fr() {
        try {
            C4539b.m12239a(this.mContext).m12240a();
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: i */
    public void m12082i(String str, String str2, String str3, String str4, String str5) {
        try {
            C4538a.m12225a(this.mContext, str, str2, str3, str4, str5);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: n */
    public void m12083n() {
        try {
            C4539b.m12239a(this.mContext).m12246c();
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: r */
    public void m12084r(boolean z9) {
        try {
            C4539b.m12239a(this.mContext).m12244a(z9);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: s */
    public void m12085s(String str) {
        try {
            C4510a.m12010b("send log : " + str);
            C4538a.m12231b(this.mContext, str);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: sr */
    public void m12086sr(String str) {
        try {
            C4510a.m12010b("send log : " + str);
            C4539b.m12239a(this.mContext).m12243a(str);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: w */
    public void m12087w(String str) {
        try {
            C4538a.m12224a(this.mContext, str);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    private Report(Context context) {
        this.mContext = context.getApplicationContext();
    }
}
