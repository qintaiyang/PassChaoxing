package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.platform.comapi.map.C4694t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class SurfaceHolderCallback2C4695u extends SurfaceView implements SurfaceHolder.Callback2 {

    /* renamed from: a */
    protected InterfaceSurfaceHolderCallback2C4693s f13475a;

    public SurfaceHolderCallback2C4695u(Context context) {
        super(context);
        mo13069a(context, C4694t.a.OPENGL_ES, true);
    }

    /* renamed from: a */
    public void mo13069a(Context context, C4694t.a aVar, boolean z9) {
        if (this.f13475a != null) {
            return;
        }
        this.f13475a = mo13067a(aVar, z9, context);
        getHolder().addCallback(this);
    }

    public Bitmap captureImageFromSurface(int i9, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return this.f13475a.captureImageFromSurface(i9, i10, i11, i12, obj, config);
    }

    public int getDebugFlags() {
        return this.f13475a.getDebugFlags();
    }

    public InterfaceSurfaceHolderCallback2C4693s getRenderControl() {
        return this.f13475a;
    }

    public int getRenderMode() {
        return this.f13475a.getRenderMode();
    }

    public C4694t.a getViewType() {
        InterfaceSurfaceHolderCallback2C4693s interfaceSurfaceHolderCallback2C4693s = this.f13475a;
        return interfaceSurfaceHolderCallback2C4693s != null ? interfaceSurfaceHolderCallback2C4693s.getViewType() : C4694t.a.AUTO;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        this.f13475a.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.f13475a.onPause();
    }

    public void onResume() {
        this.f13475a.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.f13475a.queueEvent(runnable);
    }

    public void requestRender() {
        this.f13475a.requestRender();
    }

    public void setDebugFlags(int i9) {
        this.f13475a.setDebugFlags(i9);
    }

    public void setRenderMode(int i9) {
        this.f13475a.setRenderMode(i9);
    }

    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        this.f13475a.setRenderer(surfaceRenderer);
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        this.f13475a.surfaceChanged(surfaceHolder, i9, i10, i11);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f13475a.surfaceCreated(surfaceHolder);
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f13475a.surfaceDestroyed(surfaceHolder);
    }

    @TargetApi(26)
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        this.f13475a.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    public SurfaceHolderCallback2C4695u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo13069a(context, C4694t.a.OPENGL_ES, true);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f13475a.onAttachedToWindow();
    }

    public SurfaceHolderCallback2C4695u(Context context, C4694t.a aVar) {
        super(context);
        mo13069a(context, aVar, true);
    }

    /* renamed from: a */
    public InterfaceSurfaceHolderCallback2C4693s mo13067a(C4694t.a aVar, boolean z9, Context context) {
        return C4694t.m13231a(this, aVar, z9, context);
    }

    public SurfaceHolderCallback2C4695u(Context context, C4694t.a aVar, boolean z9) {
        super(context);
        mo13069a(context, aVar, z9);
    }

    public SurfaceHolderCallback2C4695u(Context context, boolean z9) {
        super(context);
        mo13069a(context, C4694t.a.OPENGL_ES, z9);
    }

    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
