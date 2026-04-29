package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class Metrics {

    /* renamed from: d */
    private final float f141521d;

    /* renamed from: h */
    private final float f141522h;

    /* renamed from: i */
    private final float f141523i;

    /* renamed from: s */
    private final float f141524s;

    /* renamed from: w */
    private final float f141525w;

    public float getDepth() {
        return this.f141521d;
    }

    public float getHeight() {
        return this.f141522h;
    }

    public float getItalic() {
        return this.f141523i;
    }

    public float getSize() {
        return this.f141524s;
    }

    public float getWidth() {
        return this.f141525w;
    }

    public Metrics(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f141525w = f11 * f15;
        this.f141522h = f12 * f15;
        this.f141521d = f13 * f15;
        this.f141523i = f14 * f15;
        this.f141524s = f16;
    }
}
