package p606gv;

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gv.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33416d implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    public SurfaceTexture f128045a;

    /* renamed from: b */
    public SurfaceTexture.OnFrameAvailableListener f128046b;

    /* renamed from: a */
    public SurfaceTexture m135362a() {
        return this.f128045a;
    }

    /* renamed from: c */
    public void m135364c(float[] fArr) {
        this.f128045a.getTransformMatrix(fArr);
    }

    /* renamed from: d */
    public void m135365d() {
        this.f128045a.release();
    }

    /* renamed from: e */
    public void m135366e(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        this.f128046b = onFrameAvailableListener;
    }

    /* renamed from: f */
    public void m135367f() {
        this.f128045a.updateTexImage();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener = this.f128046b;
        if (onFrameAvailableListener != null) {
            onFrameAvailableListener.onFrameAvailable(this.f128045a);
        }
    }

    public C33416d(int i11) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(i11);
        this.f128045a = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* renamed from: b */
    public int m135363b() {
        return 36197;
    }
}
