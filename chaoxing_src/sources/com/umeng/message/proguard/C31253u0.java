package com.umeng.message.proguard;

import android.media.MediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31253u0 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a */
    public final /* synthetic */ C31257u4 f120256a;

    public C31253u0(C31257u4 c31257u4) {
        this.f120256a = c31257u4;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        try {
            this.f120256a.f120266h = mediaPlayer.getDuration();
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare onPrepared duration:" + this.f120256a.f120266h));
            C31111h1 c31111h1 = this.f120256a.f120271m;
            if (c31111h1 != null) {
                c31111h1.m126743a();
            }
            mediaPlayer.release();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare onPrepared error:", th2.getMessage()));
        }
    }
}
