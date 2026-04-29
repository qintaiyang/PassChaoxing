package com.tencent.open.log;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.log.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30408e extends Tracer {

    /* renamed from: a */
    public static final C30408e f115774a = new C30408e();

    @Override // com.tencent.open.log.Tracer
    public void doTrace(int i11, Thread thread, long j11, String str, String str2, Throwable th2) {
        if (i11 == 1) {
            Log.v(str, str2, th2);
            return;
        }
        if (i11 == 2) {
            Log.d(str, str2, th2);
            return;
        }
        if (i11 == 4) {
            Log.i(str, str2, th2);
            return;
        }
        if (i11 == 8) {
            Log.w(str, str2, th2);
        } else if (i11 == 16) {
            Log.e(str, str2, th2);
        } else {
            if (i11 != 32) {
                return;
            }
            Log.e(str, str2, th2);
        }
    }
}
