package p1168zt;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import au.InterfaceC2808a;
import au.InterfaceC2810c;
import com.chaoxing.videoplayer.view.CXTextureView;
import java.io.File;
import p791nt.InterfaceC38017j;
import p791nt.InterfaceC38018k;
import yt.C41766d;
import yt.C41772j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41985a {

    /* renamed from: a */
    public InterfaceC2808a f152551a;

    /* renamed from: m */
    public void m170030m(final File file, InterfaceC38018k videoShotSaveListener) {
        m170031n(file, false, videoShotSaveListener);
    }

    /* renamed from: r */
    public void m170035r(InterfaceC38017j videoShotListener) {
        m170036s(videoShotListener, false);
    }

    /* renamed from: c */
    public int m170021c() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            return interfaceC2808a.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: d */
    public ViewGroup.LayoutParams m170022d() {
        return this.f152551a.getRenderView().getLayoutParams();
    }

    /* renamed from: e */
    public float m170023e() {
        return this.f152551a.getRenderView().getRotation();
    }

    /* renamed from: f */
    public View m170024f() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            return interfaceC2808a.getRenderView();
        }
        return null;
    }

    /* renamed from: h */
    public int m170025h() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            return interfaceC2808a.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: i */
    public Bitmap m170026i() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a == null || interfaceC2808a.getSizeW() <= 0 || this.f152551a.getSizeH() <= 0) {
            return null;
        }
        return this.f152551a.mo2944b();
    }

    /* renamed from: j */
    public Bitmap m170027j() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a == null || interfaceC2808a.getSizeW() <= 0 || this.f152551a.getSizeH() <= 0) {
            return null;
        }
        this.f152551a.mo2946d();
        return null;
    }

    /* renamed from: k */
    public void m170028k() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.getRenderView().invalidate();
        }
    }

    /* renamed from: l */
    public void m170029l() {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.getRenderView().requestLayout();
        }
    }

    /* renamed from: n */
    public void m170031n(final File file, final boolean high, final InterfaceC38018k videoShotSaveListener) {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.mo2945c(file, high, videoShotSaveListener);
        }
    }

    /* renamed from: o */
    public void m170032o(ViewGroup.LayoutParams layoutParams) {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: p */
    public void m170033p(float rotation) {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.getRenderView().setRotation(rotation);
        }
    }

    /* renamed from: q */
    public void m170034q(Matrix transform) {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.setRenderTransform(transform);
        }
    }

    /* renamed from: s */
    public void m170036s(InterfaceC38017j gsyVideoShotListener, boolean shotHigh) {
        InterfaceC2808a interfaceC2808a = this.f152551a;
        if (interfaceC2808a != null) {
            interfaceC2808a.mo2943a(gsyVideoShotListener, shotHigh);
        }
    }

    /* renamed from: a */
    public static void m170018a(ViewGroup textureViewContainer, View render) {
        int iM170019g = m170019g();
        if (textureViewContainer instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM170019g, iM170019g);
            layoutParams.addRule(13);
            textureViewContainer.addView(render, layoutParams);
        } else if (textureViewContainer instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM170019g, iM170019g);
            layoutParams2.gravity = 17;
            textureViewContainer.addView(render, layoutParams2);
        }
    }

    /* renamed from: g */
    public static int m170019g() {
        if (C41772j.m168986f() != 0) {
            return -2;
        }
        return -1;
    }

    /* renamed from: b */
    public void m170020b(final Context context, final ViewGroup textureViewContainer, final int rotate, final InterfaceC2810c surfaceListener, final C41766d.a videoParamsListener) {
        this.f152551a = CXTextureView.m102609e(context, textureViewContainer, rotate, surfaceListener, videoParamsListener);
    }
}
