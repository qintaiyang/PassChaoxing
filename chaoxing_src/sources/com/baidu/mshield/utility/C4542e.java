package com.baidu.mshield.utility;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4542e {

    /* renamed from: a */
    public static final C4542e f12635a = new C4542e();

    /* renamed from: b */
    public HandlerThread f12636b = new HandlerThread("rp_th", 10);

    /* renamed from: c */
    public Handler f12637c;

    /* renamed from: a */
    public static Looper m12273a() {
        return f12635a.f12637c.getLooper();
    }

    /* renamed from: b */
    public final void m12274b() {
        this.f12636b.start();
    }

    public C4542e() {
        m12274b();
        this.f12637c = new Handler(this.f12636b.getLooper());
    }
}
