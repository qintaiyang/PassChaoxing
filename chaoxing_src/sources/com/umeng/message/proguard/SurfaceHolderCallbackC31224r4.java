package com.umeng.message.proguard;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SurfaceHolderCallbackC31224r4 extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public C31257u4 f120199a;

    /* renamed from: b */
    public boolean f120200b;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C31295x9 c31295x9 = C31295x9.f120368d;
        c31295x9.mo2398i(AbstractC31242t0.m126821a("SurfaceView"), AbstractC31242t0.m126822a("surfaceCreated"));
        if (this.f120200b) {
            this.f120200b = true;
            C31257u4 c31257u4 = this.f120199a;
            if (c31257u4 != null) {
                c31257u4.m126837c();
                return;
            }
            return;
        }
        C31257u4 c31257u42 = this.f120199a;
        if (c31257u42 != null) {
            synchronized (c31257u42) {
                try {
                    c31257u42.m126830a();
                    if (c31257u42.f120260b != null) {
                        c31257u42.m126838c(c31257u42.f120262d);
                        c31295x9.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("preview position:" + c31257u42.f120262d));
                        if (c31257u42.f120265g) {
                            c31257u42.m126837c();
                            c31257u42.f120265g = false;
                        }
                    }
                } catch (Throwable th2) {
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("preview error:", th2.getMessage()));
                }
            }
        }
    }

    public void setVideoPlayer(C31257u4 c31257u4) {
        this.f120199a = c31257u4;
        if (c31257u4 != null) {
            c31257u4.f120261c = getHolder();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("SurfaceView"), AbstractC31242t0.m126822a("surfaceChanged format:" + i11 + " width:" + i12 + " height:" + i13));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        boolean zIsPlaying = false;
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("SurfaceView"), AbstractC31242t0.m126822a("surfaceDestroyed playing:", Boolean.valueOf(this.f120200b)));
        C31257u4 c31257u4 = this.f120199a;
        if (c31257u4 != null) {
            MediaPlayer mediaPlayer = c31257u4.f120260b;
            if (mediaPlayer != null) {
                try {
                    zIsPlaying = mediaPlayer.isPlaying();
                } catch (Throwable th2) {
                    C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("isPlaying error:", th2.getMessage()));
                }
            }
            this.f120200b = zIsPlaying;
            this.f120199a.m126833a(zIsPlaying);
        }
    }

    public SurfaceHolderCallbackC31224r4(Context context) {
        super(context);
        SurfaceHolder holder = getHolder();
        holder.addCallback(this);
        holder.setFormat(-3);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("SurfaceView"), AbstractC31242t0.m126822a("onAttachedToWindow"));
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("SurfaceView"), AbstractC31242t0.m126822a("onDetachedFromWindow"));
    }
}
