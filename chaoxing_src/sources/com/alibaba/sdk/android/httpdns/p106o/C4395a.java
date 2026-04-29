package com.alibaba.sdk.android.httpdns.p106o;

import android.util.Log;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.o.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4395a {

    /* renamed from: a */
    private String f9415a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.o.a$b */
    public static final class b {

        /* renamed from: a */
        private static final C4395a f9416a = new C4395a();
    }

    private C4395a() {
        try {
            Random random = new Random();
            char[] cArr = new char[12];
            for (int i11 = 0; i11 < 12; i11++) {
                cArr[i11] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62));
            }
            this.f9415a = new String(cArr);
        } catch (Exception e11) {
            Log.d("SessionTrackMgr", e11.getMessage(), e11);
        }
    }

    /* renamed from: a */
    public static C4395a m11712a() {
        return b.f9416a;
    }

    /* renamed from: a */
    public String m11713a() {
        return this.f9415a;
    }
}
