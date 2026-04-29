package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class CorePalette {

    /* renamed from: a1 */
    public TonalPalette f101016a1;

    /* renamed from: a2 */
    public TonalPalette f101017a2;

    /* renamed from: a3 */
    public TonalPalette f101018a3;
    public TonalPalette error;

    /* renamed from: n1 */
    public TonalPalette f101019n1;

    /* renamed from: n2 */
    public TonalPalette f101020n2;

    public static CorePalette contentOf(int i11) {
        return new CorePalette(i11, true);
    }

    /* renamed from: of */
    public static CorePalette m107630of(int i11) {
        return new CorePalette(i11, false);
    }

    private CorePalette(int i11, boolean z11) {
        Hct hctFromInt = Hct.fromInt(i11);
        double hue = hctFromInt.getHue();
        double chroma = hctFromInt.getChroma();
        if (z11) {
            this.f101016a1 = TonalPalette.fromHueAndChroma(hue, chroma);
            this.f101017a2 = TonalPalette.fromHueAndChroma(hue, chroma / 3.0d);
            this.f101018a3 = TonalPalette.fromHueAndChroma(60.0d + hue, chroma / 2.0d);
            this.f101019n1 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 12.0d, 4.0d));
            this.f101020n2 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 6.0d, 8.0d));
        } else {
            this.f101016a1 = TonalPalette.fromHueAndChroma(hue, Math.max(48.0d, chroma));
            this.f101017a2 = TonalPalette.fromHueAndChroma(hue, 16.0d);
            this.f101018a3 = TonalPalette.fromHueAndChroma(60.0d + hue, 24.0d);
            this.f101019n1 = TonalPalette.fromHueAndChroma(hue, 4.0d);
            this.f101020n2 = TonalPalette.fromHueAndChroma(hue, 8.0d);
        }
        this.error = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
    }
}
