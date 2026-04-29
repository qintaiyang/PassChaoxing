package com.panoramagl.ios.structs;

import com.panoramagl.structs.PLIStruct;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CGSize implements PLIStruct<CGSize> {
    public int height;
    public int width;

    public CGSize() {
        this(0, 0);
    }

    public static CGSize CGSizeMake() {
        return new CGSize();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof CGSize)) {
            if (this == obj) {
                return true;
            }
            CGSize cGSize = (CGSize) obj;
            if (this.width == cGSize.width && this.height == cGSize.height) {
                return true;
            }
        }
        return false;
    }

    public CGSize(CGSize cGSize) {
        this(cGSize.width, cGSize.height);
    }

    public static CGSize CGSizeMake(CGSize cGSize) {
        return new CGSize(cGSize);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public CGSize clone() {
        return new CGSize(this.width, this.height);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.width == 0 && this.height == 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public CGSize reset() {
        this.height = 0;
        this.width = 0;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public CGSize setValues(CGSize cGSize) {
        this.width = cGSize.width;
        this.height = cGSize.height;
        return this;
    }

    public CGSize(int i11, int i12) {
        this.width = i11;
        this.height = i12;
    }

    public static CGSize CGSizeMake(int i11, int i12) {
        return new CGSize(i11, i12);
    }

    public static CGSize CGSizeMake(float f11, float f12) {
        return new CGSize((int) f11, (int) f12);
    }

    public CGSize setValues(int i11, int i12) {
        this.width = i11;
        this.height = i12;
        return this;
    }

    public CGSize setValues(float f11, float f12) {
        this.width = (int) f11;
        this.height = (int) f12;
        return this;
    }
}
