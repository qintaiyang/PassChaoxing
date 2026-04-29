package com.umeng.p465ut.p466a;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31496a {

    /* renamed from: a */
    private static final C31496a f120923a = new C31496a();

    /* renamed from: a */
    private Context f120925a = null;

    /* renamed from: a */
    private long f120924a = 0;

    /* renamed from: a */
    public static C31496a m127236a() {
        return f120923a;
    }

    /* renamed from: a */
    public synchronized void m127241a(Context context) {
        try {
            if (this.f120925a == null) {
                if (context == null) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    this.f120925a = context.getApplicationContext();
                } else {
                    this.f120925a = context;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private C31496a() {
    }

    /* renamed from: a */
    public Context m127238a() {
        return this.f120925a;
    }

    /* renamed from: a */
    public void m127240a(long j11) {
        this.f120924a = j11 - System.currentTimeMillis();
    }

    /* renamed from: a */
    public long m127237a() {
        return System.currentTimeMillis() + this.f120924a;
    }

    /* renamed from: a */
    public String m127239a() {
        return "" + m127237a();
    }
}
