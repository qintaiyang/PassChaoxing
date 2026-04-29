package com.umeng.message.proguard;

import android.media.MediaPlayer;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31255u2 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ C31257u4 f120257a;

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        try {
            C31257u4 c31257u4 = this.f120257a;
            int i11 = c31257u4.f120266h;
            c31257u4.f120262d = i11;
            c31257u4.m126835b(i11);
            C31257u4 c31257u42 = this.f120257a;
            c31257u42.f120262d = 0;
            if (!c31257u42.f120264f) {
                mediaPlayer.seekTo(0);
                return;
            }
            mediaPlayer.start();
            C31257u4 c31257u43 = this.f120257a;
            int i12 = c31257u43.f120262d;
            synchronized (c31257u43) {
                c31257u43.f120267i = true;
                c31257u43.f120272n = i12;
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    public C31255u2(C31257u4 c31257u4) {
        this.f120257a = c31257u4;
    }
}
