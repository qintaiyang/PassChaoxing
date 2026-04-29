package com.vivo.push;

import android.os.SystemClock;
import com.chaoxing.ocr.p261ui.camera.C23470c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31811y {

    /* renamed from: a */
    private volatile long f121701a = -1;

    /* renamed from: a */
    public final synchronized boolean m128171a() {
        boolean z11;
        long j11 = this.f121701a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        z11 = j11 != -1 && jElapsedRealtime > j11 && jElapsedRealtime < j11 + C23470c.f86893b;
        this.f121701a = SystemClock.elapsedRealtime();
        return z11;
    }
}
