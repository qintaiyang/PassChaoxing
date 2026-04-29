package com.baidu.mshield.utility;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5068e {

    /* renamed from: a */
    public static final C5068e f14362a = new C5068e();

    /* renamed from: b */
    public HandlerThread f14363b = new HandlerThread("rp_th", 10);

    /* renamed from: c */
    public Handler f14364c;

    /* renamed from: a */
    public static Looper m15554a() {
        return f14362a.f14364c.getLooper();
    }

    /* renamed from: b */
    public final void m15555b() {
        this.f14363b.start();
    }

    public C5068e() {
        m15555b();
        this.f14364c = new Handler(this.f14363b.getLooper());
    }
}
