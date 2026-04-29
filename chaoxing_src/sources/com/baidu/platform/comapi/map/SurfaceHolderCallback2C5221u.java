package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.platform.comapi.map.C5220t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class SurfaceHolderCallback2C5221u extends SurfaceView implements SurfaceHolder.Callback2 {

    /* renamed from: a */
    protected InterfaceSurfaceHolderCallback2C5219s f15202a;

    public SurfaceHolderCallback2C5221u(Context context) {
        super(context);
        mo16350a(context, C5220t.a.OPENGL_ES, true);
    }

    /* renamed from: a */
    public void mo16350a(Context context, C5220t.a aVar, boolean z11) {
        if (this.f15202a != null) {
            return;
        }
        this.f15202a = mo16348a(aVar, z11, context);
        getHolder().addCallback(this);
    }

    public Bitmap captureImageFromSurface(int i11, int i12, int i13, int i14, Object obj, Bitmap.Config config) {
        return this.f15202a.captureImageFromSurface(i11, i12, i13, i14, obj, config);
    }

    public int getDebugFlags() {
        return this.f15202a.getDebugFlags();
    }

    public InterfaceSurfaceHolderCallback2C5219s getRenderControl() {
        return this.f15202a;
    }

    public int getRenderMode() {
        return this.f15202a.getRenderMode();
    }

    public C5220t.a getViewType() {
        InterfaceSurfaceHolderCallback2C5219s interfaceSurfaceHolderCallback2C5219s = this.f15202a;
        return interfaceSurfaceHolderCallback2C5219s != null ? interfaceSurfaceHolderCallback2C5219s.getViewType() : C5220t.a.AUTO;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        this.f15202a.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.f15202a.onPause();
    }

    public void onResume() {
        this.f15202a.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.f15202a.queueEvent(runnable);
    }

    public void requestRender() {
        this.f15202a.requestRender();
    }

    public void setDebugFlags(int i11) {
        this.f15202a.setDebugFlags(i11);
    }

    public void setRenderMode(int i11) {
        this.f15202a.setRenderMode(i11);
    }

    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        this.f15202a.setRenderer(surfaceRenderer);
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        this.f15202a.surfaceChanged(surfaceHolder, i11, i12, i13);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f15202a.surfaceCreated(surfaceHolder);
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f15202a.surfaceDestroyed(surfaceHolder);
    }

    @TargetApi(26)
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        this.f15202a.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    public SurfaceHolderCallback2C5221u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo16350a(context, C5220t.a.OPENGL_ES, true);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15202a.onAttachedToWindow();
    }

    public SurfaceHolderCallback2C5221u(Context context, C5220t.a aVar) {
        super(context);
        mo16350a(context, aVar, true);
    }

    /* renamed from: a */
    public InterfaceSurfaceHolderCallback2C5219s mo16348a(C5220t.a aVar, boolean z11, Context context) {
        return C5220t.m16512a(this, aVar, z11, context);
    }

    public SurfaceHolderCallback2C5221u(Context context, C5220t.a aVar, boolean z11) {
        super(context);
        mo16350a(context, aVar, z11);
    }

    public SurfaceHolderCallback2C5221u(Context context, boolean z11) {
        super(context);
        mo16350a(context, C5220t.a.OPENGL_ES, z11);
    }

    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
