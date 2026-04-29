package com.huawei.hms.common.size;

import com.huawei.hms.common.internal.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Size {

    /* renamed from: a */
    private final int f102861a;

    /* renamed from: b */
    private final int f102862b;

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.f102861a == size.f102861a && this.f102862b == size.f102862b) {
                return true;
            }
        }
        return false;
    }

    public static Size parseSize(String str) {
        try {
            int iIndexOf = str.indexOf("x");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf("*");
            }
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (Exception unused) {
            throw new IllegalArgumentException("Size parses failed");
        }
    }

    public final int getHeight() {
        return this.f102862b;
    }

    public final int getWidth() {
        return this.f102861a;
    }

    public final String toString() {
        return "Width is " + this.f102861a + " Height is " + this.f102862b;
    }

    public Size(int i11, int i12) {
        this.f102861a = i11;
        this.f102862b = i12;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
    }
}
