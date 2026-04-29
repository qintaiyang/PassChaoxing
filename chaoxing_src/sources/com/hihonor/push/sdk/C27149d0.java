package com.hihonor.push.sdk;

import android.os.Looper;
import android.util.Log;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.C27197z;
import com.hihonor.push.sdk.InterfaceC27142b0;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27149d0 implements InterfaceC27142b0 {

    /* renamed from: a */
    public final AtomicInteger f102244a = new AtomicInteger(1);

    /* renamed from: b */
    public volatile IPushInvoke f102245b;

    /* renamed from: c */
    public final InterfaceC27142b0.a f102246c;

    /* renamed from: d */
    public ServiceConnectionC27155f0 f102247d;

    /* renamed from: a */
    public boolean m109289a() {
        return this.f102244a.get() == 3 || this.f102244a.get() == 4;
    }

    /* renamed from: a */
    public final void m109288a(int i11) {
        Log.i("PushConnectionClient", "notifyFailed result: " + i11);
        InterfaceC27142b0.a aVar = this.f102246c;
        if (aVar != null) {
            C27197z.a aVar2 = (C27197z.a) aVar;
            if (Looper.myLooper() == C27197z.this.f102341a.getLooper()) {
                aVar2.m109312a(HonorPushErrorEnum.fromCode(i11));
            } else {
                C27197z.this.f102341a.post(new RunnableC27195y(aVar2, i11));
            }
        }
    }

    public C27149d0(InterfaceC27142b0.a aVar) {
        this.f102246c = aVar;
    }
}
