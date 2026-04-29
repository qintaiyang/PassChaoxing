package com.panoramagl.ios.structs;

import com.panoramagl.structs.PLIStruct;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CGRect implements PLIStruct<CGRect> {
    public int height;
    public int width;

    /* renamed from: x */
    public int f113211x;

    /* renamed from: y */
    public int f113212y;

    public CGRect() {
        this(0, 0, 0, 0);
    }

    public static CGRect CGRectMake() {
        return new CGRect();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof CGRect)) {
            if (this == obj) {
                return true;
            }
            CGRect cGRect = (CGRect) obj;
            if (this.f113211x == cGRect.f113211x && this.f113212y == cGRect.f113212y && this.width == cGRect.width && this.height == cGRect.height) {
                return true;
            }
        }
        return false;
    }

    public CGRect(CGRect cGRect) {
        this(cGRect.f113211x, cGRect.f113212y, cGRect.width, cGRect.height);
    }

    public static CGRect CGRectMake(CGRect cGRect) {
        return new CGRect(cGRect);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public CGRect clone() {
        return new CGRect(this.f113211x, this.f113212y, this.width, this.height);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.f113211x == 0 && this.f113212y == 0 && this.width == 0 && this.height == 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public CGRect reset() {
        this.height = 0;
        this.width = 0;
        this.f113212y = 0;
        this.f113211x = 0;
        return this;
    }

    public CGRect setValues(int i11, int i12, int i13, int i14) {
        this.f113211x = i11;
        this.f113212y = i12;
        this.width = i13;
        this.height = i14;
        return this;
    }

    public CGRect(int i11, int i12, int i13, int i14) {
        this.f113211x = i11;
        this.f113212y = i12;
        this.width = i13;
        this.height = i14;
    }

    public static CGRect CGRectMake(int i11, int i12, int i13, int i14) {
        return new CGRect(i11, i12, i13, i14);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public CGRect setValues(CGRect cGRect) {
        this.f113211x = cGRect.f113211x;
        this.f113212y = cGRect.f113212y;
        this.width = cGRect.width;
        this.height = cGRect.height;
        return this;
    }
}
