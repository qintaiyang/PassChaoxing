package com.ksyun.media.player;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(14)
/* renamed from: com.ksyun.media.player.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28270h extends C28269g implements IMediaPlayer, InterfaceC28257c {

    /* renamed from: b */
    private SurfaceTexture f106705b;

    /* renamed from: c */
    private InterfaceC28260d f106706c;

    @Override // com.ksyun.media.player.InterfaceC28257c
    /* renamed from: a */
    public void mo113612a(SurfaceTexture surfaceTexture) {
        if (this.f106705b == surfaceTexture) {
            return;
        }
        m113662c();
        this.f106705b = surfaceTexture;
        if (surfaceTexture == null) {
            super.setSurface(null);
        } else {
            super.setSurface(new Surface(surfaceTexture));
        }
    }

    /* renamed from: c */
    public void m113662c() {
        SurfaceTexture surfaceTexture = this.f106705b;
        if (surfaceTexture != null) {
            InterfaceC28260d interfaceC28260d = this.f106706c;
            if (interfaceC28260d != null) {
                interfaceC28260d.m113631a(surfaceTexture);
            } else {
                surfaceTexture.release();
            }
            this.f106705b = null;
        }
    }

    @Override // com.ksyun.media.player.C28269g, com.ksyun.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        if (this.f106705b == null) {
            super.setDisplay(surfaceHolder);
        }
    }

    @Override // com.ksyun.media.player.C28269g, com.ksyun.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        if (this.f106705b == null) {
            super.setSurface(surface);
        }
    }

    public C28270h(IMediaPlayer iMediaPlayer) {
        super(iMediaPlayer);
    }

    @Override // com.ksyun.media.player.C28269g, com.ksyun.media.player.IMediaPlayer
    public void release() {
        super.release();
        m113662c();
    }

    @Override // com.ksyun.media.player.C28269g, com.ksyun.media.player.IMediaPlayer
    public void reset() {
        super.reset();
        m113662c();
    }

    @Override // com.ksyun.media.player.InterfaceC28257c
    /* renamed from: a */
    public SurfaceTexture mo113611a() {
        return this.f106705b;
    }

    @Override // com.ksyun.media.player.InterfaceC28257c
    /* renamed from: a */
    public void mo113613a(InterfaceC28260d interfaceC28260d) {
        this.f106706c = interfaceC28260d;
    }
}
