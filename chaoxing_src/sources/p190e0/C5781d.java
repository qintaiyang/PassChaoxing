package p190e0;

import p232i0.C6000d;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5781d {

    /* renamed from: a */
    public final float[] f18074a;

    /* renamed from: b */
    public final int[] f18075b;

    /* renamed from: a */
    public int[] m19361a() {
        return this.f18075b;
    }

    /* renamed from: b */
    public float[] m19362b() {
        return this.f18074a;
    }

    /* renamed from: c */
    public int m19363c() {
        return this.f18075b.length;
    }

    /* renamed from: d */
    public void m19364d(C5781d c5781d, C5781d c5781d2, float f10) {
        if (c5781d.f18075b.length == c5781d2.f18075b.length) {
            for (int i9 = 0; i9 < c5781d.f18075b.length; i9++) {
                this.f18074a[i9] = C6005i.m20236k(c5781d.f18074a[i9], c5781d2.f18074a[i9], f10);
                this.f18075b[i9] = C6000d.m20194c(f10, c5781d.f18075b[i9], c5781d2.f18075b[i9]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c5781d.f18075b.length + " vs " + c5781d2.f18075b.length + ")");
    }

    public C5781d(float[] fArr, int[] iArr) {
        this.f18074a = fArr;
        this.f18075b = iArr;
    }
}
