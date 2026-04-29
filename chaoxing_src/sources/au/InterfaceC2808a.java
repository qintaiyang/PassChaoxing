package au;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import java.io.File;
import p791nt.InterfaceC38017j;
import p791nt.InterfaceC38018k;
import yt.C41766d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: au.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC2808a {
    /* renamed from: a */
    void mo2943a(InterfaceC38017j shotListener, boolean shotHigh);

    /* renamed from: b */
    Bitmap mo2944b();

    /* renamed from: c */
    void mo2945c(final File file, final boolean high, final InterfaceC38018k videoShotSaveListener);

    /* renamed from: d */
    Bitmap mo2946d();

    InterfaceC2810c getICXSurfaceListener();

    View getRenderView();

    int getSizeH();

    int getSizeW();

    void setICXSurfaceListener(InterfaceC2810c surfaceListener);

    void setRenderTransform(Matrix transform);

    void setVideoParamsListener(C41766d.a listener);
}
