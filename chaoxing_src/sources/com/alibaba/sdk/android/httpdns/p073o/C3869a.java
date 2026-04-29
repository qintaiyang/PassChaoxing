package com.alibaba.sdk.android.httpdns.p073o;

import android.util.Log;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.o.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3869a {

    /* renamed from: a */
    private String f7688a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.o.a$b */
    public static final class b {

        /* renamed from: a */
        private static final C3869a f7689a = new C3869a();
    }

    private C3869a() {
        try {
            Random random = new Random();
            char[] cArr = new char[12];
            for (int i9 = 0; i9 < 12; i9++) {
                cArr[i9] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62));
            }
            this.f7688a = new String(cArr);
        } catch (Exception e10) {
            Log.d("SessionTrackMgr", e10.getMessage(), e10);
        }
    }

    /* renamed from: a */
    public static C3869a m8430a() {
        return b.f7689a;
    }

    /* renamed from: a */
    public String m8431a() {
        return this.f7688a;
    }
}
