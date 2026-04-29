package com.toofifi.mobile.component.mark;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PanelView extends SurfaceView implements SurfaceHolder.Callback, View.OnTouchListener {

    /* renamed from: e */
    public static boolean f116105e;

    /* renamed from: a */
    public String f116106a;

    /* renamed from: b */
    public SurfaceHolder f116107b;

    /* renamed from: c */
    public C30501b f116108c;

    /* renamed from: d */
    public InterfaceC30499a f116109d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.mark.PanelView$a */
    public interface InterfaceC30499a {
        /* renamed from: a */
        void m123684a();

        /* renamed from: a */
        void m123685a(MotionEvent motionEvent);

        /* renamed from: b */
        void m123686b();
    }

    public PanelView(Context context) {
        super(context);
        this.f116106a = "PanelView";
        this.f116107b = null;
        this.f116108c = null;
        this.f116109d = null;
        new Handler();
        m123683a(context);
    }

    public PanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116106a = "PanelView";
        this.f116107b = null;
        this.f116108c = null;
        this.f116109d = null;
        new Handler();
        m123683a(context);
    }

    public static void setAnnotatoin(boolean z11) {
        f116105e = z11;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f116109d != null) {
            if (motionEvent.getActionMasked() == 0) {
                this.f116109d.m123684a();
            } else if (motionEvent.getActionMasked() == 1) {
                this.f116109d.m123686b();
            } else {
                this.f116109d.m123685a(motionEvent);
            }
        }
        this.f116108c.m123697i(motionEvent);
        return true;
    }

    public void setPanelTouchStatusListener(InterfaceC30499a interfaceC30499a) {
        this.f116109d = interfaceC30499a;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        this.f116108c.m123696h(surfaceHolder, i12, i13);
        Log.e(this.f116106a, "surfaceChanged --- width = " + i12 + " , height = " + i13);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Log.e(this.f116106a, "surfaceCreated --- ");
        getHolder().getSurface();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.e(this.f116106a, "surfaceDestroyed --- ");
    }

    public PanelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116106a = "PanelView";
        this.f116107b = null;
        this.f116108c = null;
        this.f116109d = null;
        new Handler();
        m123683a(context);
    }

    /* renamed from: a */
    public final void m123683a(Context context) {
        SurfaceHolder holder = getHolder();
        this.f116107b = holder;
        holder.addCallback(this);
        if (!f116105e) {
            setZOrderOnTop(true);
            setZOrderMediaOverlay(true);
        }
        getHolder().setFormat(-2);
        this.f116108c = new C30501b(context);
    }
}
