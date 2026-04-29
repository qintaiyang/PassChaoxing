package p531e0;

import p641i0.C33733d;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32673d {

    /* renamed from: a */
    public final float[] f126161a;

    /* renamed from: b */
    public final int[] f126162b;

    /* renamed from: a */
    public int[] m132843a() {
        return this.f126162b;
    }

    /* renamed from: b */
    public float[] m132844b() {
        return this.f126161a;
    }

    /* renamed from: c */
    public int m132845c() {
        return this.f126162b.length;
    }

    /* renamed from: d */
    public void m132846d(C32673d c32673d, C32673d c32673d2, float f11) {
        if (c32673d.f126162b.length == c32673d2.f126162b.length) {
            for (int i11 = 0; i11 < c32673d.f126162b.length; i11++) {
                this.f126161a[i11] = C33738i.m136665k(c32673d.f126161a[i11], c32673d2.f126161a[i11], f11);
                this.f126162b[i11] = C33733d.m136623c(f11, c32673d.f126162b[i11], c32673d2.f126162b[i11]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c32673d.f126162b.length + " vs " + c32673d2.f126162b.length + ")");
    }

    public C32673d(float[] fArr, int[] iArr) {
        this.f126161a = fArr;
        this.f126162b = iArr;
    }
}
