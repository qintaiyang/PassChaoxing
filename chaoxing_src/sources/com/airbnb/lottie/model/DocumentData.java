package com.airbnb.lottie.model;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DocumentData {

    /* renamed from: a */
    public String f7043a;

    /* renamed from: b */
    public String f7044b;

    /* renamed from: c */
    public float f7045c;

    /* renamed from: d */
    public Justification f7046d;

    /* renamed from: e */
    public int f7047e;

    /* renamed from: f */
    public float f7048f;

    /* renamed from: g */
    public float f7049g;

    /* renamed from: h */
    @ColorInt
    public int f7050h;

    /* renamed from: i */
    @ColorInt
    public int f7051i;

    /* renamed from: j */
    public float f7052j;

    /* renamed from: k */
    public boolean f7053k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f11, Justification justification, int i11, float f12, float f13, @ColorInt int i12, @ColorInt int i13, float f14, boolean z11) {
        m9406a(str, str2, f11, justification, i11, f12, f13, i12, i13, f14, z11);
    }

    /* renamed from: a */
    public void m9406a(String str, String str2, float f11, Justification justification, int i11, float f12, float f13, @ColorInt int i12, @ColorInt int i13, float f14, boolean z11) {
        this.f7043a = str;
        this.f7044b = str2;
        this.f7045c = f11;
        this.f7046d = justification;
        this.f7047e = i11;
        this.f7048f = f12;
        this.f7049g = f13;
        this.f7050h = i12;
        this.f7051i = i13;
        this.f7052j = f14;
        this.f7053k = z11;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f7043a.hashCode() * 31) + this.f7044b.hashCode()) * 31) + this.f7045c)) * 31) + this.f7046d.ordinal()) * 31) + this.f7047e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f7048f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f7050h;
    }

    public DocumentData() {
    }
}
