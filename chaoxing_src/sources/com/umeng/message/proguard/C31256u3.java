package com.umeng.message.proguard;

import android.media.MediaPlayer;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31256u3 implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ C31257u4 f120258a;

    public C31256u3(C31257u4 c31257u4) {
        this.f120258a = c31257u4;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i11, int i12) {
        C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("onError what:" + i11 + " extra:" + i12));
        try {
            this.f120258a.m126833a(false);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
        return false;
    }
}
