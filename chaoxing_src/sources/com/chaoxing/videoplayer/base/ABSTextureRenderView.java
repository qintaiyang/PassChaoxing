package com.chaoxing.videoplayer.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import au.InterfaceC2810c;
import p1168zt.C41985a;
import yt.C41766d;
import yt.C41772j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class ABSTextureRenderView extends FrameLayout implements InterfaceC2810c, C41766d.a {

    /* renamed from: a */
    public Surface f95090a;

    /* renamed from: b */
    public C41985a f95091b;

    /* renamed from: c */
    public ViewGroup f95092c;

    /* renamed from: d */
    public Bitmap f95093d;

    /* renamed from: e */
    public Bitmap f95094e;

    /* renamed from: f */
    public int f95095f;

    public ABSTextureRenderView(@NonNull Context context) {
        super(context);
    }

    @Override // au.InterfaceC2810c
    /* renamed from: k */
    public boolean mo2951k(Surface surface) {
        setDisplay(null);
        mo102242v(surface);
        return false;
    }

    public abstract void setDisplay(Surface surface);

    /* renamed from: u */
    public abstract void mo102241u();

    /* renamed from: v */
    public abstract void mo102242v(Surface surface);

    /* renamed from: w */
    public abstract void mo102236w();

    /* renamed from: x */
    public abstract void mo102243x();

    public ABSTextureRenderView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // au.InterfaceC2810c
    /* renamed from: e */
    public void mo2949e(Surface surface) {
        C41985a c41985a = this.f95091b;
        m102240t(surface, c41985a != null && (c41985a.m170024f() instanceof TextureView));
    }

    public C41985a getRenderProxy() {
        return this.f95091b;
    }

    /* renamed from: q */
    public void m102237q() {
        C41985a c41985a = new C41985a();
        this.f95091b = c41985a;
        c41985a.m170020b(getContext(), this.f95092c, this.f95095f, this, this);
    }

    /* renamed from: r */
    public void m102238r() {
        if (this.f95091b != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams layoutParamsM170022d = this.f95091b.m170022d();
            layoutParamsM170022d.width = textureParams;
            layoutParamsM170022d.height = textureParams;
            this.f95091b.m170032o(layoutParamsM170022d);
        }
    }

    /* renamed from: s */
    public void m102239s() {
        C41985a c41985a = this.f95091b;
        if (c41985a != null) {
            this.f95093d = c41985a.m170026i();
        }
    }

    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.f95092c.setOnTouchListener(onTouchListener);
        this.f95092c.setOnClickListener(null);
        mo102236w();
    }

    /* renamed from: t */
    public void m102240t(Surface surface, boolean pauseLogic) {
        this.f95090a = surface;
        if (pauseLogic) {
            mo102243x();
        }
        setDisplay(this.f95090a);
    }

    public ABSTextureRenderView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // au.InterfaceC2810c
    /* renamed from: c */
    public void mo2948c(Surface surface) {
        mo102241u();
    }

    public int getTextureParams() {
        if (C41772j.m168986f() != 0) {
            return -2;
        }
        return -1;
    }

    @Override // au.InterfaceC2810c
    /* renamed from: g */
    public void mo2950g(Surface surface, int width, int height) {
    }
}
