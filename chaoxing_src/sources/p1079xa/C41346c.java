package p1079xa;

import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41346c extends AbstractC41344a {

    /* renamed from: k */
    public float f150268k;

    /* renamed from: l */
    public float f150269l;

    public C41346c(float _z, float z11) {
        this.f150269l = z11;
        this.f150268k = _z;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: a */
    public void mo24915a(float interpolatedTime, C41349f target) {
        GL10 gl10M167416k = target.m167416k();
        float f11 = this.f150268k;
        gl10M167416k.glFogf(2915, f11 + ((this.f150269l - f11) * interpolatedTime));
    }
}
